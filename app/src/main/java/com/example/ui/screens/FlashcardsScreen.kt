package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.FlashcardItem
import com.example.model.FlashcardRating
import com.example.model.Subject
import com.example.ui.theme.LocalMedSemanticColors
import com.example.viewmodel.MedAppState

@Composable
fun FlashcardsScreen(
    state: MedAppState,
    filteredCards: List<FlashcardItem>,
    onFilterChange: (Subject?, Boolean) -> Unit,
    onFlipCard: () -> Unit,
    onRateCard: (FlashcardItem, FlashcardRating) -> Unit,
    onStepCard: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val session = state.flashcardSession
    val safeIndex = if (filteredCards.isEmpty()) 0 else session.currentIndex.coerceIn(0, filteredCards.lastIndex)
    val currentCard = filteredCards.getOrNull(safeIndex)
    val semantic = LocalMedSemanticColors.current

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Smart SRS Flashcards", style = MaterialTheme.typography.headlineMedium)
                        Text(
                            text = "${state.dashboardStats.dueFlashcardsCount} due • ${state.dashboardStats.masteredFlashcardsCount}/${state.allFlashcards.size} mastered",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilterChip(
                        selected = session.onlyDue,
                        onClick = { onFilterChange(session.selectedSubject, !session.onlyDue) },
                        label = { Text("Due Only") },
                        modifier = Modifier.testTag("flashcard_due_filter")
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = session.selectedSubject == null,
                        onClick = { onFilterChange(null, session.onlyDue) },
                        label = { Text("All (${state.allFlashcards.size})") }
                    )
                    Subject.entries.forEach { subj ->
                        FilterChip(
                            selected = session.selectedSubject == subj,
                            onClick = { onFilterChange(subj, session.onlyDue) },
                            label = { Text(subj.shortName) },
                            modifier = Modifier.testTag("fc_filter_${subj.name.lowercase()}")
                        )
                    }
                }
            }

            if (currentCard == null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "All cards reviewed",
                                tint = semantic.success,
                                modifier = Modifier.size(44.dp)
                            )
                            Text("All Due Flashcards Reviewed", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "Switch off 'Due Only' to practice any of the ${state.allFlashcards.size} high-yield cards anytime.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(onClick = { onFilterChange(session.selectedSubject, false) }) {
                                Text("Show All Deck Cards")
                            }
                        }
                    }
                }
            } else {
                val reviewRecord = state.flashcardReviews[currentCard.id]

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Card ${safeIndex + 1} of ${filteredCards.size} • ${currentCard.subject.displayName}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row {
                            IconButton(
                                onClick = { onStepCard(-1) },
                                modifier = Modifier.testTag("fc_prev_btn")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous Card")
                            }
                            IconButton(
                                onClick = { onStepCard(1) },
                                modifier = Modifier.testTag("fc_next_btn")
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next Card")
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 270.dp)
                            .clip(MaterialTheme.shapes.large)
                            .clickable(onClick = onFlipCard)
                            .testTag("flashcard_surface"),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(
                            containerColor = if (session.isFlipped) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    ) {
                        AnimatedContent(
                            targetState = session.isFlipped,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "flashcard_flip"
                        ) { flipped ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = if (flipped) "ACTIVE RECALL ANSWER" else currentCard.topic.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Rounded.Flip,
                                            contentDescription = "Tap to flip card",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = "Tap to flip",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }

                                if (!flipped) {
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = currentCard.frontPrompt,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = "Guideline: ${currentCard.guidelineTag}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                } else {
                                    Text(
                                        text = currentCard.backAnswer,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = currentCard.mechanismNote,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Surface(
                                            color = semantic.localEthioContainer,
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = currentCard.highYieldTag,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = semantic.localEthio,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                        Text(
                                            text = if (reviewRecord == null) "New Card" else "Interval: ${reviewRecord.intervalDays}d",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    if (!session.isFlipped) {
                        Button(
                            onClick = onFlipCard,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("reveal_flashcard_btn")
                        ) {
                            Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Show Answer & Mechanism")
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Rate Recall (Saved to SRS Queue)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FlashcardRating.entries.forEach { rating ->
                                    val btnColors = when (rating) {
                                        FlashcardRating.AGAIN -> ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.errorContainer,
                                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                                        )
                                        FlashcardRating.HARD -> ButtonDefaults.buttonColors(
                                            containerColor = semantic.localEthioContainer,
                                            contentColor = semantic.localEthio
                                        )
                                        FlashcardRating.GOOD -> ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        FlashcardRating.EASY -> ButtonDefaults.buttonColors(
                                            containerColor = semantic.successContainer,
                                            contentColor = semantic.success
                                        )
                                    }
                                    Button(
                                        onClick = { onRateCard(currentCard, rating) },
                                        colors = btnColors,
                                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 10.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .testTag("rate_${rating.name.lowercase()}")
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(rating.label, style = MaterialTheme.typography.labelLarge)
                                            Text(
                                                text = if (rating.multiplierDays == 0) "5m" else "${rating.multiplierDays}d+",
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
