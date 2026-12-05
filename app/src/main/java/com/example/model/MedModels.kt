package com.example.model

enum class ExamTrack(
    val shortLabel: String,
    val fullName: String,
    val clinicalFocus: String,
    val primaryBenchmark: String
) {
    USMLE_STEP_3(
        shortLabel = "Step 3",
        fullName = "USMLE Step 3",
        clinicalFocus = "Management sequencing, disposition, dosing, monitoring, CCS & preventive care",
        primaryBenchmark = "ACC/AHA, IDSA, ADA, ACOG, ATLS & US Preventive Services"
    ),
    ERMP(
        shortLabel = "ERMP",
        fullName = "ERMP (Ethiopia)",
        clinicalFocus = "Ethiopian clinical priorities, tropical disease weighting & resource-adapted protocols",
        primaryBenchmark = "Ethiopian STG 2021, National Perioperative Guideline 2022 & 2025/2026 Ethics"
    ),
    NEET_PG(
        shortLabel = "NEET-PG",
        fullName = "NEET-PG",
        clinicalFocus = "High-yield clinical integration, drug-of-choice, named signs & basic-clinical bridge",
        primaryBenchmark = "Harrison's, Bailey & Love, Nelson, Williams & BNS/National Protocols"
    ),
    INI_CET(
        shortLabel = "INI-CET",
        fullName = "INI-CET",
        clinicalFocus = "Multi-step conceptual mechanisms, nuance differentials & tertiary diagnostic accuracy",
        primaryBenchmark = "Primary guidelines, landmark trials & precision pathophysiology"
    ),
    FMGE(
        shortLabel = "FMGE",
        fullName = "FMGE",
        clinicalFocus = "Core clinical recognition, essential pharmacology, public health & surgical emergencies",
        primaryBenchmark = "WHO Essential Protocols, Standard Textbooks & Screening Thresholds"
    )
}

enum class Subject(
    val displayName: String,
    val shortName: String,
    val keyDomains: String
) {
    SURGERY(
        displayName = "Surgery",
        shortName = "Surgery",
        keyDomains = "Trauma triage, acute abdomen, volvulus, burns, perioperative care"
    ),
    GYNOBS(
        displayName = "Gyn/Obs",
        shortName = "Gyn/Obs",
        keyDomains = "Hypertensive disorders, PPH, intrapartum care, gyn oncology"
    ),
    PEDIATRICS(
        displayName = "Pediatrics",
        shortName = "Peds",
        keyDomains = "Neonatology, IMNCI, pediatric GI emergencies, fluids & infections"
    ),
    ETHICS(
        displayName = "Ethics",
        shortName = "Ethics",
        keyDomains = "Consent, capacity, confidentiality, end-of-life & 2025/2026 Ethiopia laws"
    ),
    PSYCHIATRY(
        displayName = "Psychiatry",
        shortName = "Psych",
        keyDomains = "Mood, psychosis, substance withdrawal, NMS/serotonin emergencies"
    ),
    DERMATOLOGY(
        displayName = "Dermatology",
        shortName = "Derm",
        keyDomains = "Vesiculobullous rashes, SJS/TEN, infectious & systemic skin signs"
    ),
    ENT(
        displayName = "ENT",
        shortName = "ENT",
        keyDomains = "Airway emergencies, quinsy, vertigo, hearing loss, epistaxis"
    ),
    OPHTHALMOLOGY(
        displayName = "Ophthalmology",
        shortName = "Ophtho",
        keyDomains = "Acute angle closure, retinal occlusion, visual fields, eye trauma"
    ),
    INTERNAL_MEDICINE(
        displayName = "Internal Medicine",
        shortName = "Med",
        keyDomains = "Cardiology, pulm, ID/tropical, nephrology, endo, heme, critical care"
    ),
    MISCELLANEOUS(
        displayName = "Miscellaneous",
        shortName = "Misc",
        keyDomains = "Biostats, epidemiology, forensic/toxicology, diagnostic imaging"
    )
}

enum class VisualDiagramType {
    NONE,
    SIGMOID_VOLVULUS_XRAY,
    PERICARDITIS_ECG,
    ACUTE_ANGLE_CLOSURE_EYE,
    CRAO_FUNDUS,
    PEMPHIGUS_VS_PEMPHIGOID
}

enum class ErrorType(val label: String, val family: String, val heuristicFix: String) {
    NONE("Correct", "Mastered", "Maintain structured 3-way stem check."),
    KNOWLEDGE_GAP("Knowledge Gap", "Knowledge", "Review primary guideline mechanism and table."),
    DOSE_DETAIL("Dose / Cutoff", "Knowledge", "Drill exact thresholds with [HIGH]/[CHECK] tags."),
    GUIDELINE_OUTDATED("Guideline Update", "Knowledge", "Cross-check International vs Ethiopian STG."),
    MISREAD_STEM("Misread Stem", "Reading", "Highlight vitals, timeline, and age before options."),
    PREMATURE_CLOSURE("Premature Closure", "Reading", "Rule out one can't-miss differential before locking."),
    SEQUENCING_ERROR("Sequencing Error", "Reasoning", "Separate Time-Zero Initial vs Next Best vs Confirmatory."),
    DISTRACTOR_PULL("Distractor Pull", "Reasoning", "State when the tempting option WOULD be right.")
}

data class GuidelineDiscrepancy(
    val internationalStandard: String,
    val localEthiopianApproach: String,
    val whyTheyDiffer: String
)

data class ThreeWayDiscrimination(
    val initialStep: String,
    val nextBestStep: String,
    val confirmatoryTest: String
)

data class OnCourseExplanation(
    val phase1Probe: String,
    val phase2Solve: String,
    val phase3Audit: List<OptionAudit>,
    val phase4Pearl: String,
    val phase4TableTitle: String,
    val phase4Headers: List<String>,
    val phase4Rows: List<List<String>>,
    val phase5Synapses: String,
    val threeWay: ThreeWayDiscrimination
)

data class OptionAudit(
    val letter: String,
    val optionText: String,
    val isCorrect: Boolean,
    val analysis: String
)

data class McqQuestion(
    val id: String,
    val subject: Subject,
    val topic: String,
    val priorityTracks: List<ExamTrack>,
    val stem: String,
    val vitalsAndLabs: List<String>,
    val leadInQuestion: String,
    val options: List<String>,
    val correctIndex: Int,
    val visualDiagram: VisualDiagramType = VisualDiagramType.NONE,
    val visualCaption: String? = null,
    val explanation: OnCourseExplanation,
    val guidelineDiscrepancy: GuidelineDiscrepancy? = null,
    val sourceCitation: String,
    val isAiGenerated: Boolean = false
)

data class FlashcardItem(
    val id: String,
    val subject: Subject,
    val topic: String,
    val frontPrompt: String,
    val backAnswer: String,
    val mechanismNote: String,
    val highYieldTag: String,
    val guidelineTag: String
)

enum class FlashcardRating(val label: String, val multiplierDays: Int) {
    AGAIN("Again", 0),
    HARD("Hard", 1),
    GOOD("Good", 3),
    EASY("Easy", 7)
}

data class ClinicalReferenceCard(
    val id: String,
    val subject: Subject,
    val title: String,
    val summary: String,
    val protocolSteps: List<String>,
    val evidenceTag: String
)

data class GuidelineComparisonItem(
    val id: String,
    val condition: String,
    val subject: Subject,
    val internationalRule: String,
    val ethiopianLocalRule: String,
    val whyTheyDiffer: String,
    val examTakeaway: String
)

data class ExternalResourceLink(
    val title: String,
    val subtitle: String,
    val url: String
)

data class ChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val timestampMillis: Long = System.currentTimeMillis()
)
