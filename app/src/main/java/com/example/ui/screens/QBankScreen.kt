package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.ErrorType
import com.example.model.ExamTrack
import com.example.model.McqQuestion
import com.example.model.Subject
import com.example.ui.components.ClinicalDiagramCard
import com.example.ui.components.ExamTrackSelectorBar
import com.example.ui.components.GuidelineDiscrepancyCard
import com.example.ui.theme.LocalMedSemanticColors
import com.example.viewmodel.AiGenState
import com.example.viewmodel.MedAppState
import com.example.viewmodel.QBankMode
import com.example.viewmodel.TimedExamSummary

@Composable
fun QBankScreen(
    state: MedAppState,
    onSelectTrack: (ExamTrack) -> Unit,
    onStartSession: (Subject?, QBankMode, Int) -> Unit,
    onSelectAnswer: (McqQuestion, Int) -> Unit,
    onTagErrorType: (McqQuestion, ErrorType) -> Unit,
    onToggleProbeHint: () -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onFinishTimedExam: () -> Unit,
    onExitSession: () -> Unit,
    onGenerateSimilar: (McqQuestion) -> Unit,
    onDismissSimilarError: () -> Unit,
    onOpenApiKeyDialog: () -> Unit,
    computeTimedSummary: () -> TimedExamSummary,
    modifier: Modifier = Modifier
) {
    val session = state.qBankSession
    if (!session.isActive) {
        QBankHubView(
            state = state,
            onSelectTrack = onSelectTrack,
            onStartSession = onStartSession,
            modifier = modifier
        )
    } else if (session.isExamFinished) {
        BackHandler { onExitSession() }
        TimedExamSummaryView(
            summary = computeTimedSummary(),
            onReviewQuestions = {
                onExitSession()
                onStartSession(session.selectedSubjectFilter, QBankMode.TUTOR, session.queue.size)
            },
            onBackToHub = onExitSession,
            modifier = modifier
        )
    } else {
        BackHandler { onExitSession() }
        QBankActiveQuestionView(
            state = state,
            onSelectAnswer = onSelectAnswer,
            onTagErrorType = onTagErrorType,
            onToggleProbeHint = onToggleProbeHint,
            onNextQuestion = onNextQuestion,
            onPreviousQuestion = onPreviousQuestion,
            onFinishTimedExam = onFinishTimedExam,
            onExitSession = onExitSession,
            onGenerateSimilar = onGenerateSimilar,
            onDismissSimilarError = onDismissSimilarError,
            onOpenApiKeyDialog = onOpenApiKeyDialog,
            modifier = modifier
        )
    }
}

@Composable
private fun QBankHubView(
    state: MedAppState,
    onSelectTrack: (ExamTrack) -> Unit,
    onStartSession: (Subject?, QBankMode, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubject by remember { mutableStateOf<Subject?>(null) }
    var selectedMode by remember { mutableStateOf(QBankMode.TUTOR) }
    var timedCount by remember { mutableIntStateOf(10) }

    val availableCount = state.allQuestions.count { selectedSubject == null || it.subject == selectedSubject }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Master Q-Bank Engine",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "${state.allQuestions.size} third-order vignettes across 10 subjects • OnCourse 5-Phase Explanations",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                ExamTrackSelectorBar(
                    selectedTrack = state.selectedTrack,
                    onSelectTrack = onSelectTrack,
                    modifier = Modifier.padding(horizontal = 0.dp)
                )
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Study Mode", style = MaterialTheme.typography.titleSmall)
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = selectedMode == QBankMode.TUTOR,
                                onClick = { selectedMode = QBankMode.TUTOR },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                modifier = Modifier.testTag("mode_tutor_btn")
                            ) {
                                Text("Tutor (Untimed)")
                            }
                            SegmentedButton(
                                selected = selectedMode == QBankMode.TIMED_EXAM,
                                onClick = { selectedMode = QBankMode.TIMED_EXAM },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                modifier = Modifier.testTag("mode_timed_btn")
                            ) {
                                Text("Timed Exam")
                            }
                        }

                        if (selectedMode == QBankMode.TIMED_EXAM) {
                            Text("Block Size (75 sec/question)", style = MaterialTheme.typography.titleSmall)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(5, 10, 15, 30).forEach { count ->
                                    FilterChip(
                                        selected = timedCount == count,
                                        onClick = { timedCount = count },
                                        label = { Text("$count Qs") }
                                    )
                                }
                            }
                        }

                        Text("Subject Filter", style = MaterialTheme.typography.titleSmall)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedSubject == null,
                                onClick = { selectedSubject = null },
                                label = { Text("All 10 Subjects (${state.allQuestions.size})") }
                            )
                            Subject.entries.forEach { subj ->
                                val count = state.allQuestions.count { it.subject == subj }
                                FilterChip(
                                    selected = selectedSubject == subj,
                                    onClick = { selectedSubject = subj },
                                    label = { Text("${subj.shortName} ($count)") },
                                    modifier = Modifier.testTag("qbank_filter_${subj.name.lowercase()}")
                                )
                            }
                        }

                        Button(
                            onClick = { onStartSession(selectedSubject, selectedMode, timedCount) },
                            enabled = availableCount > 0,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("launch_qbank_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (selectedMode == QBankMode.TUTOR) {
                                    "Start Tutor Session ($availableCount Qs)"
                                } else {
                                    "Start Timed Block (${minOf(timedCount, availableCount)} Qs)"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QBankActiveQuestionView(
    state: MedAppState,
    onSelectAnswer: (McqQuestion, Int) -> Unit,
    onTagErrorType: (McqQuestion, ErrorType) -> Unit,
    onToggleProbeHint: () -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onFinishTimedExam: () -> Unit,
    onExitSession: () -> Unit,
    onGenerateSimilar: (McqQuestion) -> Unit,
    onDismissSimilarError: () -> Unit,
    onOpenApiKeyDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val session = state.qBankSession
    val question = session.currentQuestion ?: return
    val selectedOption = session.selectedAnswers[question.id]
    val showExplanation = session.mode == QBankMode.TUTOR && selectedOption != null
    val semantic = LocalMedSemanticColors.current
    val letters = listOf("A", "B", "C", "D", "E")

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onExitSession,
                            modifier = Modifier.testTag("exit_qbank_session")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to Q-Bank Hub")
                        }
                        Column {
                            Text(
                                text = "Q ${session.currentIndex + 1} / ${session.queue.size} • ${question.subject.displayName}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${state.selectedTrack.shortLabel}${if (question.isAiGenerated) " • AI Sibling Case" else ""}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (session.mode == QBankMode.TIMED_EXAM) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val mins = session.remainingSeconds / 60
                            val secs = session.remainingSeconds % 60
                            Surface(
                                color = if (session.remainingSeconds < 60) {
                                    MaterialTheme.colorScheme.errorContainer
                                } else {
                                    MaterialTheme.colorScheme.primaryContainer
                                },
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.Timer, contentDescription = "Remaining Time", modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "%02d:%02d".format(mins, secs),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                            TextButton(
                                onClick = onFinishTimedExam,
                                modifier = Modifier.testTag("finish_timed_exam_btn")
                            ) {
                                Text("Submit")
                            }
                        }
                    }
                }
            }

            // Vignette & Vitals Card
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = question.topic,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = question.stem,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (question.vitalsAndLabs.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                question.vitalsAndLabs.forEach { vital ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = vital,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }

                        ClinicalDiagramCard(
                            type = question.visualDiagram,
                            caption = question.visualCaption
                        )

                        Text(
                            text = question.leadInQuestion,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        // Phase 1 Socratic Probe before committing
                        if (!showExplanation) {
                            OutlinedButton(
                                onClick = onToggleProbeHint,
                                modifier = Modifier.testTag("probe_hint_toggle")
                            ) {
                                Icon(Icons.Rounded.HelpOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (session.showProbeHint) "Hide Phase 1 Probe" else "OnCourse Phase 1: Socratic Probe")
                            }
                            AnimatedVisibility(visible = session.showProbeHint) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = question.explanation.phase1Probe,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Options A-E
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    question.options.forEachIndexed { idx, opt ->
                        val letter = letters.getOrElse(idx) { "${idx + 1}" }
                        val isSelected = selectedOption == idx
                        val isCorrectOption = idx == question.correctIndex

                        val containerColor = when {
                            showExplanation && isCorrectOption -> semantic.successContainer
                            showExplanation && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer
                            !showExplanation && isSelected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        }

                        val borderColor = when {
                            showExplanation && isCorrectOption -> semantic.success
                            showExplanation && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.error
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                        }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { onSelectAnswer(question, idx) }
                                .testTag("option_$letter"),
                            color = containerColor,
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(if (isSelected || (showExplanation && isCorrectOption)) 1.5.dp else 1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = letter,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                if (showExplanation && isCorrectOption) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = semantic.success)
                                } else if (showExplanation && isSelected && !isCorrectOption) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Incorrect", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }

            // Navigation + Similar Concept AI Generator
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = onPreviousQuestion,
                            enabled = session.currentIndex > 0,
                            modifier = Modifier.testTag("prev_question_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Prev")
                        }
                        Button(
                            onClick = onNextQuestion,
                            enabled = session.currentIndex + 1 < session.queue.size,
                            modifier = Modifier.testTag("next_question_btn")
                        ) {
                            Text("Next")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }

                    OutlinedButton(
                        onClick = { onGenerateSimilar(question) },
                        enabled = session.aiSimilarState !is AiGenState.Loading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("similar_concept_btn")
                    ) {
                        if (session.aiSimilarState is AiGenState.Loading) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            Spacer(Modifier.width(8.dp))
                            Text("Generating Sibling Case with Gemini...")
                        } else {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Generate Similar Concept Vignette (AI)")
                        }
                    }

                    if (session.aiSimilarState is AiGenState.Error) {
                        val errMsg = session.aiSimilarState.message
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = errMsg,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    if ("billing" in errMsg.lowercase() || "free tier" in errMsg.lowercase()) {
                                        TextButton(onClick = onOpenApiKeyDialog) {
                                            Text("Use Free API Key")
                                        }
                                    }
                                    TextButton(onClick = onDismissSimilarError) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Full OnCourse 5-Phase Explanation Engine (Tutor Mode after selection)
            if (showExplanation) {
                val isCorrect = selectedOption == question.correctIndex
                item {
                    OnCourseExplanationPanel(
                        question = question,
                        isCorrect = isCorrect,
                        selectedErrorType = session.flaggedErrorTypes[question.id] ?: ErrorType.SEQUENCING_ERROR,
                        onTagErrorType = { err -> onTagErrorType(question, err) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OnCourseExplanationPanel(
    question: McqQuestion,
    isCorrect: Boolean,
    selectedErrorType: ErrorType,
    onTagErrorType: (ErrorType) -> Unit
) {
    val exp = question.explanation
    val semantic = LocalMedSemanticColors.current

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Verdict Banner + Error Logger
        Surface(
            color = if (isCorrect) semantic.successContainer else MaterialTheme.colorScheme.errorContainer,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = if (isCorrect) "Verdict: Correct" else "Verdict: Incorrect — Review Mechanism",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isCorrect) semantic.success else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                if (!isCorrect) {
                    Text(
                        text = "Tag your cognitive error pattern (saved locally):",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ErrorType.entries.filter { it != ErrorType.NONE }.forEach { err ->
                            FilterChip(
                                selected = selectedErrorType == err,
                                onClick = { onTagErrorType(err) },
                                label = { Text(err.label, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
            }
        }

        // Phase 1 & Phase 2: Probe & Solve
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Phase 1 — Probe (Socratic Check)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Text(exp.phase1Probe, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                HorizontalDivider()
                Text("Phase 2 — Solve (Deductive Chain)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Text(exp.phase2Solve, style = MaterialTheme.typography.bodyMedium)
            }
        }

        // Three-Way Discrimination (Initial vs Next Best vs Confirmatory)
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f))) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Three-Way Board Discrimination", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Text("• Initial Step (Time Zero): ${exp.threeWay.initialStep}", style = MaterialTheme.typography.bodySmall)
                Text("• Next Best Step: ${exp.threeWay.nextBestStep}", style = MaterialTheme.typography.bodySmall)
                Text("• Confirmatory Test: ${exp.threeWay.confirmatoryTest}", style = MaterialTheme.typography.bodySmall)
            }
        }

        // Phase 3: Audit (Every Option A-E)
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Phase 3 — Audit (Complete Option Breakdown)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                exp.phase3Audit.forEach { audit ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (audit.isCorrect) semantic.successContainer.copy(alpha = 0.45f)
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            )
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "${audit.letter}. ${audit.optionText}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = if (audit.isCorrect) semantic.success else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = audit.analysis,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Phase 4: Revision Pearl + Structured Table
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(18.dp))
                    Text("Phase 4 — Revision Pearl & Table", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.tertiary)
                }
                Text(exp.phase4Pearl, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)

                if (exp.phase4Rows.isNotEmpty()) {
                    Text(exp.phase4TableTitle, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f))
                                .padding(8.dp)
                        ) {
                            exp.phase4Headers.forEach { hdr ->
                                Text(
                                    text = hdr,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f).padding(end = 4.dp)
                                )
                            }
                        }
                        exp.phase4Rows.forEach { row ->
                            HorizontalDivider(thickness = 0.5.dp)
                            Row(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                                row.forEach { cell ->
                                    Text(
                                        text = cell,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.weight(1f).padding(end = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Phase 5: Synapses
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f))) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Rounded.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
                    Text("Phase 5 — Synapses (Concept Link)", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                }
                Text(exp.phase5Synapses, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
            }
        }

        // International vs Ethiopian Discrepancy if applicable
        if (question.guidelineDiscrepancy != null) {
            GuidelineDiscrepancyCard(discrepancy = question.guidelineDiscrepancy)
        }

        Text(
            text = "Sources: ${question.sourceCitation}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun TimedExamSummaryView(
    summary: TimedExamSummary,
    onReviewQuestions: () -> Unit,
    onBackToHub: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pct = if (summary.totalQuestions == 0) 0 else (summary.correctCount * 100) / summary.totalQuestions
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.widthIn(max = 520.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Timed Exam Block Complete", style = MaterialTheme.typography.headlineSmall)
                Text(
                    text = "$pct%",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "${summary.correctCount} / ${summary.totalQuestions} Correct (${summary.answeredCount} answered) • ${summary.durationSecondsUsed}s used",
                    style = MaterialTheme.typography.bodyMedium
                )
                if (summary.weakSubjects.isNotEmpty()) {
                    Text(
                        text = "Weak Areas Flagged: ${summary.weakSubjects.joinToString { it.displayName }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = onBackToHub) {
                        Text("Q-Bank Hub")
                    }
                    Button(onClick = onReviewQuestions) {
                        Text("Review in Tutor Mode")
                    }
                }
            }
        }
    }
}
