package com.example.ai

import android.util.Log
import com.example.model.ExamTrack
import com.example.model.GuidelineDiscrepancy
import com.example.model.McqQuestion
import com.example.model.OnCourseExplanation
import com.example.model.OptionAudit
import com.example.model.ThreeWayDiscrimination
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import java.io.IOException
import java.net.URLEncoder
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "MedAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val GEMINI_REST_BASE = "https://generativelanguage.googleapis.com/v1beta/models"
private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

private val FREE_KEY_MODELS = listOf("gemini-2.5-flash", "gemini-2.5-flash-lite")
private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class MedAiService {

    private val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(35, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    private val tutorSystemPromptText = """
        You are Med-Educator, a senior attending physician and board examiner for USMLE Step 3, ERMP (Ethiopia), NEET-PG, INI-CET, and FMGE.
        Pedagogy:
        1. Be rigorous, concise, and Socratic—guide with targeted clinical reasoning questions before handing over one-line answers when the learner is working through a case.
        2. Explicitly distinguish: (a) Most Appropriate Initial Step (Time Zero), (b) Next Best Step in Management, and (c) Most Accurate / Confirmatory Test.
        3. Tag drug doses, lab cutoffs, and time windows with [HIGH], [CHECK], or [CONTESTED]. Never cite UpToDate as a retrieved source; cite ACC/AHA, ESC, IDSA, ADA, ATLS, ACOG, AAP, WHO, Harrison's, Williams, Nelson, and Ethiopian STG 2021 / National Perioperative Guideline (2022) / 2025-2026 Ethiopian medical ethics proclamations.
        4. When international standards and Ethiopian local protocols diverge, clearly format:
           International / Global Standard: [X] | Local / Resource-Adapted Approach: [Y] — Why they differ: [Z].
    """.trimIndent()

    private val tutorSystemInstruction: Content by lazy {
        content { text(tutorSystemPromptText) }
    }

    private val similarQuestionSchema: Schema by lazy {
        Schema.obj(
            properties = mapOf(
                "topic" to Schema.string("Specific medical topic tested"),
                "stem" to Schema.string("Rich third-order clinical vignette with age, sex, history, physical exam, and clinical progression without using 'classic' or 'pathognomonic'"),
                "vitalsAndLabs" to Schema.array(
                    items = Schema.string(),
                    description = "4 to 6 key vitals and lab values with units"
                ),
                "leadInQuestion" to Schema.string("Clear board-style lead-in question (initial step, next best step, or mechanism)"),
                "options" to Schema.array(
                    items = Schema.string(),
                    description = "Exactly 5 plausible clinical options A through E"
                ),
                "correctIndex" to Schema.integer("0-based index (0 to 4) of the single best answer"),
                "phase1Probe" to Schema.string("OnCourse Phase 1 Socratic guiding prompt before revealing the answer"),
                "phase2Solve" to Schema.string("OnCourse Phase 2 deductive reasoning chain from clues to diagnosis and management with [HIGH]/[CHECK] tags"),
                "optionAnalyses" to Schema.array(
                    items = Schema.string(),
                    description = "Exactly 5 explanations corresponding to options A-E explaining why right or when each wrong option would be right"
                ),
                "phase4Pearl" to Schema.string("OnCourse Phase 4 high-yield board pearl"),
                "phase5Synapses" to Schema.string("OnCourse Phase 5 associative concept link"),
                "initialStep" to Schema.string("Three-way discrimination: most appropriate initial step at time zero"),
                "nextBestStep" to Schema.string("Three-way discrimination: next best step in management"),
                "confirmatoryTest" to Schema.string("Three-way discrimination: most accurate confirmatory test"),
                "internationalStandard" to Schema.string("International guideline standard (leave empty string if identical locally)"),
                "localEthiopianApproach" to Schema.string("Ethiopian STG/OBS/Perioperative/Ethics approach (leave empty string if identical)"),
                "whyTheyDiffer" to Schema.string("Why they differ clinically or logistically (empty string if identical)"),
                "sourceCitation" to Schema.string("Authoritative guideline/textbook citation")
            )
        )
    }

    private fun createChatModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = tutorSystemInstruction
        )

    private fun createJsonModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = similarQuestionSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryChatModel by lazy { createChatModel("gemini-4-hydrogen", ThinkingLevel.LOW) }
    private val fallbackChatModel by lazy { createChatModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL) }
    private val primaryJsonModel by lazy { createJsonModel("gemini-4-hydrogen", ThinkingLevel.LOW) }
    private val fallbackJsonModel by lazy { createJsonModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL) }

    suspend fun validateFreeApiKey(rawKey: String): Result<String> = withContext(Dispatchers.IO) {
        val key = rawKey.trim()
        if (key.length < 16) {
            return@withContext Result.failure(IllegalArgumentException("Enter a valid Gemini API key."))
        }
        val payload = JSONObject().apply {
            put("contents", JSONArray().put(
                JSONObject().put("parts", JSONArray().put(JSONObject().put("text", "Reply OK")))
            ))
            put("generationConfig", JSONObject().put("maxOutputTokens", 8))
        }.toString()

        var lastError = "Unable to validate API key."
        for (model in FREE_KEY_MODELS) {
            try {
                val url = "$GEMINI_REST_BASE/$model:generateContent?key=${URLEncoder.encode(key, "UTF-8")}"
                val request = Request.Builder()
                    .url(url)
                    .post(payload.toRequestBody(JSON_MEDIA_TYPE))
                    .build()

                httpClient.newCall(request).execute().use { response ->
                    val bodyStr = response.body?.string().orEmpty()
                    if (response.isSuccessful) {
                        return@withContext Result.success(model)
                    }
                    lastError = parseRestErrorMessage(response.code, bodyStr)
                    if (response.code == 400 || response.code == 401 || response.code == 403) {
                        return@withContext Result.failure(IllegalStateException(lastError))
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                lastError = e.localizedMessage ?: "Network error while validating key."
            }
        }
        Result.failure(IllegalStateException(lastError))
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    fun streamTutorReply(
        history: List<Content>,
        userPrompt: String,
        examTrack: ExamTrack,
        customApiKey: String = "",
        preferredModel: String = "gemini-2.5-flash"
    ): Flow<String> = flow {
        val trackContext = "[Target Exam Track: ${examTrack.fullName} — Focus: ${examTrack.clinicalFocus}]\n$userPrompt"
        val key = customApiKey.trim()
        if (key.isNotEmpty()) {
            val contentsArray = JSONArray().apply {
                history.forEach { contentItem ->
                    val role = contentItem.role ?: "user"
                    val joinedText = contentItem.parts
                        .mapNotNull { (it as? com.google.firebase.ai.type.TextPart)?.text }
                        .joinToString("\n")
                    if (joinedText.isNotBlank()) {
                        put(
                            JSONObject().apply {
                                put("role", role)
                                put("parts", JSONArray().put(JSONObject().put("text", joinedText)))
                            }
                        )
                    }
                }
                put(
                    JSONObject().apply {
                        put("role", "user")
                        put("parts", JSONArray().put(JSONObject().put("text", trackContext)))
                    }
                )
            }
            val bodyJson = JSONObject().apply {
                put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", tutorSystemPromptText))))
                put("contents", contentsArray)
            }.toString()

            val modelsToTry = listOf(preferredModel, "gemini-2.5-flash-lite").distinct()
            var emittedAny = false
            var lastError: Exception? = null
            for (model in modelsToTry) {
                try {
                    val url = "$GEMINI_REST_BASE/$model:streamGenerateContent?alt=sse&key=${URLEncoder.encode(key, "UTF-8")}"
                    val request = Request.Builder()
                        .url(url)
                        .post(bodyJson.toRequestBody(JSON_MEDIA_TYPE))
                        .build()

                    val accumulated = StringBuilder()
                    httpClient.newCall(request).execute().use { response ->
                        if (!response.isSuccessful) {
                            val errBody = response.body?.string().orEmpty()
                            val msg = parseRestErrorMessage(response.code, errBody)
                            if (response.code in listOf(429, 503, 504)) {
                                throw IOException(msg)
                            }
                            throw IllegalStateException(msg)
                        }
                        val source = response.body?.source() ?: throw IllegalStateException("Empty stream body.")
                        while (!source.exhausted()) {
                            currentCoroutineContext().ensureActive()
                            val line = source.readUtf8Line() ?: break
                            if (line.startsWith("data:")) {
                                val dataJson = line.removePrefix("data:").trim()
                                if (dataJson.isEmpty() || dataJson == "[DONE]") continue
                                val chunkText = extractRestText(dataJson)
                                if (chunkText.isNotEmpty()) {
                                    accumulated.append(chunkText)
                                    emittedAny = true
                                    emit(accumulated.toString())
                                }
                            }
                        }
                    }
                    if (accumulated.isNotBlank()) return@flow
                } catch (e: CancellationException) {
                    throw e
                } catch (e: IOException) {
                    lastError = e
                    Log.w(TAG, "REST tutor model $model failed transiently; trying fallback", e)
                }
            }
            if (!emittedAny) {
                throw lastError ?: IllegalStateException("Med-Educator returned an empty response.")
            }
            return@flow
        }

        val accumulated = StringBuilder()
        runWithFallback(primaryChatModel, fallbackChatModel) { model ->
            accumulated.clear()
            val chat = model.startChat(history = history)
            chat.sendMessageStream(trackContext).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    emit(accumulated.toString())
                }
            }
        }
        if (accumulated.isBlank()) {
            throw IllegalStateException("Med-Educator returned an empty response.")
        }
    }.flowOn(Dispatchers.IO)

    suspend fun generateSimilarConceptQuestion(
        seedQuestion: McqQuestion,
        examTrack: ExamTrack,
        customApiKey: String = "",
        preferredModel: String = "gemini-2.5-flash"
    ): McqQuestion {
        val prompt = """
            Generate ONE new, distinct third-order board-style MCQ testing a closely related differential diagnosis, complication, or next-step variation of the seed case below.
            Target Exam: ${examTrack.fullName} (${examTrack.clinicalFocus}).
            Subject: ${seedQuestion.subject.displayName}
            Seed Topic: ${seedQuestion.topic}
            Seed Concept Pearl: ${seedQuestion.explanation.phase4Pearl}

            Requirements:
            - Do NOT copy the seed vignette; create a fresh patient scenario testing a sibling variation or sequencing trap.
            - Include realistic vitals and >=3 pertinent labs with units.
            - Provide exactly 5 plausible options A-E (no absurd choices; at least 2 must be right treatments at the wrong time/contraindication).
            - Provide complete OnCourse Phases 1-5 and 3-way discrimination.
            - If International standards (ATLS/ACOG/ADA/IDSA/Harrison's) and Ethiopian STG 2021 / National Perioperative 2022 / Ethics 2025-2026 differ for this topic, populate internationalStandard, localEthiopianApproach, and whyTheyDiffer; otherwise leave those three fields as empty strings "".
        """.trimIndent()

        val key = customApiKey.trim()
        val jsonString = if (key.isNotEmpty()) {
            withContext(Dispatchers.IO) {
                val payload = JSONObject().apply {
                    put("contents", JSONArray().put(
                        JSONObject().put("parts", JSONArray().put(JSONObject().put("text", prompt)))
                    ))
                    put("generationConfig", JSONObject().apply {
                        put("responseMimeType", "application/json")
                        put("responseSchema", buildRestQuestionSchema())
                        put("maxOutputTokens", 4096)
                    })
                }.toString()

                val modelsToTry = listOf(preferredModel, "gemini-2.5-flash-lite").distinct()
                var resultJson = ""
                var lastErr: Exception? = null
                for (model in modelsToTry) {
                    try {
                        val url = "$GEMINI_REST_BASE/$model:generateContent?key=${URLEncoder.encode(key, "UTF-8")}"
                        val request = Request.Builder()
                            .url(url)
                            .post(payload.toRequestBody(JSON_MEDIA_TYPE))
                            .build()
                        httpClient.newCall(request).execute().use { response ->
                            val bodyStr = response.body?.string().orEmpty()
                            if (!response.isSuccessful) {
                                val msg = parseRestErrorMessage(response.code, bodyStr)
                                if (response.code in listOf(429, 503, 504)) throw IOException(msg)
                                throw IllegalStateException(msg)
                            }
                            resultJson = extractRestText(bodyStr)
                        }
                        if (resultJson.isNotBlank()) break
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: IOException) {
                        lastErr = e
                    }
                }
                if (resultJson.isBlank()) throw lastErr ?: IllegalStateException("Empty JSON response.")
                resultJson
            }
        } else {
            runWithFallback(primaryJsonModel, fallbackJsonModel) { model ->
                val buffer = StringBuilder()
                model.generateContentStream(prompt).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Model returned empty JSON for Similar Concept generation.")
        }

        return parseSimilarQuestionJson(jsonString, seedQuestion, examTrack)
    }

    private fun parseSimilarQuestionJson(
        jsonString: String,
        seedQuestion: McqQuestion,
        examTrack: ExamTrack
    ): McqQuestion {
        val json = JSONObject(jsonString)
        val vitalsArray = json.getJSONArray("vitalsAndLabs")
        val vitals = (0 until vitalsArray.length()).map { vitalsArray.getString(it) }

        val optionsArray = json.getJSONArray("options")
        val options = (0 until optionsArray.length()).map { optionsArray.getString(it) }.take(5)
        require(options.size >= 4) { "Generated question contained fewer than 4 options." }

        val correctIdx = json.getInt("correctIndex").coerceIn(0, options.lastIndex)
        val analysesArray = json.getJSONArray("optionAnalyses")
        val letters = listOf("A", "B", "C", "D", "E")
        val audits = options.mapIndexed { idx, optText ->
            val analysis = if (idx < analysesArray.length()) analysesArray.getString(idx) else ""
            OptionAudit(
                letter = letters.getOrElse(idx) { "${idx + 1}" },
                optionText = optText,
                isCorrect = idx == correctIdx,
                analysis = analysis
            )
        }

        val initialStep = json.getString("initialStep")
        val nextBestStep = json.getString("nextBestStep")
        val confirmatoryTest = json.getString("confirmatoryTest")

        val intl = json.optString("internationalStandard", "").trim()
        val local = json.optString("localEthiopianApproach", "").trim()
        val why = json.optString("whyTheyDiffer", "").trim()
        val discrepancy = if (intl.isNotEmpty() && local.isNotEmpty()) {
            GuidelineDiscrepancy(intl, local, why.ifEmpty { "Resource & epidemiologic context." })
        } else null

        return McqQuestion(
            id = "ai_${seedQuestion.subject.name.lowercase()}_${UUID.randomUUID().toString().take(8)}",
            subject = seedQuestion.subject,
            topic = json.getString("topic"),
            priorityTracks = listOf(examTrack),
            stem = json.getString("stem"),
            vitalsAndLabs = vitals,
            leadInQuestion = json.getString("leadInQuestion"),
            options = options,
            correctIndex = correctIdx,
            explanation = OnCourseExplanation(
                phase1Probe = json.getString("phase1Probe"),
                phase2Solve = json.getString("phase2Solve"),
                phase3Audit = audits,
                phase4Pearl = json.getString("phase4Pearl"),
                phase4TableTitle = "Three-Way Clinical Sequencing Summary",
                phase4Headers = listOf("Question Stem Type", "Target Action"),
                phase4Rows = listOf(
                    listOf("Initial Step (Time Zero)", initialStep),
                    listOf("Next Best Step", nextBestStep),
                    listOf("Most Accurate / Confirmatory", confirmatoryTest)
                ),
                phase5Synapses = json.getString("phase5Synapses"),
                threeWay = ThreeWayDiscrimination(
                    initialStep = initialStep,
                    nextBestStep = nextBestStep,
                    confirmatoryTest = confirmatoryTest
                )
            ),
            guidelineDiscrepancy = discrepancy,
            sourceCitation = json.optString("sourceCitation", "Standard Clinical Guidelines"),
            isAiGenerated = true
        )
    }

    private fun extractRestText(jsonBody: String): String {
        val root = JSONObject(jsonBody)
        val candidates = root.optJSONArray("candidates") ?: return ""
        if (candidates.length() == 0) return ""
        val parts = candidates.getJSONObject(0).optJSONObject("content")?.optJSONArray("parts") ?: return ""
        val sb = StringBuilder()
        for (i in 0 until parts.length()) {
            val partText = parts.getJSONObject(i).optString("text", "")
            sb.append(partText)
        }
        return sb.toString()
    }

    private fun parseRestErrorMessage(statusCode: Int, bodyStr: String): String {
        val apiMsg = runCatching {
            JSONObject(bodyStr).optJSONObject("error")?.optString("message", "").orEmpty()
        }.getOrDefault("")
        return if (apiMsg.isNotBlank()) apiMsg else "HTTP $statusCode from Gemini API."
    }

    private fun buildRestQuestionSchema(): JSONObject {
        fun str() = JSONObject().put("type", "STRING")
        fun strArr() = JSONObject().put("type", "ARRAY").put("items", str())
        val props = JSONObject().apply {
            put("topic", str())
            put("stem", str())
            put("vitalsAndLabs", strArr())
            put("leadInQuestion", str())
            put("options", strArr())
            put("correctIndex", JSONObject().put("type", "INTEGER"))
            put("phase1Probe", str())
            put("phase2Solve", str())
            put("optionAnalyses", strArr())
            put("phase4Pearl", str())
            put("phase5Synapses", str())
            put("initialStep", str())
            put("nextBestStep", str())
            put("confirmatoryTest", str())
            put("internationalStandard", str())
            put("localEthiopianApproach", str())
            put("whyTheyDiffer", str())
            put("sourceCitation", str())
        }
        val req = JSONArray(
            listOf(
                "topic", "stem", "vitalsAndLabs", "leadInQuestion", "options",
                "correctIndex", "phase1Probe", "phase2Solve", "optionAnalyses",
                "phase4Pearl", "phase5Synapses", "initialStep", "nextBestStep",
                "confirmatoryTest", "sourceCitation"
            )
        )
        return JSONObject().put("type", "OBJECT").put("properties", props).put("required", req)
    }
}
