package com.example.data

import com.example.model.ClinicalReferenceCard
import com.example.model.ExternalResourceLink
import com.example.model.GuidelineComparisonItem
import com.example.model.McqQuestion
import com.example.model.Subject

object ClinicalReferenceData {

    val allQuestions: List<McqQuestion> by lazy {
        CurriculumQBankPart1.questions + CurriculumQBankPart2.questions
    }

    val guidelineDiscrepancies: List<GuidelineComparisonItem> = listOf(
        GuidelineComparisonItem(
            id = "gc_volvulus",
            condition = "Sigmoid Volvulus (Viable vs Gangrenous)",
            subject = Subject.SURGERY,
            internationalRule = "ASCRS / UpToDate-consistent: Flexible sigmoidoscopy detorsion + rectal tube -> elective laparoscopic sigmoid resection with primary anastomosis on index admission.",
            ethiopianLocalRule = "Ethiopian STG 2021 / National Surgical Practice: Rigid proctosigmoidoscopy + rectal tube where flexible endoscopy is unavailable for viable cases; Hartmann vs primary anastomosis chosen intraoperatively if bowel viability or nutrition is compromised.",
            whyTheyDiffer = "Ethiopia lies in the 'volvulus belt' (high-fiber diet -> long redundant sigmoid) with delayed rural presentation and uneven district flexible endoscopy access.",
            examTakeaway = "Step 3: Flexible sigmoidoscopy first if no peritonitis. ERMP: Recognize gangrene red flags (rebound, shock, fever) requiring immediate laparotomy without detorsion."
        ),
        GuidelineComparisonItem(
            id = "gc_periop",
            condition = "Perioperative Antibiotic Prophylaxis & Trauma Resuscitation",
            subject = Subject.SURGERY,
            internationalRule = "ATLS 10th Ed / ACS: 1:1:1 component massive transfusion (PRBC:FFP:Platelets) + TXA <=3h + cefazolin within 60 min pre-incision.",
            ethiopianLocalRule = "Ethiopian National Perioperative Guideline (2022): Enforces WHO Surgical Safety Checklist, IV cefazolin 2 g [HIGH] within 60 min pre-incision (plus gentamicin for Grade III open fractures), and warm fresh whole blood when component separation is unavailable.",
            whyTheyDiffer = "Component blood banks are concentrated in tertiary hospitals; fresh whole blood + strict early TXA and antibiotic timing prevent preventable surgical mortality.",
            examTakeaway = "Never delay pre-incision cefazolin >60 min before cut, and always give TXA within 3 hours of trauma/PPH."
        ),
        GuidelineComparisonItem(
            id = "gc_preeclampsia",
            condition = "Severe Preeclampsia / Eclampsia (MgSO4 Regimen)",
            subject = Subject.GYNOBS,
            internationalRule = "ACOG / Williams Obstetrics: IV Zuspan regimen (4-6 g IV load over 15-20 min, then 1-2 g/hr continuous IV via infusion pump).",
            ethiopianLocalRule = "Ethiopian MOH Obstetric Protocol: Pritchard regimen (4 g IV slow push + 10 g deep IM, then 5 g IM q4h alternating buttocks), checking DTRs, RR >=16/min, and UOP >=30 mL/hr before every dose.",
            whyTheyDiffer = "Lack of volumetric infusion pumps in peripheral health centers makes continuous IV magnesium hazardous (bolus overdose -> respiratory arrest).",
            examTakeaway = "Both tracks: Loss of patellar reflexes is the FIRST sign of Mg toxicity -> Stop MgSO4 & give IV Calcium Gluconate 1 g."
        ),
        GuidelineComparisonItem(
            id = "gc_pph",
            condition = "Refractory Postpartum Hemorrhage (Uterine Atony)",
            subject = Subject.GYNOBS,
            internationalRule = "ACOG: Oxytocin + 2nd-line uterotonics + IV TXA 1 g + commercial Bakri balloon + IR uterine artery embolization.",
            ethiopianLocalRule = "Ethiopian OBS Protocol: Oxytocin/Misoprostol + IV TXA 1 g (<=3h) + locally assembled sterile condom-catheter balloon tamponade + Non-Pneumatic Anti-Shock Garment (NASG) for referral transfer.",
            whyTheyDiffer = "Commercial Bakri balloons and IR suites are unavailable in district centers; condom-catheter + NASG stabilize shock during ambulance transfer.",
            examTakeaway = "Remember contraindications: Asthma = NO Carboprost; Hypertension = NO Methylergonovine."
        ),
        GuidelineComparisonItem(
            id = "gc_sam",
            condition = "Pediatric Dehydration with Severe Acute Malnutrition",
            subject = Subject.PEDIATRICS,
            internationalRule = "Nelson / AAP (well-nourished child): Rapid 20 mL/kg 0.9% NS or RL IV boluses for hypovolemia and standard WHO ORS.",
            ethiopianLocalRule = "Ethiopian IMNCI / WHO SAM Guideline: Avoid IV boluses unless proven decompensated shock (15 mL/kg over 1h half-strength RL/D5); use ReSoMal PO/NG (5 mL/kg q30m x2h), F-75 before F-100, and NO iron in Phase 1.",
            whyTheyDiffer = "High SAM burden means atrophic myocardium and high total-body Na+ cause fatal pulmonary edema with standard 20-40 mL/kg IV boluses.",
            examTakeaway = "Always check MUAC (<11.5 cm) and bipedal edema before ordering pediatric IV fluid boluses!"
        ),
        GuidelineComparisonItem(
            id = "gc_ethics",
            condition = "Withdrawal of Life-Sustaining Treatment (End-of-Life)",
            subject = Subject.ETHICS,
            internationalRule = "USMLE / AMA: Competent patient advance directive or surrogate (substituted judgment) directs withdrawal of futile ventilation without mandatory ethics committee review if uncontested.",
            ethiopianLocalRule = "2025/2026 Ethiopian Medical Ethics Proclamations: Requires formal multi-professional consensus, hospital ethics committee endorsement, confirmed futility, family consensus, and strict legal documentation (active euthanasia strictly prohibited).",
            whyTheyDiffer = "Protects against premature unilateral withdrawal in resource-limited ICUs and codifies collective clinical-legal accountability.",
            examTakeaway = "Active euthanasia (lethal KCl) is illegal everywhere; passive withdrawal in Ethiopia requires multi-professional + ethics committee consensus."
        ),
        GuidelineComparisonItem(
            id = "gc_malaria",
            condition = "Malaria Species & Pediatric Severe Dosing",
            subject = Subject.INTERNAL_MEDICINE,
            internationalRule = "CDC: IV artesunate 2.4 mg/kg for all weights; routine quantitative G6PD testing before primaquine.",
            ethiopianLocalRule = "Ethiopian STG 2021: Weight-adjusted IV artesunate 3.0 mg/kg for children <20 kg (2.4 mg/kg >=20 kg) + single low-dose primaquine (0.25 mg/kg) added to Coartem for P. falciparum transmission blocking; chloroquine + 14d primaquine for P. vivax.",
            whyTheyDiffer = "Co-endemic P. vivax (~35%) and P. falciparum transmission + higher pediatric artesunate clearance per kg.",
            examTakeaway = "Severe malaria = IV Artesunate (never quinine first-line, never oral Coartem). Watch for hypoglycemia & PADH."
        )
    )

    val referenceCards: List<ClinicalReferenceCard> = listOf(
        ClinicalReferenceCard(
            id = "ref_dka",
            subject = Subject.INTERNAL_MEDICINE,
            title = "ADA DKA & Hyperkalemia Resuscitation Checklist",
            summary = "Stepwise sequence preventing lethal insulin-induced hypokalemia and rebound ketoacidosis.",
            protocolSteps = listOf(
                "1. Fluids first: 0.9% NaCl 15-20 mL/kg (1-1.5 L) in hour 1 [HIGH].",
                "2. Check K+ BEFORE insulin: K+ <3.3 -> HOLD insulin, infuse KCl 20-40 mEq/hr; K+ 3.3-5.2 -> add 20-30 mEq KCl/L + start insulin; K+ >5.2 -> start insulin without K+ [HIGH].",
                "3. Regular insulin IV: 0.1 U/kg/hr (optional 0.1 U/kg bolus).",
                "4. Glucose <=200-250 mg/dL: Switch to D5-0.45% NaCl and halve insulin; DO NOT stop insulin until Anion Gap <=12 & HCO3 >=15.",
                "5. Hyperkalemia ECG changes (peaked T, wide QRS): IV Calcium Gluconate 1-2 g FIRST (membrane stabilizer), then Insulin 10 U + D50W, Albuterol, Loop/K-binder [HIGH]."
            ),
            evidenceTag = "ADA 2024/2025 | [HIGH]"
        ),
        ClinicalReferenceCard(
            id = "ref_sepsis",
            subject = Subject.INTERNAL_MEDICINE,
            title = "Surviving Sepsis & Meningitis 1-Hour Bundle",
            summary = "Time-zero resuscitation targets and empiric meningitis dexamethasone timing.",
            protocolSteps = listOf(
                "1. Lactate, 2 sets blood cultures (never delay abx >45 min), broad-spectrum IV antibiotics within 1 hour [HIGH].",
                "2. Balanced crystalloid 30 mL/kg within 3h for sepsis-induced hypoperfusion (caution in SAM/ESRD/CHF).",
                "3. Norepinephrine first-line vasopressor targeting MAP >=65 mmHg [HIGH]; add vasopressin (0.03 U/min) if refractory.",
                "4. Bacterial meningitis: IV Dexamethasone 0.15 mg/kg q6h x4d BEFORE or WITH first dose of Ceftriaxone + Vancomycin (+ Ampicillin if >50y or immunocompromised) [HIGH]."
            ),
            evidenceTag = "SSC 2021 / IDSA | [HIGH]"
        ),
        ClinicalReferenceCard(
            id = "ref_trauma",
            subject = Subject.SURGERY,
            title = "ATLS Primary Survey & Ethiopian Perioperative Safety",
            summary = "ABCDE trauma sequence, Parkland burns, and surgical antibiotic prophylaxis.",
            protocolSteps = listOf(
                "A: Airway + C-spine; intubate early for burn hoarseness/soot.",
                "B: Needle decompression (4th/5th ICS AAL adult) or finger thoracostomy for clinical tension PTX BEFORE X-ray [HIGH].",
                "C: Two large-bore IVs, control external hemorrhage, FAST exam, TXA 1 g IV <=3h post-injury, massive transfusion.",
                "Perioperative (Ethiopia 2022): WHO Surgical Safety Checklist + IV Cefazolin 2 g <=60 min pre-incision [HIGH]."
            ),
            evidenceTag = "ATLS 10th Ed / Ethiopia 2022"
        ),
        ClinicalReferenceCard(
            id = "ref_ob",
            subject = Subject.GYNOBS,
            title = "Obstetric Emergency Bundle: Eclampsia & PPH",
            summary = "Rapid stabilization for severe preeclampsia/eclampsia and postpartum hemorrhage.",
            protocolSteps = listOf(
                "Severe HTN (>=160/110): Treat within 30-60 min (IV labetalol, IV hydralazine, or PO immediate-release nifedipine) [HIGH].",
                "Seizure prophylaxis: MgSO4 Zuspan (4-6g IV -> 1-2g/h) OR Pritchard (4g IV + 10g IM -> 5g IM q4h).",
                "PPH (4 Ts): Bimanual massage + Oxytocin + IV TXA 1 g <=3h [HIGH] -> Methergine (not HTN) or Carboprost (not Asthma) -> Misoprostol 800 mcg -> Condom/Bakri balloon."
            ),
            evidenceTag = "ACOG / Ethiopian OBS Protocol"
        ),
        ClinicalReferenceCard(
            id = "ref_neuro_ophth",
            subject = Subject.OPHTHALMOLOGY,
            title = "Eye, ENT & Toxicology Time-Critical Emergencies",
            summary = "Cannot-miss bedside maneuvers where seconds determine organ preservation.",
            protocolSteps = listOf(
                "Chemical Eye Burn: Irrigate IMMEDIATELY with >=2 L NS/RL until pH 7.0-7.4 BEFORE visual acuity [HIGH].",
                "Angle-Closure Glaucoma: IV Acetazolamide + Timolol + Brimonidine + Pilocarpine -> Bilateral LPI.",
                "Vertigo (HINTS INFARCT): Normal Head Impulse or Direction-Changing Nystagmus or Skew = Posterior Stroke [HIGH].",
                "Organophosphates: IV Atropine until LUNGS CLEAR (dry secretions!) + IV Pralidoxime [HIGH]."
            ),
            evidenceTag = "AAO / GRACE-3 / WHO"
        )
    )

    val externalLinks: List<ExternalResourceLink> = listOf(
        ExternalResourceLink(
            title = "PubMed (NCBI)",
            subtitle = "Primary biomedical literature & landmark clinical trials",
            url = "https://pubmed.ncbi.nlm.nih.gov/"
        ),
        ExternalResourceLink(
            title = "MDCalc Clinical Calculators",
            subtitle = "Validated clinical decision scores, Wells, CURB-65, MELD & renal dosing",
            url = "https://www.mdcalc.com/"
        ),
        ExternalResourceLink(
            title = "Medscape Reference",
            subtitle = "Specialty clinical guidelines, drug interactions & differentials",
            url = "https://emedicine.medscape.com/"
        ),
        ExternalResourceLink(
            title = "UpToDate",
            subtitle = "Point-of-care clinical synthesis (institutional/subscription access)",
            url = "https://www.uptodate.com/"
        ),
        ExternalResourceLink(
            title = "WHO Essential Medicines & Guidelines",
            subtitle = "Global & resource-adapted infectious/IMNCI/maternal standards",
            url = "https://www.who.int/publications"
        )
    )
}
