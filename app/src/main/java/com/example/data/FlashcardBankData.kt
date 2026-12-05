package com.example.data

import com.example.model.FlashcardItem
import com.example.model.Subject

object FlashcardBankData {
    val cards: List<FlashcardItem> = listOf(
        // Surgery (3)
        FlashcardItem(
            id = "fc_surg_1",
            subject = Subject.SURGERY,
            topic = "Sigmoid Volvulus",
            frontPrompt = "Uncomplicated sigmoid volvulus (coffee-bean sign, normal lactate, no peritonitis): Next step vs definitive prevention?",
            backAnswer = "Flexible sigmoidoscopy + soft rectal tube decompression NOW -> Elective sigmoid resection during SAME admission.",
            mechanismNote = "40-60% recurrence [CHECK] without resection. Gangrenous/peritonitic volvulus goes straight to laparotomy (Hartmann) — NEVER detorse dead bowel.",
            highYieldTag = "Coffee-Bean -> Scope First",
            guidelineTag = "ASCRS / Ethiopian STG 2021"
        ),
        FlashcardItem(
            id = "fc_surg_2",
            subject = Subject.SURGERY,
            topic = "Parkland Burn Formula",
            frontPrompt = "Adult 70 kg with 40% TBSA 2nd/3rd-degree burns arriving 2h post-burn: Total 24h RL and first-6h hourly rate?",
            backAnswer = "Total 24h = 4 x 70 x 40 = 11,200 mL [HIGH]. First half (5,600 mL) over remaining 6h = 933 mL/hr.",
            mechanismNote = "The first 8-hour clock starts from TIME OF BURN, not ED arrival. Titrate strictly to urine output 0.5 mL/kg/hr (exclude 1st-degree erythema).",
            highYieldTag = "Time-of-Burn Clock",
            guidelineTag = "ATLS 10th Ed / ABA"
        ),
        FlashcardItem(
            id = "fc_surg_3",
            subject = Subject.SURGERY,
            topic = "ATLS Tension PTX",
            frontPrompt = "ATLS 10th Ed anatomical site for adult needle decompression in tension pneumothorax?",
            backAnswer = "4th or 5th intercostal space, just anterior to midaxillary line (adults); children still 2nd ICS midclavicular line [HIGH].",
            mechanismNote = "Thinner chest wall in 4th/5th ICS AAL improves pleural entry success; follow immediately with tube thoracostomy.",
            highYieldTag = "Clinical Dx -> No X-Ray",
            guidelineTag = "ATLS 10th Ed"
        ),

        // Gyn/Obs (3)
        FlashcardItem(
            id = "fc_gyn_1",
            subject = Subject.GYNOBS,
            topic = "MgSO4 Regimens & Toxicity",
            frontPrompt = "Compare Zuspan vs Pritchard MgSO4 regimens, and state the first sign of toxicity + antidote.",
            backAnswer = "Zuspan: 4-6 g IV load -> 1-2 g/hr IV. Pritchard: 4 g IV + 10 g IM -> 5 g IM q4h [HIGH]. First toxicity sign: Loss of DTRs. Antidote: IV Calcium Gluconate 1 g (10 mL of 10%).",
            mechanismNote = "Ethiopian OBS Protocol uses Pritchard IM maintenance where infusion pumps are unavailable. Hold dose if RR <12-16, UOP <30 mL/hr, or absent patellar reflexes.",
            highYieldTag = "Loss of DTRs -> Ca Gluconate",
            guidelineTag = "ACOG / Ethiopian OBS Protocol"
        ),
        FlashcardItem(
            id = "fc_gyn_2",
            subject = Subject.GYNOBS,
            topic = "PPH Uterotonic Contraindications",
            frontPrompt = "In uterine atony PPH, match the contraindication for Methylergonovine vs Carboprost, plus TXA window.",
            backAnswer = "NO Methylergonovine in Hypertension/Preeclampsia. NO Carboprost in Asthma [HIGH]. Give IV TXA 1 g within 3 hours of birth (WOMAN trial).",
            mechanismNote = "Ergot alkaloids cause severe vasospasm; PGF2alpha causes bronchospasm. Misoprostol 800 mcg SL/PR and uterine balloon tamponade (or condom-catheter) follow.",
            highYieldTag = "Asthma!=Carboprost | HTN!=Methergine",
            guidelineTag = "WOMAN Trial / ACOG / Ethiopia PPH"
        ),
        FlashcardItem(
            id = "fc_gyn_3",
            subject = Subject.GYNOBS,
            topic = "Pregnancy Cervical Dysplasia",
            frontPrompt = "Pregnant patient with HSIL on Pap: which two standard procedures are CONTRAINDICATED?",
            backAnswer = "Endocervical curettage (ECC) and LEEP/conization (unless frank invasive cancer suspected) [HIGH]. Colposcopy IS safe.",
            mechanismNote = "ECC and excision risk pregnancy loss, preterm labor, and severe cervical hemorrhage. Repeat evaluation 6 weeks postpartum.",
            highYieldTag = "Colposcopy YES / ECC & LEEP NO",
            guidelineTag = "ASCCP 2019"
        ),

        // Pediatrics (3)
        FlashcardItem(
            id = "fc_peds_1",
            subject = Subject.PEDIATRICS,
            topic = "SAM Rehydration Trap",
            frontPrompt = "Child with Severe Acute Malnutrition (MUAC <11.5 cm, pedal edema) and diarrhea WITHOUT shock: Fluid of choice & two lethal traps?",
            backAnswer = "ReSoMal 5 mL/kg q30m x2h then 5-10 mL/kg/h PO/NG [HIGH]. Traps: NO routine IV boluses (heart failure) and NO F-100 or Iron in Phase 1 (give F-75 first).",
            mechanismNote = "Reductive adaptation lowers cardiac reserve while intracellular Na+ is high. Wait until stabilization & appetite return before giving F-100 and iron.",
            highYieldTag = "SAM -> ReSoMal + F-75",
            guidelineTag = "WHO IMNCI / Ethiopian SAM"
        ),
        FlashcardItem(
            id = "fc_peds_2",
            subject = Subject.PEDIATRICS,
            topic = "Neonatal Jaundice Antibiotic Trap",
            frontPrompt = "Why is IV Ceftriaxone CONTRAINDICATED in jaundiced neonates (<28 days), and what replaces it?",
            backAnswer = "Ceftriaxone displaces bilirubin from albumin (kernicterus risk) and forms fatal calcium-ceftriaxone precipitates [HIGH]. Use Ampicillin + Gentamicin (or Cefotaxime).",
            mechanismNote = "Neonatal sepsis <72h requires Listeria + GBS + E. coli coverage -> Ampicillin + Gentamicin.",
            highYieldTag = "Never Ceftriaxone in Neonates",
            guidelineTag = "AAP 2022 / Nelson / Ethio STG"
        ),
        FlashcardItem(
            id = "fc_peds_3",
            subject = Subject.PEDIATRICS,
            topic = "Pediatric GI Obstruction Triad",
            frontPrompt = "Distinguish Pyloric Stenosis vs Malrotation/Volvulus vs Intussusception by vomiting, lab, and action.",
            backAnswer = "Pyloric (2-8w): Non-bilious projectile + hypoCl/hypoK metabolic alkalosis -> fix electrolytes BEFORE pyloromyotomy. Malrotation (<1m): BILIOUS vomiting -> Upper GI + Ladd. Intussusception (6-36m): Currant-jelly + lethargy -> US + Air/saline enema [HIGH].",
            mechanismNote = "Bilious vomiting in a neonate is malrotation with midgut volvulus until proven otherwise!",
            highYieldTag = "Bilious = Volvulus Until Ruled Out",
            guidelineTag = "Nelson / APSA"
        ),

        // Ethics (3)
        FlashcardItem(
            id = "fc_eth_1",
            subject = Subject.ETHICS,
            topic = "Ethiopian 2025/2026 End-of-Life Ethics",
            frontPrompt = "What extra safeguard do 2025/2026 Ethiopian ethics directives require before withdrawing futile mechanical ventilation?",
            backAnswer = "Formal multi-professional consensus + Hospital Ethics Committee review + informed family consensus + strict written legal documentation [HIGH].",
            mechanismNote = "Active euthanasia (lethal drug bolus) remains strictly illegal in both Ethiopia and US, while passive withdrawal of futile support is permitted under formal consensus.",
            highYieldTag = "Multi-Professional Ethics Consensus",
            guidelineTag = "Ethiopia 2025/2026 Proclamations"
        ),
        FlashcardItem(
            id = "fc_eth_2",
            subject = Subject.ETHICS,
            topic = "Blood Refusal: Adult vs Minor",
            frontPrompt = "Competent adult Jehovah's Witness vs minor child of Jehovah's Witness parents needing life-saving blood transfusion?",
            backAnswer = "Competent Adult: RESPECT refusal (even if unconscious later). Minor Child (life-threatening emergency): OVERRIDE parental refusal and transfuse [HIGH].",
            mechanismNote = "Autonomy governs capacitated adults; parens patriae and beneficence protect minors from lethal parental refusal.",
            highYieldTag = "Adult Autonomy | Child Beneficence",
            guidelineTag = "AMA / USMLE Step 3"
        ),
        FlashcardItem(
            id = "fc_eth_3",
            subject = Subject.ETHICS,
            topic = "Medical Error & Record Integrity",
            frontPrompt = "10x insulin error reaches patient causing transient hypoglycemia with full recovery: Disclose? Modify old note?",
            backAnswer = "YES — prompt, honest in-person disclosure + non-punitive RCA report. NEVER alter/delete original chart entry (write a dated addendum if needed) [HIGH].",
            mechanismNote = "Near-misses caught BEFORE reaching the patient require RCA without mandatory patient disclosure; errors reaching the patient MUST be disclosed.",
            highYieldTag = "Disclose + RCA + Never Alter Note",
            guidelineTag = "WHO Patient Safety / USMLE"
        ),

        // Psychiatry (3)
        FlashcardItem(
            id = "fc_psych_1",
            subject = Subject.PSYCHIATRY,
            topic = "NMS vs Serotonin Syndrome",
            frontPrompt = "Key neuromuscular exam difference & specific antidotes: NMS vs Serotonin Syndrome?",
            backAnswer = "NMS: Lead-pipe rigidity + hyporeflexia + high CK -> Dantrolene / Bromocriptine. Serotonin Syndrome: Hyperreflexia + Clonus + diarrhea -> Cyproheptadine + Benzos [HIGH].",
            mechanismNote = "NMS = D2 blockade (days); Serotonin Syndrome = 5-HT2A excess (hours; check linezolid/tramadol/triptan + SSRI combos!).",
            highYieldTag = "Lead-Pipe=NMS | Clonus=SS",
            guidelineTag = "DSM-5-TR / APA"
        ),
        FlashcardItem(
            id = "fc_psych_2",
            subject = Subject.PSYCHIATRY,
            topic = "Lithium Toxicity & NDI",
            frontPrompt = "Which 3 common drug classes spike Lithium levels, why does Charcoal fail, and what treats Li-induced NDI?",
            backAnswer = "NSAIDs, Thiazides, ACEi/ARBs [HIGH]. Activated charcoal does NOT bind metal ions (use IV NS + Hemodialysis if severe). Amiloride treats Li-induced Nephrogenic DI.",
            mechanismNote = "Amiloride blocks ENaC channels in collecting duct principal cells, preventing lithium entry.",
            highYieldTag = "No Charcoal | Amiloride for NDI",
            guidelineTag = "EXTRIP / APA"
        ),
        FlashcardItem(
            id = "fc_psych_3",
            subject = Subject.PSYCHIATRY,
            topic = "Alcohol Withdrawal & Cirrhosis",
            frontPrompt = "Delirium tremens in a cirrhotic patient: Best benzodiazepine class, vitamin sequence, and anti-epileptic trap?",
            backAnswer = "LOT benzos (Lorazepam, Oxazepam, Temazepam — glucuronidated) [HIGH]. Give IV Thiamine BEFORE Glucose. NEVER use Phenytoin for withdrawal seizures.",
            mechanismNote = "Diazepam/chlordiazepoxide undergo hepatic CYP oxidation and accumulate dangerously in cirrhosis.",
            highYieldTag = "LOT + Thiamine-Before-Dextrose",
            guidelineTag = "ASAM 2020"
        ),

        // Dermatology (3)
        FlashcardItem(
            id = "fc_derm_1",
            subject = Subject.DERMATOLOGY,
            topic = "SJS vs Overlap vs TEN",
            frontPrompt = "BSA detachment thresholds for SJS, Overlap, and TEN + single most important first action?",
            backAnswer = "<10% = SJS; 10-30% = Overlap; >30% = TEN [HIGH]. Immediate cessation of culprit drug (allopurinol, carbamazepine, lamotrigine, TMP-SMX, nevirapine).",
            mechanismNote = "Avoid prophylactic systemic antibiotics and avoid sulfa-containing silver sulfadiazine; consult ophthalmology early.",
            highYieldTag = "<10 / 10-30 / >30% BSA",
            guidelineTag = "UK/BAD SJS-TEN Guidelines"
        ),
        FlashcardItem(
            id = "fc_derm_2",
            subject = Subject.DERMATOLOGY,
            topic = "Pemphigus vs Pemphigoid",
            frontPrompt = "Compare blister type, oral involvement, Nikolsky sign, and DIF pattern in Pemphigus Vulgaris vs Bullous Pemphigoid.",
            backAnswer = "PV: Flaccid, oral ALWAYS +, Nikolsky +, fishnet IgG (Desmoglein 1/3). BP: Tense, oral rare, Nikolsky -, linear BMZ IgG (BP180/230) [HIGH].",
            mechanismNote = "PV shows suprabasal acantholysis ('row of tombstones'); BP shows subepidermal split with eosinophils.",
            highYieldTag = "Fishnet PV vs Linear BP",
            guidelineTag = "Bolognia / EADV"
        ),
        FlashcardItem(
            id = "fc_derm_3",
            subject = Subject.DERMATOLOGY,
            topic = "Meningococcemia Prophylaxis",
            frontPrompt = "Antibiotic of choice for suspected Meningococcemia (before LP) & close-contact chemoprophylaxis options?",
            backAnswer = "Immediate IV Ceftriaxone 2 g BEFORE LP/CT [HIGH]. Contacts (<24h): PO Ciprofloxacin 500 mg x1, PO Rifampin x2d, or IM Ceftriaxone (pregnant).",
            mechanismNote = "Never delay antibiotics for LP in purpura fulminans, coagulopathy, or shock.",
            highYieldTag = "Ceftriaxone Before LP",
            guidelineTag = "IDSA / WHO / Ethio STG"
        ),

        // ENT (3)
        FlashcardItem(
            id = "fc_ent_1",
            subject = Subject.ENT,
            topic = "HINTS Exam (INFARCT)",
            frontPrompt = "What 3 HINTS findings indicate CENTRAL (posterior stroke) vertigo rather than peripheral vestibular neuritis?",
            backAnswer = "INFARCT: Impulse Normal (no catch-up saccade!), Fast-phase Alternating (direction-changing/vertical nystagmus), Refixation on Cover Test (skew deviation) [HIGH].",
            mechanismNote = "A NORMAL head impulse test in continuous acute vertigo is a red flag for cerebellar/brainstem stroke!",
            highYieldTag = "Normal Head Impulse = Stroke!",
            guidelineTag = "GRACE-3 (2023)"
        ),
        FlashcardItem(
            id = "fc_ent_2",
            subject = Subject.ENT,
            topic = "Quinsy vs Epiglottitis",
            frontPrompt = "Key airway management difference between Peritonsillar Abscess (Quinsy) and Acute Epiglottitis?",
            backAnswer = "Quinsy (trismus + uvula deviated away): Needle aspiration/I&D + Amp-Sulbactam. Epiglottitis (tripod, drooling, stridor): Secure airway in OR FIRST (NO tongue blade!) [HIGH].",
            mechanismNote = "Agitating an epiglottitis patient with an oral exam can trigger fatal laryngospasm.",
            highYieldTag = "OR Intubation First in Epiglottitis",
            guidelineTag = "AAO-HNS / Rosen's"
        ),
        FlashcardItem(
            id = "fc_ent_3",
            subject = Subject.ENT,
            topic = "Sudden SNHL & Tuning Forks",
            frontPrompt = "Sudden right ear deafness + normal TM + Weber to LEFT + Rinne AC>BC bilaterally: Diagnosis and urgent Rx?",
            backAnswer = "Right Sudden Sensorineural Hearing Loss (SSNHL). Urgent audiometry + high-dose PO Prednisone (1 mg/kg up to 60 mg/d) within 2 weeks + MRI IAC [HIGH].",
            mechanismNote = "Weber always goes to the GOOD ear in SNHL and to the BAD ear in conductive loss.",
            highYieldTag = "SSNHL -> Early Prednisone",
            guidelineTag = "AAO-HNS 2019"
        ),

        // Ophthalmology (3)
        FlashcardItem(
            id = "fc_ophth_1",
            subject = Subject.OPHTHALMOLOGY,
            topic = "Acute Angle-Closure Glaucoma",
            frontPrompt = "Initial medical cocktail and definitive bilateral treatment for Acute Angle-Closure Glaucoma?",
            backAnswer = "IV Acetazolamide + topical Timolol + Brimonidine + Pilocarpine (once IOP <40), then definitive Laser Peripheral Iridotomy (BOTH eyes) [HIGH].",
            mechanismNote = "NEVER give atropine or mydriatics; dilating drops worsen pupillary block.",
            highYieldTag = "Acetazolamide + Pilocarpine -> LPI",
            guidelineTag = "AAO PPP"
        ),
        FlashcardItem(
            id = "fc_ophth_2",
            subject = Subject.OPHTHALMOLOGY,
            topic = "CRAO Systemic Workup",
            frontPrompt = "Sudden painless monocular vision loss + RAPD + cherry-red spot: Which blood test must be ordered STAT in patients >50?",
            backAnswer = "STAT ESR and CRP to rule out Giant Cell Arteritis (GCA) — plus stroke MRI/carotid/echo workup [HIGH].",
            mechanismNote = "If GCA is suspected, give high-dose IV methylprednisolone immediately to save the fellow eye.",
            highYieldTag = "Cherry-Red Spot -> STAT ESR/CRP",
            guidelineTag = "AHA CRAO Statement 2021"
        ),
        FlashcardItem(
            id = "fc_ophth_3",
            subject = Subject.OPHTHALMOLOGY,
            topic = "Chemical Ocular Burn",
            frontPrompt = "Alkali vs Acid eye burn: Which penetrates deeper, and what precedes Snellen visual acuity?",
            backAnswer = "Alkali (liquefactive necrosis) is WORSE than acid (coagulative). Irrigate IMMEDIATELY with 2+ L isotonic fluid until pH 7.0-7.4 BEFORE checking visual acuity [HIGH].",
            mechanismNote = "Never neutralize alkali with acid (exothermic thermal injury); sweep fornices for cement grit.",
            highYieldTag = "Irrigate BEFORE Visual Acuity!",
            guidelineTag = "Wills Eye Manual"
        ),

        // Internal Medicine (3)
        FlashcardItem(
            id = "fc_im_1",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "DKA Potassium Cutoff",
            frontPrompt = "Three-tier serum K+ management rule in DKA + when to add Dextrose and stop IV insulin?",
            backAnswer = "K+ <3.3 -> HOLD insulin, give KCl first. K+ 3.3-5.2 -> Give KCl + insulin. K+ >5.2 -> Insulin without K+ [HIGH]. Add D5 at BG <=200-250; stop IV insulin ONLY 1-2h AFTER SQ basal given & AG <=12.",
            mechanismNote = "Stopping IV insulin prematurely when glucose hits 200 causes rebound ketoacidosis.",
            highYieldTag = "K<3.3 Hold Insulin | Overlap SQ 1-2h",
            guidelineTag = "ADA Standards 2024/2025"
        ),
        FlashcardItem(
            id = "fc_im_2",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "Severe Malaria Dosing",
            frontPrompt = "First-line IV Artesunate dosing for adults (>=20 kg) vs young children (<20 kg), and delayed complication at week 1-4?",
            backAnswer = ">=20 kg: 2.4 mg/kg IV at 0, 12, 24h. <20 kg: 3.0 mg/kg IV [HIGH]. Late complication: Post-Artesunate Delayed Hemolysis (PADH) -> check Hb at days 7, 14, 21, 28.",
            mechanismNote = "Once >=24h IV given and tolerating PO, complete full 3-day oral artemether-lumefantrine.",
            highYieldTag = "3.0 mg/kg (<20kg) | Watch PADH",
            guidelineTag = "WHO 2023 / Ethiopian STG 2021"
        ),
        FlashcardItem(
            id = "fc_im_3",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "Pericarditis Traps",
            frontPrompt = "First-line Rx for viral pericarditis vs Uremic pericarditis, and 2 agents to avoid in uncomplicated pericarditis?",
            backAnswer = "Viral: NSAID + Colchicine (3 mo) [HIGH]. Uremic (BUN >60): Urgent Hemodialysis! Avoid early Corticosteroids (increase relapse) and Anticoagulation (tamponade).",
            mechanismNote = "ECG shows diffuse concave ST elevation + PR depression (opposite in aVR).",
            highYieldTag = "Uremic = Dialysis | Avoid Early Steroids",
            guidelineTag = "ESC Guidelines"
        ),

        // Miscellaneous (3)
        FlashcardItem(
            id = "fc_misc_1",
            subject = Subject.MISCELLANEOUS,
            topic = "Biostatistics: NNT & PPV",
            frontPrompt = "Formula for NNT, and how does disease prevalence affect Sensitivity, Specificity, PPV, and NPV?",
            backAnswer = "NNT = 1 / ARR = 1 / (CER - EER) [HIGH]. Higher prevalence -> HIGHER PPV, LOWER NPV; Sensitivity & Specificity stay UNCHANGED.",
            mechanismNote = "Always use Absolute Risk Reduction (ARR), never Relative Risk Reduction (RRR).",
            highYieldTag = "Prev UP -> PPV UP | Sens/Spec Fixed",
            guidelineTag = "USMLE Step 3 Biostats"
        ),
        FlashcardItem(
            id = "fc_misc_2",
            subject = Subject.MISCELLANEOUS,
            topic = "Organophosphate Poisoning",
            frontPrompt = "Antidotes for Organophosphate toxicity and the exact clinical endpoint for titrating Atropine?",
            backAnswer = "IV Atropine titrated until LUNGS ARE CLEAR (bronchorrhea stops — NOT pupil size!) + IV Pralidoxime (2-PAM) before AChE aging [HIGH].",
            mechanismNote = "Atropine reverses muscarinic killer B's (Bronchorrhea, Bronchospasm, Bradycardia); 2-PAM reverses nicotinic NMJ paralysis.",
            highYieldTag = "Atropine Endpoint = Dry Lungs",
            guidelineTag = "WHO / Ethiopian STG 2021"
        ),
        FlashcardItem(
            id = "fc_misc_3",
            subject = Subject.MISCELLANEOUS,
            topic = "Pregnancy Appendicitis Imaging",
            frontPrompt = "Pregnant patient with suspected appendicitis and inconclusive abdominal ultrasound: Next best imaging?",
            backAnswer = "MRI abdomen/pelvis WITHOUT IV gadolinium [HIGH] (or low-dose CT / surgical exploration if MRI unavailable — never let appendix perforate!).",
            mechanismNote = "Single diagnostic CT (10-25 mGy) is well below the 50-100 mGy fetal deterministic risk threshold.",
            highYieldTag = "US -> Non-Contrast MRI",
            guidelineTag = "ACR / ACOG 723"
        )
    )
}
