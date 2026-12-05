package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.ExamTrack
import com.example.model.GuidelineDiscrepancy
import com.example.model.VisualDiagramType
import com.example.ui.theme.LocalMedSemanticColors

@Composable
fun ExamTrackSelectorBar(
    selectedTrack: ExamTrack,
    onSelectTrack: (ExamTrack) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ExamTrack.entries.forEach { track ->
            val selected = track == selectedTrack
            FilterChip(
                selected = selected,
                onClick = { onSelectTrack(track) },
                label = {
                    Text(
                        text = track.shortLabel,
                        style = MaterialTheme.typography.labelLarge
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.testTag("track_chip_${track.name.lowercase()}")
            )
        }
    }
}

@Composable
fun GuidelineDiscrepancyCard(
    discrepancy: GuidelineDiscrepancy,
    modifier: Modifier = Modifier
) {
    val semantic = LocalMedSemanticColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = semantic.localEthioContainer.copy(alpha = 0.55f),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .border(
                    width = 1.dp,
                    color = semantic.localEthio.copy(alpha = 0.35f),
                    shape = MaterialTheme.shapes.medium
                )
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Balance,
                    contentDescription = "Guideline Discrepancy",
                    tint = semantic.localEthio,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Global vs Ethiopian Guideline Reconciliation",
                    style = MaterialTheme.typography.titleSmall,
                    color = semantic.localEthio,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Public,
                        contentDescription = null,
                        tint = semantic.globalStandard,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "International / Global Standard",
                        style = MaterialTheme.typography.labelMedium,
                        color = semantic.globalStandard,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = discrepancy.internationalStandard,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Local / Resource-Adapted Approach (Ethiopia)",
                    style = MaterialTheme.typography.labelMedium,
                    color = semantic.localEthio,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = discrepancy.localEthiopianApproach,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = "Why they differ: ${discrepancy.whyTheyDiffer}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ClinicalDiagramCard(
    type: VisualDiagramType,
    caption: String?,
    modifier: Modifier = Modifier
) {
    if (type == VisualDiagramType.NONE) return

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = Color(0xFF0E1B20),
        tonalElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = when (type) {
                    VisualDiagramType.SIGMOID_VOLVULUS_XRAY -> "CLINICAL IMAGING SCHEMATIC • ABDOMINAL X-RAY"
                    VisualDiagramType.PERICARDITIS_ECG -> "CLINICAL ECG TRACE • LEAD II / V5"
                    VisualDiagramType.ACUTE_ANGLE_CLOSURE_EYE -> "ANATOMIC SCHEMATIC • ANTERIOR SEGMENT"
                    VisualDiagramType.CRAO_FUNDUS -> "FUNDOSCOPY PLATE • RIGHT EYE"
                    VisualDiagramType.PEMPHIGUS_VS_PEMPHIGOID -> "HISTOPATHOLOGY • CLEAVAGE PLANE"
                    VisualDiagramType.NONE -> ""
                },
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF7DD3FC)
            )
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFF091316))
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val w = size.width
                    val h = size.height
                    when (type) {
                        VisualDiagramType.SIGMOID_VOLVULUS_XRAY -> {
                            // Pelvic outline
                            drawArc(
                                color = Color(0xFF475569),
                                startAngle = 15f,
                                sweepAngle = 150f,
                                useCenter = false,
                                topLeft = Offset(w * 0.25f, h * 0.65f),
                                size = Size(w * 0.5f, h * 0.45f),
                                style = Stroke(width = 4f)
                            )
                            // Coffee-bean dilated loop from LLQ/pelvis toward RUQ
                            val outerLoop = Path().apply {
                                moveTo(w * 0.36f, h * 0.85f)
                                cubicTo(w * 0.18f, h * 0.25f, w * 0.55f, h * 0.05f, w * 0.72f, h * 0.22f)
                                cubicTo(w * 0.86f, h * 0.38f, w * 0.68f, h * 0.82f, w * 0.48f, h * 0.85f)
                            }
                            drawPath(
                                path = outerLoop,
                                color = Color(0xFFE2E8F0),
                                style = Stroke(width = 6f, cap = StrokeCap.Round)
                            )
                            // Central double-wall crease
                            drawLine(
                                color = Color(0xFFF59E0B),
                                start = Offset(w * 0.42f, h * 0.84f),
                                end = Offset(w * 0.67f, h * 0.25f),
                                strokeWidth = 5f,
                                cap = StrokeCap.Round
                            )
                        }

                        VisualDiagramType.PERICARDITIS_ECG -> {
                            // Grid lines
                            for (i in 1..6) {
                                val y = h * i / 7f
                                drawLine(Color(0xFF1E3A3F), Offset(0f, y), Offset(w, y), 1.5f)
                            }
                            val baseY = h * 0.62f
                            val ecgPath = Path().apply {
                                moveTo(0f, baseY)
                                lineTo(w * 0.14f, baseY)
                                // P wave
                                quadraticTo(w * 0.18f, baseY - h * 0.12f, w * 0.22f, baseY)
                                // PR depression!
                                lineTo(w * 0.29f, baseY + h * 0.09f)
                                // Q-R-S
                                lineTo(w * 0.32f, baseY + h * 0.14f)
                                lineTo(w * 0.37f, baseY - h * 0.44f)
                                lineTo(w * 0.42f, baseY + h * 0.10f)
                                // Concave-upward ST elevation
                                quadraticTo(w * 0.53f, baseY - h * 0.04f, w * 0.62f, baseY - h * 0.24f)
                                // T wave
                                quadraticTo(w * 0.68f, baseY - h * 0.30f, w * 0.75f, baseY)
                                lineTo(w, baseY)
                            }
                            drawPath(
                                path = ecgPath,
                                color = Color(0xFF34D399),
                                style = Stroke(width = 5f, cap = StrokeCap.Round)
                            )
                            // Isoelectric baseline reference
                            drawLine(
                                color = Color(0xFFFBBF24).copy(alpha = 0.5f),
                                start = Offset(w * 0.12f, baseY),
                                end = Offset(w * 0.80f, baseY),
                                strokeWidth = 2f
                            )
                        }

                        VisualDiagramType.ACUTE_ANGLE_CLOSURE_EYE -> {
                            // Cornea dome
                            drawArc(
                                color = Color(0xFF38BDF8),
                                startAngle = -150f,
                                sweepAngle = 120f,
                                useCenter = false,
                                topLeft = Offset(w * 0.24f, h * 0.10f),
                                size = Size(w * 0.52f, h * 0.70f),
                                style = Stroke(width = 6f)
                            )
                            // Lens
                            drawOval(
                                color = Color(0xFFFDE68A),
                                topLeft = Offset(w * 0.36f, h * 0.54f),
                                size = Size(w * 0.28f, h * 0.28f),
                                style = Stroke(width = 5f)
                            )
                            // Bowed iris causing pupillary block & closed angle
                            val leftIris = Path().apply {
                                moveTo(w * 0.20f, h * 0.50f)
                                quadraticTo(w * 0.28f, h * 0.32f, w * 0.41f, h * 0.53f)
                            }
                            val rightIris = Path().apply {
                                moveTo(w * 0.80f, h * 0.50f)
                                quadraticTo(w * 0.72f, h * 0.32f, w * 0.59f, h * 0.53f)
                            }
                            drawPath(leftIris, Color(0xFFF87171), style = Stroke(width = 7f, cap = StrokeCap.Round))
                            drawPath(rightIris, Color(0xFFF87171), style = Stroke(width = 7f, cap = StrokeCap.Round))
                            // Pressure arrows behind iris
                            drawCircle(Color(0xFFF59E0B), radius = 8f, center = Offset(w * 0.31f, h * 0.46f))
                            drawCircle(Color(0xFFF59E0B), radius = 8f, center = Offset(w * 0.69f, h * 0.46f))
                        }

                        VisualDiagramType.CRAO_FUNDUS -> {
                            // Pale ischemic retina disc
                            drawCircle(
                                color = Color(0xFFE2E8F0).copy(alpha = 0.85f),
                                radius = h * 0.40f,
                                center = Offset(w * 0.5f, h * 0.5f)
                            )
                            // Optic disc
                            drawCircle(
                                color = Color(0xFFFDE047),
                                radius = h * 0.11f,
                                center = Offset(w * 0.35f, h * 0.5f)
                            )
                            // Attenuated arterioles
                            drawLine(Color(0xFF991B1B), Offset(w * 0.35f, h * 0.5f), Offset(w * 0.65f, h * 0.20f), 3f)
                            drawLine(Color(0xFF991B1B), Offset(w * 0.35f, h * 0.5f), Offset(w * 0.68f, h * 0.78f), 3f)
                            drawLine(Color(0xFF991B1B), Offset(w * 0.35f, h * 0.5f), Offset(w * 0.22f, h * 0.25f), 3f)
                            // Cherry-red spot at fovea
                            drawCircle(
                                color = Color(0xFFDC2626),
                                radius = h * 0.09f,
                                center = Offset(w * 0.58f, h * 0.50f)
                            )
                        }

                        VisualDiagramType.PEMPHIGUS_VS_PEMPHIGOID -> {
                            // Left side: Intraepidermal split (PV)
                            drawRect(Color(0xFF1E3A3F), Offset(w * 0.06f, h * 0.14f), Size(w * 0.40f, h * 0.72f))
                            drawLine(Color(0xFF34D399), Offset(w * 0.06f, h * 0.66f), Offset(w * 0.46f, h * 0.66f), 4f)
                            // Acantholytic cleft mid-epidermis
                            drawOval(Color(0xFFF59E0B), Offset(w * 0.14f, h * 0.34f), Size(w * 0.24f, h * 0.20f), style = Stroke(4f))

                            // Right side: Subepidermal split (BP)
                            drawRect(Color(0xFF1E3A3F), Offset(w * 0.54f, h * 0.14f), Size(w * 0.40f, h * 0.72f))
                            drawLine(Color(0xFF38BDF8), Offset(w * 0.54f, h * 0.66f), Offset(w * 0.94f, h * 0.66f), 5f)
                            // Tense roof above BMZ
                            drawArc(
                                color = Color(0xFF38BDF8),
                                startAngle = 180f,
                                sweepAngle = 180f,
                                useCenter = false,
                                topLeft = Offset(w * 0.58f, h * 0.28f),
                                size = Size(w * 0.32f, h * 0.70f),
                                style = Stroke(5f)
                            )
                        }

                        VisualDiagramType.NONE -> Unit
                    }
                }
            }
            if (!caption.isNullOrBlank()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFCBD5E1)
                )
            }
        }
    }
}
