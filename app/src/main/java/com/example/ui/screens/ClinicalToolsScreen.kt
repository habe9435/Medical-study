package com.example.ui.screens

import android.util.Log
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.model.GuidelineDiscrepancy
import com.example.ui.components.GuidelineDiscrepancyCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClinicalToolsScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Guidelines", "Calculators", "Protocols & Links")

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                Text("Clinical Reference & Tools", style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "Global vs Ethiopian STG Comparator, Bedside Calculators & Protocols",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            SecondaryTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { idx, title ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(title) },
                        modifier = Modifier.testTag("tools_tab_$idx")
                    )
                }
            }

            when (selectedTab) {
                0 -> GuidelineComparatorTab()
                1 -> ClinicalCalculatorsTab()
                else -> ProtocolsAndLinksTab()
            }
        }
    }
}

@Composable
private fun GuidelineComparatorTab() {
    var searchQuery by remember { mutableStateOf("") }
    val filtered = remember(searchQuery) {
        ClinicalReferenceData.guidelineDiscrepancies.filter { item ->
            searchQuery.isBlank() ||
                item.condition.contains(searchQuery, ignoreCase = true) ||
                item.subject.displayName.contains(searchQuery, ignoreCase = true) ||
                item.ethiopianLocalRule.contains(searchQuery, ignoreCase = true)
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Filter conditions (e.g., Volvulus, MgSO4, SAM, Malaria, Ethics)") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("guideline_search_input")
            )
        }

        items(filtered, key = { it.id }) { item ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CompareArrows,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "${item.condition} (${item.subject.displayName})",
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                    GuidelineDiscrepancyCard(
                        discrepancy = GuidelineDiscrepancy(
                            internationalStandard = item.internationalRule,
                            localEthiopianApproach = item.ethiopianLocalRule,
                            whyTheyDiffer = item.whyTheyDiffer
                        )
                    )
                    Text(
                        text = "Board Takeaway: ${item.examTakeaway}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun ClinicalCalculatorsTab() {
    // 1. Parkland Burn Calculator
    var weightKg by remember { mutableStateOf("70") }
    var tbsaPct by remember { mutableStateOf("36") }
    var hoursElapsed by remember { mutableStateOf("2") }

    // 2. Corrected Sodium & Anion Gap
    var measuredNa by remember { mutableStateOf("132") }
    var glucoseMgDl by remember { mutableStateOf("540") }
    var clMeq by remember { mutableStateOf("98") }
    var hco3Meq by remember { mutableStateOf("8") }

    // 3. NNT Calculator
    var cerPct by remember { mutableStateOf("4.0") }
    var eerPct by remember { mutableStateOf("1.5") }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Parkland Card
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Calculate, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Parkland Burn Resuscitation (4 mL/kg/%TBSA)", style = MaterialTheme.typography.titleSmall)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = weightKg,
                            onValueChange = { weightKg = it },
                            label = { Text("Wt (kg)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = tbsaPct,
                            onValueChange = { tbsaPct = it },
                            label = { Text("TBSA %") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = hoursElapsed,
                            onValueChange = { hoursElapsed = it },
                            label = { Text("Hrs post-burn") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    val w = weightKg.toDoubleOrNull() ?: 0.0
                    val tbsa = tbsaPct.toDoubleOrNull() ?: 0.0
                    val elapsed = (hoursElapsed.toDoubleOrNull() ?: 0.0).coerceIn(0.0, 7.5)
                    val total24 = (4.0 * w * tbsa).toInt()
                    val firstHalf = total24 / 2.0
                    val remHours = (8.0 - elapsed).coerceAtLeast(0.5)
                    val rateFirst = (firstHalf / remHours).toInt()
                    val rateNext16 = (firstHalf / 16.0).toInt()

                    Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), shape = MaterialTheme.shapes.small) {
                        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                            Text("Calculated 24h Ringer's Lactate: $total24 mL [HIGH]", style = MaterialTheme.typography.labelLarge)
                            Text("First 8h Remaining ($remHours h): $rateFirst mL/hr | Next 16h: $rateNext16 mL/hr", style = MaterialTheme.typography.bodySmall)
                            Text("Titrate to Urine Output 0.5 mL/kg/hr (adult) or 1 mL/kg/hr (<30 kg).", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        // DKA Corrected Na & Anion Gap
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("DKA Corrected Sodium & Anion Gap", style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = measuredNa,
                            onValueChange = { measuredNa = it },
                            label = { Text("Na+") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = glucoseMgDl,
                            onValueChange = { glucoseMgDl = it },
                            label = { Text("Glu mg/dL") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = clMeq,
                            onValueChange = { clMeq = it },
                            label = { Text("Cl-") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = hco3Meq,
                            onValueChange = { hco3Meq = it },
                            label = { Text("HCO3-") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    val na = measuredNa.toDoubleOrNull() ?: 0.0
                    val glu = glucoseMgDl.toDoubleOrNull() ?: 100.0
                    val cl = clMeq.toDoubleOrNull() ?: 0.0
                    val hco3 = hco3Meq.toDoubleOrNull() ?: 0.0
                    val corrNa = na + 1.6 * ((glu - 100.0).coerceAtLeast(0.0) / 100.0)
                    val ag = na - (cl + hco3)

                    Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f), shape = MaterialTheme.shapes.small) {
                        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                            Text("Corrected Na+: ${"%.1f".format(corrNa)} mEq/L | Anion Gap: ${"%.1f".format(ag)} mEq/L", style = MaterialTheme.typography.labelLarge)
                            Text("Formula: Measured Na + 1.6 x [(Glucose - 100) / 100] [HIGH]. Normal AG ~8-12.", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        // Biostatistics NNT Calculator
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Biostatistics ARR, RRR & NNT Calculator", style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = cerPct,
                            onValueChange = { cerPct = it },
                            label = { Text("Control Event % (CER)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = eerPct,
                            onValueChange = { eerPct = it },
                            label = { Text("Tx Event % (EER)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    val cer = (cerPct.toDoubleOrNull() ?: 0.0) / 100.0
                    val eer = (eerPct.toDoubleOrNull() ?: 0.0) / 100.0
                    val arr = cer - eer
                    val rrr = if (cer > 0) (arr / cer) * 100.0 else 0.0
                    val nntText = if (arr > 0.0001) "${kotlin.math.ceil(1.0 / arr).toInt()} (exact ${"%.1f".format(1.0 / arr)})" else "N/A (no reduction)"

                    Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f), shape = MaterialTheme.shapes.small) {
                        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                            Text("NNT: $nntText", style = MaterialTheme.typography.labelLarge)
                            Text("ARR: ${"%.2f".format(arr * 100)}% | RRR: ${"%.1f".format(rrr)}%", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProtocolsAndLinksTab() {
    val uriHandler = LocalUriHandler.current
    var linkError by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Rapid Resuscitation & Board Checklists", style = MaterialTheme.typography.titleMedium)
        }

        items(ClinicalReferenceData.referenceCards, key = { it.id }) { card ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(card.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.small) {
                            Text(
                                text = card.evidenceTag,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(card.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    card.protocolSteps.forEach { step ->
                        Text(step, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        item {
            Text("Authoritative External Clinical References", style = MaterialTheme.typography.titleMedium)
            if (linkError != null) {
                Text(
                    text = linkError!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        items(ClinicalReferenceData.externalLinks, key = { it.url }) { link ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .clickable {
                        try {
                            linkError = null
                            uriHandler.openUri(link.url)
                        } catch (e: Exception) {
                            Log.e("ClinicalTools", "Failed to open URI ${link.url}", e)
                            linkError = "No browser app found to open ${link.title}."
                        }
                    }
                    .testTag("ext_link_${link.title.lowercase().replace(" ", "_")}"),
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(link.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Text(link.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = "Open ${link.title}", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
