package com.example.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.ChatMessage
import com.example.viewmodel.MedAppState
import com.example.viewmodel.TutorUiState

@Composable
fun TutorScreen(
    state: MedAppState,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    onOpenApiKeyDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val draftState = remember { mutableStateOf("") }
    var draft by draftState
    val listState = rememberLazyListState()
    val uriHandler = LocalUriHandler.current

    val quickPrompts = listOf(
        "SOCRATIC DRILL MODE: Give me a Surgery acute abdomen case and stop before the answer.",
        "[LOCAL] Reconcile severe preeclampsia MgSO4 & PPH management: International vs Ethiopia STG.",
        "Walk me through DKA potassium cutoffs and initial vs next best step.",
        "Compare 2025/2026 Ethiopian passive withdrawal ethics vs USMLE surrogate rules."
    )

    LaunchedEffect(state.tutorMessages.size, state.tutorState) {
        val extraItem = if (state.tutorState !is TutorUiState.Idle) 1 else 0
        val totalItems = state.tutorMessages.size + extraItem
        if (totalItems > 0) {
            listState.animateScrollToItem(totalItems - 1)
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Med-Educator (Socratic Attending)", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = if (state.customApiKey.isNotBlank()) {
                                "${state.selectedTrack.shortLabel} • Free Key (${state.validatedModel})"
                            } else {
                                "Track: ${state.selectedTrack.fullName} • Tap 🔑 for Free Key"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onOpenApiKeyDialog,
                        modifier = Modifier.testTag("tutor_api_key_btn")
                    ) {
                        Icon(
                            Icons.Rounded.Key,
                            contentDescription = "Free Gemini API Key",
                            tint = if (state.customApiKey.isNotBlank()) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                    IconButton(
                        onClick = onClearChat,
                        modifier = Modifier.testTag("clear_tutor_chat_btn")
                    ) {
                        Icon(Icons.Rounded.DeleteSweep, contentDescription = "Reset Tutor Conversation")
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickPrompts.forEachIndexed { index, prompt ->
                    AssistChip(
                        onClick = { onSendMessage(prompt) },
                        label = {
                            Text(
                                text = when (index) {
                                    0 -> "Socratic Drill: Surgery"
                                    1 -> "[LOCAL] Preeclampsia/PPH"
                                    2 -> "DKA K+ Sequencing"
                                    else -> "2025/2026 Ethics"
                                }
                            )
                        },
                        modifier = Modifier.testTag("tutor_quick_prompt_$index")
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.tutorMessages, key = { it.id }) { msg ->
                    ChatBubble(message = msg)
                }

                when (val tState = state.tutorState) {
                    is TutorUiState.Loading -> {
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Text("Attending reviewing clinical reasoning...", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    is TutorUiState.Streaming -> {
                        item {
                            ChatBubble(
                                message = ChatMessage(
                                    id = "streaming",
                                    isUser = false,
                                    text = tState.partialText
                                )
                            )
                        }
                    }

                    is TutorUiState.Error -> {
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.errorContainer,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Error: ${tState.message}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    if ("aistudio.google.com/billing" in tState.message || "free tier" in tState.message.lowercase()) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            OutlinedButton(
                                                onClick = onOpenApiKeyDialog,
                                                modifier = Modifier.testTag("tutor_use_free_key_btn")
                                            ) {
                                                Text("Use Free API Key")
                                            }
                                            OutlinedButton(
                                                onClick = {
                                                    runCatching {
                                                        uriHandler.openUri("https://aistudio.google.com/billing")
                                                    }
                                                },
                                                modifier = Modifier.testTag("tutor_open_billing_btn")
                                            ) {
                                                Text("Billing Info")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    TutorUiState.Idle -> Unit
                }
            }

            Surface(
                tonalElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        placeholder = { Text("Ask Med-Educator, request Socratic drill, or [LOCAL] check...") },
                        maxLines = 4,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("tutor_input_field")
                    )
                    FilledIconButton(
                        onClick = {
                            if (draft.isNotBlank()) {
                                val textToSend = draft
                                draft = ""
                                onSendMessage(textToSend)
                            }
                        },
                        enabled = draft.isNotBlank() && state.tutorState !is TutorUiState.Loading,
                        modifier = Modifier.testTag("tutor_send_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send to Med-Educator")
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            color = if (message.isUser) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.surface
            },
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            tonalElevation = if (message.isUser) 0.dp else 1.dp,
            modifier = Modifier.widthIn(max = 580.dp)
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (message.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}
