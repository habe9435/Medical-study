package com.example.data

import com.example.model.ExamTrack
import com.example.model.GuidelineDiscrepancy
import com.example.model.McqQuestion
import com.example.model.OnCourseExplanation
import com.example.model.OptionAudit
import com.example.model.Subject
import com.example.model.ThreeWayDiscrimination
import com.example.model.VisualDiagramType

object CurriculumQBankPart1 {

    val questions: List<McqQuestion> = listOf(
        // ===================== 1. SURGERY (3 Questions) =====================
        McqQuestion(
            id = "surg_1",
            subject = Subject.SURGERY,
            topic = "Sigmoid Volvulus & Large Bowel Obstruction",
            priorityTracks = listOf(ExamTrack.ERMP, ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG),
            stem = "A 58-year-old highland farmer presents with 3 days of progressive abdominal distension, colicky left lower quadrant pain, and obstipation. He has no prior abdominal surgeries and takes no medications. On examination, the abdomen is markedly tympanitic and asymmetrically distended without rebound tenderness or guarding. Upright abdominal radiograph shows a massive dilated colonic loop rising from the pelvis toward the right upper quadrant with a central double-wall crease.",
            vitalsAndLabs = listOf(
                "T 37.1 C",
                "BP 118/74 mmHg",
                "HR 94/min",
                "WBC 9,400/mm3",
                "Lactate 1.4 mmol/L"
            ),
            leadInQuestion = "After establishing IV access and nasogastric decompression, what is the next best step in management?",
            options = listOf(
                "Immediate exploratory laparotomy with Hartmann procedure",
                "Flexible sigmoidoscopy with rectal tube decompression",
                "Oral polyethylene glycol bowel preparation and serial exams",
                "Water-soluble contrast enema followed by discharge",
                "CT abdomen/pelvis with IV and oral contrast prior to any intervention"
            ),
            correctIndex = 1,
            visualDiagram = VisualDiagramType.SIGMOID_VOLVULUS_XRAY,
            visualCaption = "Abdominal radiograph schematic: Coffee-bean / bent inner-tube sign projecting toward RUQ.",
            explanation = OnCourseExplanation(
                phase1Probe = "Before choosing surgery vs endoscopy, ask: Are there any peritoneal signs, fever, leukocytosis, or elevated lactate suggesting colonic ischemia/gangrene?",
                phase2Solve = "Absence of fever, peritonitis, leukocytosis, or hyperlactatemia [HIGH] rules out strangulated/gangrenous volvulus. The coffee-bean loop pointing to the RUQ confirms uncomplicated sigmoid volvulus. In a viable patient without ischemia, endoscopic detorsion via flexible sigmoidoscopy (success ~75-90% [CHECK]) plus soft rectal tube placement decompresses the bowel safely, converting an emergent operation into an elective single-stage sigmoid colectomy during the same admission.",
                phase3Audit = listOf(
                    OptionAudit("A", "Immediate exploratory laparotomy with Hartmann procedure", false, "Indicated ONLY if peritoneal signs, hemodynamic instability, pneumoperitoneum, or necrotic mucosa on endoscopy are present."),
                    OptionAudit("B", "Flexible sigmoidoscopy with rectal tube decompression", true, "First-line for viable uncomplicated sigmoid volvulus; allows mucosal inspection and immediate decompression before elective resection."),
                    OptionAudit("C", "Oral polyethylene glycol bowel preparation and serial exams", false, "Contraindicated in mechanical large-bowel obstruction; precipitates perforation."),
                    OptionAudit("D", "Water-soluble contrast enema followed by discharge", false, "May confirm 'bird's beak' if diagnosis is unclear, but is inferior to sigmoidoscopy for mucosal viability assessment and carries high recurrence if discharged without resection."),
                    OptionAudit("E", "CT abdomen/pelvis with IV and oral contrast prior to any intervention", false, "Diagnosis is already classic on radiograph; oral contrast is contraindicated in obstruction and delays decompression.")
                ),
                phase4Pearl = "Viable sigmoid volvulus -> endoscopic detorsion + rectal tube, then elective sigmoid resection (40-60% recurrence [CHECK] without resection). Gangrenous volvulus -> immediate laparotomy + Hartmann resection (never detorse dead bowel!).",
                phase4TableTitle = "Sigmoid Volvulus Management Decision Matrix",
                phase4Headers = listOf("Clinical Status", "Mucosal / Peritoneal Finding", "Preferred Action"),
                phase4Rows = listOf(
                    listOf("Viable / Uncomplicated", "No peritonitis, normal lactate", "Flexible sigmoidoscopy + rectal tube -> elective resection"),
                    listOf("Strangulated / Gangrenous", "Rebound, fever, shock, black mucosa", "Resuscitate + emergent laparotomy (Hartmann)"),
                    listOf("Cecal Volvulus (Contrast)", "RUQ->LUQ loop, young/female", "Right hemicolectomy (endoscopy fails)")
                ),
                phase5Synapses = "Coffee-bean sign + NO peritonitis -> Scope first; Cecal volvulus -> Right hemicolectomy directly; Ischemia -> Straight to OR (do NOT untwist necrotic bowel to avoid reperfusion sepsis).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "NPO, isotonic IV fluid resuscitation, and NG decompression while checking for peritoneal signs.",
                    nextBestStep = "Flexible sigmoidoscopy with rectal tube decompression (if viable) -> elective sigmoidectomy.",
                    confirmatoryTest = "Abdominal CT (whirl sign) if plain radiograph is equivocal."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "ASCRS / UpToDate-consistent practice: Flexible sigmoidoscopy detorsion followed by elective laparoscopic sigmoid resection with primary anastomosis during index admission.",
                localEthiopianApproach = "Ethiopian STG 2021 / National Surgical Protocols: Because Ethiopia sits in the 'volvulus belt' with high gangrene presentation rates and limited flexible endoscopy in district hospitals, rigid proctosigmoidoscopy + rectal tube is used where feasible for viable cases, while primary resection/anastomosis vs Hartmann is decided intraoperatively based on bowel viability and nutritional status.",
                whyTheyDiffer = "High dietary fiber intake causes extreme redundant sigmoid loops in highland populations, delayed rural presentation increases gangrene risk, and flexible endoscopy availability varies outside tertiary centers."
            ),
            sourceCitation = "ASCRS Clinical Practice Guidelines; Bailey & Love; Ethiopian STG 2021."
        ),

        McqQuestion(
            id = "surg_2",
            subject = Subject.SURGERY,
            topic = "ATLS Trauma Triage & Perioperative Care",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.FMGE),
            stem = "A 29-year-old motorcyclist arrives 25 minutes after a high-speed collision. He is agitated and dyspneic. Breath sounds are absent over the left hemithorax with hyperresonance to percussion, distended neck veins, and tracheal deviation to the right. An open Grade IIIA tibial fracture is actively oozing.",
            vitalsAndLabs = listOf(
                "BP 78/46 mmHg",
                "HR 136/min",
                "RR 34/min",
                "SpO2 82% on NRB",
                "GCS 13"
            ),
            leadInQuestion = "What is the most appropriate immediate intervention?",
            options = listOf(
                "Obtain an upright portable chest radiograph to confirm pneumothorax",
                "Perform immediate needle decompression (4th/5th ICS anterior axillary line) or finger thoracostomy",
                "Administer 2 L warmed Ringer's lactate and cefazolin for the open fracture",
                "Perform endotracheal intubation before any chest procedure",
                "Perform emergent pericardiocentesis via subxiphoid approach"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "When obstructive shock presents with absent unilateral breath sounds and JVD, should you image first or decompress first?",
                phase2Solve = "Hypotension + unilateral absent breath sounds + hyperresonance + JVD + contralateral tracheal shift = tension pneumothorax (clinical diagnosis [HIGH]). Positive pressure ventilation (intubation) before decompression worsens venous return collapse and causes cardiac arrest. ATLS 10th ed recommends immediate needle decompression at the 4th/5th intercostal space anterior axillary line in adults (or finger thoracostomy), followed immediately by tube thoracostomy.",
                phase3Audit = listOf(
                    OptionAudit("A", "Obtain an upright portable chest radiograph", false, "Never delay decompression of tension pneumothorax for imaging; X-ray is fatal procrastination."),
                    OptionAudit("B", "Immediate needle decompression (4th/5th ICS AAL) or finger thoracostomy", true, "Immediately relieves intrathoracic pressure and restores preload in obstructive shock."),
                    OptionAudit("C", "Administer 2 L warmed RL and cefazolin", false, "Open fracture antibiotics (cefazolin within 1h [HIGH]) are crucial in Secondary Survey/circulation, but airway/breathing obstructive shock takes absolute precedence."),
                    OptionAudit("D", "Perform endotracheal intubation before chest procedure", false, "Positive-pressure ventilation rapidly converts partial tension into pulseless electrical activity."),
                    OptionAudit("E", "Emergent pericardiocentesis", false, "Cardiac tamponade causes JVD + hypotension + muffled heart sounds, but breath sounds remain bilateral and percussion is NOT hyperresonant.")
                ),
                phase4Pearl = "ATLS 10th Ed [HIGH]: Adult needle decompression moved from 2nd ICS MCL to 4th/5th ICS anterior-to-midaxillary line (thinner chest wall); follow immediately with 28-32 Fr chest tube.",
                phase4TableTitle = "Obstructive Shock in Trauma: Tension PTX vs Tamponade",
                phase4Headers = listOf("Feature", "Tension Pneumothorax", "Cardiac Tamponade"),
                phase4Rows = listOf(
                    listOf("Neck Veins", "Distended (unless hypovolemic)", "Distended (Beck triad)"),
                    listOf("Breath Sounds", "Absent unilaterally", "Equal bilaterally"),
                    listOf("Percussion", "Hyperresonant unilaterally", "Normal resonant"),
                    listOf("Immediate Action", "4th/5th ICS Needle / Finger Thoracostomy", "FAST + Pericardiocentesis / Thoracotomy")
                ),
                phase5Synapses = "Tension PTX = Clinical diagnosis (NO X-ray!) -> Decompress BEFORE intubation; Open fracture Grade III -> Cefazolin + Gentamicin within 1 hour (Ethiopian National Perioperative Guideline 2022 & ATLS).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Immediate needle decompression / finger thoracostomy at 4th-5th ICS anterior axillary line.",
                    nextBestStep = "Definitive tube thoracostomy + warm balanced crystalloid/blood resuscitation + IV cefazolin within 60 min.",
                    confirmatoryTest = "None prior to decompression; post-tube CXR confirms lung re-expansion and tube position."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "ATLS 10th Ed: 14G 8-cm angiocatheter at 4th/5th ICS AAL (adults), early balanced 1:1:1 massive transfusion (PRBC:FFP:Platelets) and TXA within 3 hours (CRASH-2).",
                localEthiopianApproach = "Ethiopian National Perioperative Guideline (2022) & STG 2021: Enforces mandatory pre-incision WHO Surgical Safety Checklist, prophylactic IV cefazolin 2 g [HIGH] within 60 minutes before incision for open fractures/clean-contaminated cases, and whole blood transfusion when component therapy is unavailable.",
                whyTheyDiffer = "Component blood banks (FFP/platelets) are centralized in major Ethiopian referral centers, making fresh whole blood and strict early TXA/antibiotic timing vital in regional hospitals."
            ),
            sourceCitation = "ATLS 10th Edition; Ethiopian National Perioperative Guideline (2022)."
        ),

        McqQuestion(
            id = "surg_3",
            subject = Subject.SURGERY,
            topic = "Thermal Burns & Fluid Resuscitation",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG, ExamTrack.INI_CET),
            stem = "A 70-kg man is brought to the emergency department 2 hours after a house fire. He has circumferential full-thickness burns involving the entire anterior torso, entire right upper extremity, and anterior right lower extremity. Soot is noted in the nares, and his voice is hoarse. Urine output via Foley catheter has been 10 mL over the last hour.",
            vitalsAndLabs = listOf(
                "BP 102/68 mmHg",
                "HR 118/min",
                "SpO2 95% on room air",
                "TBSA 36% (18% ant trunk + 9% RUE + 9% ant RLE)",
                "Carboxyhemoglobin 14%"
            ),
            leadInQuestion = "What is the most appropriate immediate management priority and calculated initial fluid rate?",
            options = listOf(
                "Secure early endotracheal intubation and infuse Ringer's lactate at 840 mL/hr for the next 6 hours",
                "Observe airway with pulse oximetry and infuse Ringer's lactate at 420 mL/hr for 8 hours",
                "Perform immediate escharotomy of the right leg and give oral rehydration",
                "Administer hypertonic saline bolus and delay intubation until stridor appears",
                "Give IV albumin 5% immediately at 1000 mL/hr and apply silver sulfadiazine before airway check"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Two traps exist here: (1) does SpO2 95% exclude inhalation injury, and (2) when does the 8-hour Parkland clock start?",
                phase2Solve = "Soot in nares + hoarseness = impending airway edema from thermal inhalation injury [HIGH]; pulse oximetry is falsely reassuring with COHb (14%). Intubate EARLY before supraglottic edema obliterates the glottis. For Parkland formula: 4 mL x 70 kg x 36% TBSA = 10,080 mL over 24 hours [HIGH]. Half (5,040 mL) must be given in the first 8 hours FROM TIME OF BURN. Since 2 hours have already elapsed, 5,040 mL / 6 remaining hours = 840 mL/hr (note: ABA consensus also allows 2 mL/kg/%TBSA for thermal burns to avoid over-resuscitation [CONTESTED], titrated to UOP 0.5 mL/kg/hr).",
                phase3Audit = listOf(
                    OptionAudit("A", "Early intubation + RL at 840 mL/hr for the next 6 hours", true, "Protects airway before edema closes it and correctly subtracts the 2 hours elapsed since burn injury from the first 8-hour half."),
                    OptionAudit("B", "Observe airway + 420 mL/hr for 8 hours", false, "Waiting for stridor risks failed airway; 420 mL/hr under-resuscitates (calculated over 12h instead of remaining 6h, or uses 2 mL without subtracting 2h)."),
                    OptionAudit("C", "Immediate leg escharotomy + oral hydration", false, "36% TBSA burn requires IV resuscitation; airway takes priority over escharotomy unless compartment syndrome is present."),
                    OptionAudit("D", "Hypertonic saline + delay intubation", false, "Delaying intubation in hoarseness + carbonaceous sputum is dangerous."),
                    OptionAudit("E", "Early 5% albumin + topical cream before airway", false, "Colloids are avoided in the first 8-24h due to capillary leak; airway is always Priority A.")
                ),
                phase4Pearl = "Parkland clock starts at TIME OF BURN, not ED arrival [HIGH]. Titrate RL to urine output 0.5 mL/kg/hr (adults) or 1 mL/kg/hr (children <30 kg). Standard pulse oximeter CANNOT distinguish COHb from oxyhemoglobin.",
                phase4TableTitle = "Burn Resuscitation & Airway Rules",
                phase4Headers = listOf("Parameter", "Target / Formula", "Evidence Tag"),
                phase4Rows = listOf(
                    listOf("Parkland Adult", "4 mL x kg x %TBSA (2nd/3rd deg only)", "[HIGH]"),
                    listOf("ABA Modified", "2 mL x kg x %TBSA (reduces fluid creep)", "[CONTESTED]"),
                    listOf("Urine Output Goal", "0.5 mL/kg/hr (30-50 mL/hr adult)", "[HIGH]"),
                    listOf("Inhalation Red Flags", "Hoarseness, carbonaceous sputum, singed hairs", "[HIGH]")
                ),
                phase5Synapses = "Hoarse burn victim + normal SpO2 -> Intubate now + 100% FiO2 (drops COHb t1/2 from ~320 min to ~75 min [CHECK]); circumferential full-thickness extremity burn with absent Doppler -> Escharotomy.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Early endotracheal intubation + 100% O2 + two large-bore IVs with RL.",
                    nextBestStep = "Titrate RL rate hourly to UOP 0.5 mL/kg/hr and assess neurovascular status for escharotomy.",
                    confirmatoryTest = "Arterial co-oximetry for carboxyhemoglobin & bronchoscopy for airway mucosa."
                )
            ),
            sourceCitation = "ATLS 10th Ed; ABA Burn Resuscitation Guidelines; Sabiston Textbook of Surgery."
        ),

        // ===================== 2. GYN/OBS (3 Questions) =====================
        McqQuestion(
            id = "gyn_1",
            subject = Subject.GYNOBS,
            topic = "Preeclampsia with Severe Features & Eclampsia",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.FMGE),
            stem = "A 24-year-old primigravida at 35 weeks' gestation presents with severe frontal headache, scotomata, and right upper quadrant pain. She has 3+ bilateral pedal edema and brisk patellar reflexes with 2 beats of clonus. Fetal heart rate is 142/min with moderate variability.",
            vitalsAndLabs = listOf(
                "BP 172/112 mmHg (repeated 15 min later: 170/110)",
                "HR 92/min",
                "Platelets 84,000/mm3",
                "AST 148 U/L",
                "Creatinine 1.3 mg/dL",
                "Urine protein 3+"
            ),
            leadInQuestion = "What is the most appropriate immediate management plan?",
            options = listOf(
                "Administer IV magnesium sulfate loading dose, IV labetalol/hydralazine for BP, and plan delivery after maternal stabilization",
                "Perform immediate crash cesarean delivery under general anesthesia before giving any medications",
                "Start oral nifedipine and discharge home with kick counts and 48-hour repeat labs",
                "Administer IV phenytoin for seizure prophylaxis and betamethasone for 48 hours before delivery",
                "Infuse IV furosemide 40 mg and restrict all fluids to lower blood pressure"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "At 35 weeks with severe headache, RUQ pain, platelets <100k, and AST >2x normal (HELLP spectrum), can you expectant-manage to 37 weeks?",
                phase2Solve = "BP >=160/110 mmHg + thrombocytopenia (<100,000) + transaminitis (>2x ULN) + cerebral/visual symptoms = Preeclampsia with severe features (HELLP overlap). Per ACOG & Williams Obstetrics, any severe feature at >=34+0 weeks [HIGH] mandates delivery after maternal stabilization. Immediate priorities: (1) IV magnesium sulfate (4-6 g loading over 15-20 min, then 1-2 g/hr [HIGH]) for seizure prophylaxis, (2) acute antihypertensive (IV labetalol, IV hydralazine, or immediate-release PO nifedipine) to bring BP <160/110 mmHg [HIGH] and prevent hemorrhagic stroke, and (3) expedite vaginal delivery (if favorable/stable) or cesarean.",
                phase3Audit = listOf(
                    OptionAudit("A", "IV MgSO4 + acute antihypertensive + delivery after stabilization", true, "Prevents eclamptic seizures and maternal CVA while addressing definitive cure (delivery at >=34w)."),
                    OptionAudit("B", "Immediate crash cesarean before medications", false, "Operating on severe hypertension without MgSO4 or BP control precipitates stroke and eclamptic seizure on induction."),
                    OptionAudit("C", "Oral nifedipine + discharge home", false, "Severe features require inpatient stabilization and delivery at >=34 weeks."),
                    OptionAudit("D", "IV phenytoin + delay 48h for steroids", false, "MgSO4 is vastly superior to phenytoin (Eclampsia Trial [HIGH]); >=34w with severe features/HELLP is NOT expectantly delayed 48h."),
                    OptionAudit("E", "IV furosemide", false, "Preeclampsia is a state of intravascular volume contraction; diuretics worsen uteroplacental perfusion unless pulmonary edema exists.")
                ),
                phase4Pearl = "Delivery is the ONLY definitive cure. At >=34 weeks with severe features -> stabilize (MgSO4 + BP <160/110) and deliver. Monitor MgSO4 toxicity clinically: loss of patellar reflexes first (7-10 mEq/L [CHECK]) -> RR <12/min -> cardiac arrest; antidote = IV calcium gluconate 1 g [HIGH].",
                phase4TableTitle = "Magnesium Sulfate Protocols: International vs Ethiopian OBS",
                phase4Headers = listOf("Regimen", "Loading Dose", "Maintenance", "Setting"),
                phase4Rows = listOf(
                    listOf("Zuspan (IV)", "4 g IV over 15-20 min", "1-2 g/hr continuous IV", "Infusion pump available (USMLE)"),
                    listOf("Pritchard (IV+IM)", "4 g IV + 10 g IM (5g each buttock)", "5 g IM q4h alternating buttocks", "Ethiopian OBS Protocol / District"),
                    listOf("Toxicity Antidote", "10% Calcium Gluconate 10 mL (1 g) IV", "Hold MgSO4 if RR<12, UOP<30mL/h, no DTR", "Universal [HIGH]")
                ),
                phase5Synapses = "Loss of DTRs on MgSO4 -> Stop infusion immediately and give 1 g IV Calcium Gluconate; BP >=160/110 -> Treat within 30-60 min [HIGH] with IV labetalol/hydralazine or PO nifedipine.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV MgSO4 loading dose + acute antihypertensive (IV labetalol/hydralazine or PO nifedipine).",
                    nextBestStep = "Initiate delivery (vaginal induction if reassuring/stable; cesarean for obstetric indications) once stabilized.",
                    confirmatoryTest = "CBC, CMP (AST/ALT, Cr), LDH, and 24-h urine or protein/Cr ratio (note: proteinuria is NOT required if severe features are present)."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "ACOG / Williams Obstetrics: IV Zuspan regimen (4-6 g IV load then 1-2 g/hr IV pump) and continuous fetal telemetry.",
                localEthiopianApproach = "Ethiopian Federal MOH Obstetric Management Protocol / STG 2021: Pritchard regimen (4 g IV slow push + 10 g deep IM, followed by 5 g IM q4h) is standard in health centers and hospitals lacking volumetric infusion pumps, with mandatory hourly monitoring of DTRs, RR >=16/min, and UOP >=30 mL/hr before each IM dose.",
                whyTheyDiffer = "Infusion pumps are scarce in peripheral facilities; IM maintenance prevents catastrophic accidental IV bolus overdose of magnesium."
            ),
            sourceCitation = "ACOG Practice Bulletin 222; Williams Obstetrics; Ethiopian MOH Obstetric Protocol."
        ),

        McqQuestion(
            id = "gyn_2",
            subject = Subject.GYNOBS,
            topic = "Postpartum Hemorrhage (PPH) Escalation Ladder",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 31-year-old G4P4 delivers a 4,200-g infant after a prolonged oxytocin-augmented labor. Ten minutes after placental delivery, she has brisk dark vaginal bleeding totaling 1,100 mL. On palpation, the uterine fundus is boggy and displaced above the umbilicus. Placenta appears intact, and speculum exam shows no cervical or vaginal lacerations. Oxytocin infusion and bimanual uterine massage have already been started.",
            vitalsAndLabs = listOf(
                "BP 86/54 mmHg",
                "HR 126/min",
                "RR 24/min",
                "Hb 8.9 g/dL (pending crossmatch)"
            ),
            leadInQuestion = "She has mild intermittent asthma but no hypertension. What is the best next pharmacologic step alongside fluid/blood resuscitation?",
            options = listOf(
                "Administer IM carboprost tromethamine (15-methyl PGF2alpha)",
                "Administer IM methylergonovine 0.2 mg + IV tranexamic acid 1 g",
                "Proceed immediately to emergency hysterectomy without further uterotonics",
                "Perform uterine curettage for retained products without ultrasound",
                "Administer IV terbutaline 0.25 mg to relax the lower segment"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Identify the exact cause among the 4 Ts (Tone, Trauma, Tissue, Thrombin) and check both contraindications: asthma vs hypertension!",
                phase2Solve = "Boggy uterus + intact placenta + no lacerations = Uterine Atony (Tone, ~70-80% of PPH [HIGH]). Second-line uterotonic selection is driven by comorbidities: Carboprost (PGF2alpha) causes bronchospasm and is CONTRAINDICATED in asthma [HIGH]. Methylergonovine (methergine) is contraindicated in hypertension, which she does NOT have (BP 86/54), making IM methylergonovine 0.2 mg appropriate. Crucially, the WOMAN trial proved IV tranexamic acid (TXA) 1 g given within 3 hours of birth reduces PPH death by ~31% [HIGH] across all causes.",
                phase3Audit = listOf(
                    OptionAudit("A", "IM carboprost tromethamine", false, "Contraindicated in asthma (causes severe bronchoconstriction)."),
                    OptionAudit("B", "IM methylergonovine 0.2 mg + IV TXA 1 g", true, "Safe without hypertension; combines rapid myometrial tetany with antifibrinolytic mortality benefit (WOMAN trial)."),
                    OptionAudit("C", "Immediate emergency hysterectomy", false, "Premature before failing second-line uterotonics, balloon tamponade, and compression sutures."),
                    OptionAudit("D", "Blind uterine curettage", false, "Placenta was intact and uterus is boggy (atony); curettage risks perforation/Asherman syndrome."),
                    OptionAudit("E", "IV terbutaline", false, "Tocolytic! Relaxes the uterus and worsens PPH (used only for uterine inversion or tachysystole).")
                ),
                phase4Pearl = "PPH Contraindication Pair [HIGH]: Asthma -> NO Carboprost; Hypertension/Preeclampsia -> NO Methylergonovine. Always give IV TXA 1 g within 3h of delivery (repeat once after 30 min if bleeding continues).",
                phase4TableTitle = "PPH Stepwise Escalation & Contraindications",
                phase4Headers = listOf("Step", "Intervention", "Key Contraindication / Local Note"),
                phase4Rows = listOf(
                    listOf("1st Line", "Bimanual massage + IV Oxytocin + IV TXA 1 g", "TXA must be <=3 hours from birth [HIGH]"),
                    listOf("2nd Line", "Methylergonovine 0.2 mg IM OR Carboprost 250 mcg IM", "Avoid Methergine in HTN; avoid Carboprost in Asthma"),
                    listOf("3rd Line", "Misoprostol 800 mcg SL/PR + Uterine Balloon Tamponade", "Ethiopian OBS: Condom-catheter balloon tamponade"),
                    listOf("Surgical", "B-Lynch suture -> O'Leary uterine artery ligation -> Hysterectomy", "If conservative measures fail")
                ),
                phase5Synapses = "Asthma + PPH -> Methergine/Misoprostol (NOT Carboprost); Preeclampsia + PPH -> Carboprost/Misoprostol (NOT Methergine); Refractory atony -> Condom/Bakri balloon + NASG.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Call for help, bimanual massage, large-bore IVs, oxytocin infusion, and empty bladder.",
                    nextBestStep = "IM methylergonovine 0.2 mg + IV TXA 1 g + type & crossmatch; escalate to uterine balloon tamponade if refractory.",
                    confirmatoryTest = "Bedside pelvic ultrasound (if retained tissue suspected) and coagulation panel/fibrinogen."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "ACOG / WHO: Bakri intrauterine balloon tamponade + massive transfusion protocol + interventional radiology uterine artery embolization where available.",
                localEthiopianApproach = "Ethiopian MOH PPH Protocol: Uses locally assembled sterile condom-catheter balloon tamponade (filled with 300-500 mL saline) and Non-Pneumatic Anti-Shock Garment (NASG) during transport from primary health centers to referral hospitals.",
                whyTheyDiffer = "Commercial Bakri balloons ($200+) and IR embolization are rarely stocked in district facilities, whereas condom-catheter + NASG achieve >85% survival stabilization at negligible cost."
            ),
            sourceCitation = "ACOG PPH Practice Bulletin 183; WOMAN Trial (Lancet 2017); Ethiopian MOH PPH Protocol."
        ),

        McqQuestion(
            id = "gyn_3",
            subject = Subject.GYNOBS,
            topic = "Cervical Cancer Screening & Abnormal Cytology",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.INI_CET),
            stem = "An asymptomatic 34-year-old woman presents for routine gynecologic preventive care. She has no history of abnormal cervical screening and is HIV-negative. Speculum examination shows a normal-appearing cervix. Two weeks later, her screening test returns as High-Grade Squamous Intraepithelial Lesion (HSIL) with positive high-risk HPV-16.",
            vitalsAndLabs = listOf(
                "BP 116/72 mmHg",
                "HIV rapid test: Negative",
                "Pregnancy test: Negative",
                "Cytology: HSIL, HPV-16 positive"
            ),
            leadInQuestion = "According to ASCCP guidelines, what is the next best step in management?",
            options = listOf(
                "Repeat Pap and HPV co-testing in 12 months",
                "Perform immediate diagnostic colposcopy with directed cervical biopsies (or expedited LEEP)",
                "Perform total abdominal hysterectomy immediately",
                "Administer 9-valent HPV vaccine and repeat cytology in 3 years",
                "Treat empirically with oral doxycycline and metronidazole"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Does HSIL + HPV-16 carry a >=4% or >=60% immediate CIN 3+ risk, and how does that drive ASCCP action?",
                phase2Solve = "Under 2019 ASCCP risk-based guidelines [HIGH], HSIL (especially with HPV-16) carries high immediate CIN 3+ risk (>4% threshold for colposcopy; often >=60% if HPV-16+ HSIL, allowing expedited excision/LEEP or colposcopy with biopsies). You NEVER wait 12 months on HSIL. Hysterectomy is NOT primary treatment for CIN without staging/excluding invasive carcinoma first.",
                phase3Audit = listOf(
                    OptionAudit("A", "Repeat co-testing in 12 months", false, "Acceptable for ASC-US/LSIL in select low-risk surveillance, never for HSIL."),
                    OptionAudit("B", "Immediate colposcopy with directed biopsies (or expedited LEEP)", true, "Mandatory tissue/diagnostic step to grade CIN 2/3 and exclude microinvasive squamous carcinoma."),
                    OptionAudit("C", "Total abdominal hysterectomy immediately", false, "If occult invasive cancer exists, simple hysterectomy is oncologically inadequate (requires radical hysterectomy/chemoradiation)."),
                    OptionAudit("D", "HPV vaccine and repeat in 3 years", false, "HPV vaccine is prophylactic, not therapeutic for existing HSIL."),
                    OptionAudit("E", "Doxycycline and metronidazole", false, "Treats cervicitis/PID, not high-grade dysplasia.")
                ),
                phase4Pearl = "Pregnancy exception [HIGH]: During pregnancy, colposcopy IS safe, but endocervical curettage (ECC) and LEEP are CONTRAINDICATED (unless frank invasive cancer suspected).",
                phase4TableTitle = "Cervical Screening: US/ASCCP vs Ethiopia Screen-and-Treat",
                phase4Headers = listOf("Setting", "Primary Screening Method", "Management of Positive Screen"),
                phase4Rows = listOf(
                    listOf("US / USPSTF + ASCCP", "Cytology q3y (21-29); hrHPV q5y or co-test (30-65)", "Colposcopy +/- LEEP based on CIN 3+ risk"),
                    listOf("Ethiopia MOH / WHO", "VIA (Visual Inspection with Acetic Acid) 30-49y (25y if HIV+)", "Same-visit Cryotherapy or Thermal Ablation if eligible")
                ),
                phase5Synapses = "HSIL -> Colposcopy/LEEP (never wait); Pregnant + HSIL -> Colposcopy ONLY (NO ECC, NO LEEP); Ethiopia primary care -> Acetowhite VIA + single-visit thermal ablation.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Counsel patient and schedule immediate colposcopy (or expedited LEEP if non-pregnant and HPV-16+ HSIL).",
                    nextBestStep = "Loop Electrosurgical Excision Procedure (LEEP) or cold-knife conization if CIN 2/3 confirmed.",
                    confirmatoryTest = "Colposcopy-directed cervical biopsy (histopathology)."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "USPSTF / ASCCP: Cytology and/or primary hrHPV testing starting at age 21/25, followed by colposcopy and histopathology before ablation/excision.",
                localEthiopianApproach = "Ethiopian National Cervical Cancer Prevention Guideline (WHO 'Screen-and-Treat'): Visual Inspection with Acetic Acid (VIA) for women aged 30-49 (or >=25 years if HIV-positive, every 3 years) with immediate same-day cryotherapy or thermal ablation for eligible acetowhite lesions.",
                whyTheyDiffer = "Pathology turnaround and multi-visit follow-up cause severe loss-to-follow-up in rural settings; single-visit VIA screen-and-treat maximizes pre-cancer cure."
            ),
            sourceCitation = "2019 ASCCP Risk-Based Guidelines; USPSTF; Ethiopian MOH Cervical Cancer Guideline."
        ),

        // ===================== 3. PEDIATRICS (3 Questions) =====================
        McqQuestion(
            id = "peds_1",
            subject = Subject.PEDIATRICS,
            topic = "Severe Acute Malnutrition (SAM) & Rehydration",
            priorityTracks = listOf(ExamTrack.ERMP, ExamTrack.USMLE_STEP_3, ExamTrack.FMGE),
            stem = "An 18-month-old boy presents with 4 days of watery non-bloody diarrhea and lethargy. Weight-for-height Z-score is -3.8 SD, mid-upper arm circumference (MUAC) is 10.6 cm, and he has bilateral pitting edema over the dorsum of both feet. Mucous membranes are dry and skin turgor returns slowly, but his radial pulse is palpable, extremities are warm, and capillary refill is 2 seconds.",
            vitalsAndLabs = listOf(
                "T 35.8 C",
                "HR 132/min",
                "BP 82/52 mmHg",
                "Glucose 52 mg/dL",
                "K+ 2.8 mEq/L",
                "Na+ 129 mEq/L"
            ),
            leadInQuestion = "What is the most appropriate fluid rehydration strategy right now?",
            options = listOf(
                "Give rapid IV 0.9% normal saline bolus 20 mL/kg over 15 minutes",
                "Administer ReSoMal orally or via NG tube at 5 mL/kg every 30 min for 2 hours, then 5-10 mL/kg/hr",
                "Administer standard WHO high-sodium ORS aggressively at 75 mL/kg over 4 hours",
                "Give IV furosemide 1 mg/kg to mobilize the bilateral pedal edema first",
                "Restrict all fluids and start high-protein F-100 therapeutic milk immediately"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Is this child in decompensated septic/hypovolemic shock, or is he dehydrated WITH severe acute malnutrition (SAM)?",
                phase2Solve = "MUAC <11.5 cm + WFH <-3 SD + bilateral pitting edema = Severe Acute Malnutrition (Kwashiorkor/Marasmic-Kwashiorkor [HIGH]). Critically, his extremities are warm, pulse is strong, and cap refill is 2 s — he is NOT in shock. In SAM, cardiac muscle is atrophic and total body sodium is high despite low serum Na+ (reductive adaptation). Standard rapid IV boluses or high-sodium standard ORS precipitate fatal heart failure and pulmonary edema! Use ReSoMal (low Na+ 45 mEq/L, high K+ 40 mEq/L [CHECK]) orally/NG at 5 mL/kg q30min x 2h, plus warming, dextrose/F-75, and empiric antibiotics.",
                phase3Audit = listOf(
                    OptionAudit("A", "Rapid IV 20 mL/kg 0.9% NS bolus", false, "Deadly in non-shock SAM; causes acute volume overload and heart failure. Reserve slow IV (15 mL/kg over 1h of half-strength Darrow/RL+5%D) ONLY for true shock."),
                    OptionAudit("B", "ReSoMal PO/NG 5 mL/kg q30m x 2h then 5-10 mL/kg/hr", true, "Low-sodium, potassium-rich ReSoMal corrects dehydration safely while avoiding sodium overload and hypokalemia."),
                    OptionAudit("C", "Standard WHO ORS 75 mL/kg over 4h", false, "Too much sodium (75 mEq/L) and too little potassium for SAM physiology."),
                    OptionAudit("D", "IV furosemide for pedal edema", false, "Edema in kwashiorkor is due to hypoalbuminemia/oxidative endothelial injury, NOT fluid overload; diuretics worsen intravascular depletion."),
                    OptionAudit("E", "Start F-100 immediately", false, "F-100 high-protein/high-calorie feed in the stabilization phase triggers refeeding syndrome; always start F-75 first [HIGH].")
                ),
                phase4Pearl = "SAM 10-Step Rule [HIGH]: Treat Hypoglycemia (<54 mg/dL), Hypothermia (<35.5 C), Dehydration (ReSoMal, NO routine IV!), Electrolytes (give K+/Mg++, NEVER iron in Phase 1!), Infection (universal broad-spectrum abx even without fever), and start F-75 (NOT F-100).",
                phase4TableTitle = "Pediatric Rehydration: Well-Nourished vs Severe Acute Malnutrition",
                phase4Headers = listOf("Clinical Feature", "Well-Nourished (Nelson/AAP)", "SAM (WHO / Ethiopian IMNCI)"),
                phase4Rows = listOf(
                    listOf("Some Dehydration", "WHO Low-Osmolarity ORS 75 mL/kg / 4h", "ReSoMal PO/NG 5 mL/kg q30m x2h, then 5-10 mL/kg/h"),
                    listOf("True Shock", "20 mL/kg 0.9% NS or RL rapid bolus", "15 mL/kg over 1 hr (half-strength RL/D5) + watch RR/HR"),
                    listOf("Initial Feeding", "Age-appropriate diet immediately", "F-75 starter formula (75 kcal/100 mL), NO Iron in Phase 1")
                ),
                phase5Synapses = "SAM + Pedal Edema -> NEVER give diuretics, NEVER give Iron in stabilization phase (feeds bacterial growth/free radicals), ALWAYS give F-75 before F-100.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Check/treat hypoglycemia (<54 mg/dL with 5 mL/kg D10W) and hypothermia, then start ReSoMal 5 mL/kg q30m.",
                    nextBestStep = "Empiric IV ampicillin + gentamicin (or amoxicillin if uncomplicated) + F-75 feeds + potassium/magnesium.",
                    confirmatoryTest = "MUAC (<11.5 cm), weight-for-height Z-score (<-3 SD), and blood glucose/electrolytes."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "Nelson Pediatrics / AAP (well-nourished child): 20 mL/kg isotonic crystalloid boluses for hypovolemia and standard ORS.",
                localEthiopianApproach = "Ethiopian SAM Management Guideline / WHO IMNCI: Strict avoidance of IV boluses unless decompensated shock is proven, mandatory ReSoMal, F-75 stabilization before F-100/Plumpy'Nut, and universal empiric antibiotics.",
                whyTheyDiffer = "High SAM burden in sub-Saharan Africa means misapplying standard 20-40 mL/kg boluses to malnourished myocardium causes iatrogenic pulmonary edema (proven in FEAST trial [HIGH])."
            ),
            sourceCitation = "WHO SAM Guidelines; Ethiopian IMNCI / SAM Protocol; Nelson Textbook of Pediatrics."
        ),

        McqQuestion(
            id = "peds_2",
            subject = Subject.PEDIATRICS,
            topic = "Pediatric GI Emergency: Intussusception",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG, ExamTrack.ERMP),
            stem = "A 9-month-old previously healthy boy is brought in for episodic inconsolable crying lasting 10 minutes during which he draws his knees up to his chest, followed by periods of lethargy. He had two episodes of non-bilious vomiting and one loose stool mixed with dark red mucus. On exam, an elongated sausage-shaped mass is palpated in the right upper quadrant, and the right lower quadrant feels relatively empty. Abdomen is soft without guarding.",
            vitalsAndLabs = listOf(
                "T 37.3 C",
                "HR 138/min",
                "BP 92/58 mmHg",
                "Cap refill <2 sec",
                "WBC 10,800/mm3"
            ),
            leadInQuestion = "After IV hydration and surgical team notification, what is the diagnostic and therapeutic step of choice?",
            options = listOf(
                "Abdominal ultrasound followed by pneumatic (air) or hydrostatic enema reduction",
                "Upper GI contrast series to rule out midgut malrotation",
                "Immediate exploratory laparotomy with manual resection",
                "Oral erythromycin prokinetic trial and discharge",
                "Stool culture and oral azithromycin for infectious dysentery"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Why is ultrasound the diagnostic gold standard here, and what contraindication would force you straight to the OR instead of an enema?",
                phase2Solve = "Age 6-36 months + episodic colicky pain drawing legs up + lethargy between episodes + currant-jelly stool + RUQ sausage mass (Dance sign = empty RLQ) = Ileocolic Intussusception [HIGH]. Abdominal ultrasound shows the 'target' or 'doughnut' sign (sensitivity ~98-100% [HIGH]). Because the patient has NO peritonitis, perforation, or refractory shock, non-operative pneumatic (air) or hydrostatic saline enema under ultrasound/fluoroscopy guidance is both diagnostic and curative (~80-90% success).",
                phase3Audit = listOf(
                    OptionAudit("A", "Ultrasound followed by pneumatic/hydrostatic enema reduction", true, "Safe, radiation-sparing diagnosis and first-line non-operative reduction in a stable child without peritonitis."),
                    OptionAudit("B", "Upper GI contrast series", false, "Gold standard for malrotation with midgut volvulus (bilious vomiting in neonates), not ileocolic intussusception."),
                    OptionAudit("C", "Immediate exploratory laparotomy", false, "Reserved for peritonitis, free air on X-ray, hemodynamic instability, or failed enema reduction."),
                    OptionAudit("D", "Oral erythromycin", false, "Contraindicated; macrolides are associated with hypertrophic pyloric stenosis in young infants, not intussusception treatment."),
                    OptionAudit("E", "Stool culture + azithromycin", false, "Currant-jelly stool reflects mucosal ischemia/sloughing from intussusception; missing it leads to bowel necrosis.")
                ),
                phase4Pearl = "Age clue [HIGH]: >2 years old or recurrent intussusception -> suspect pathologic lead point (Meckel diverticulum, Henoch-Schonlein purpura, polyp, or lymphoma). In infants 6-18m, most are idiopathic post-viral Peyer patch hypertrophy.",
                phase4TableTitle = "Pediatric Acute GI Emergencies Differentiation",
                phase4Headers = listOf("Condition", "Typical Age", "Vomiting / Stool", "Gold Standard / Action"),
                phase4Rows = listOf(
                    listOf("Pyloric Stenosis", "2-8 weeks", "Non-bilious projectile; olive mass", "US -> Pyloromyotomy (after correcting hypoCl/hypoK alkalosis!)"),
                    listOf("Malrotation / Volvulus", "<1 month (neonates)", "BILIOUS vomiting (surgical emergency)", "Upper GI series (corkscrew) -> Ladd procedure"),
                    listOf("Intussusception", "6-36 months", "Lethargy + currant-jelly stool", "US (target sign) -> Air/saline enema (if no peritonitis)")
                ),
                phase5Synapses = "Currant-jelly stool + episodic lethargy -> Ultrasound target sign -> Air/saline enema; If FREE AIR or PERITONITIS -> Straight to OR!",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "NPO, IV isotonic fluid resuscitation, NG decompression if persistent vomiting, and surgical consult.",
                    nextBestStep = "Pneumatic or hydrostatic enema reduction (if stable and no peritonitis).",
                    confirmatoryTest = "Abdominal ultrasound (target/pseudokidney sign)."
                )
            ),
            sourceCitation = "Nelson Textbook of Pediatrics; APSA / AAP Pediatric Surgery Guidelines."
        ),

        McqQuestion(
            id = "peds_3",
            subject = Subject.PEDIATRICS,
            topic = "Early-Onset Neonatal Sepsis & Jaundice",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 36-hour-old term male neonate born at 38 weeks via spontaneous vaginal delivery (maternal rupture of membranes 22 hours prior to delivery, no intrapartum antibiotics) develops poor feeding, temperature instability, grunting, and scleral icterus. Birth weight is 3.2 kg.",
            vitalsAndLabs = listOf(
                "T 35.4 C",
                "HR 176/min",
                "RR 68/min",
                "Total Bilirubin 16.8 mg/dL (Indirect 15.9)",
                "WBC 3,400/mm3 (neutropenia)",
                "Glucose 44 mg/dL"
            ),
            leadInQuestion = "What is the most appropriate immediate management?",
            options = listOf(
                "Reassure mother that physiologic jaundice peaks at day 3-5 and recheck bilirubin in 24 hours",
                "Correct hypoglycemia, obtain blood/CSF cultures, start IV ampicillin + gentamicin, and initiate intensive phototherapy",
                "Start oral amoxicillin and delay phototherapy until total bilirubin exceeds 20 mg/dL",
                "Perform immediate double-volume exchange transfusion before obtaining cultures",
                "Give IV ceftriaxone + vancomycin as first-line empiric therapy in a 36-hour-old neonate"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "At 36 hours of life, is bilirubin 16.8 mg/dL physiologic or pathologic — and what does maternal PROM + hypothermia + leukopenia signal?",
                phase2Solve = "Prolonged ROM (>=18h [HIGH]) without intrapartum prophylaxis + hypothermia + tachypnea + leukopenia = Early-Onset Neonatal Sepsis (GBS, E. coli, Listeria [HIGH]). Additionally, TSB 16.8 mg/dL at 36 hours of life with sepsis risk factors exceeds AAP neurotoxicity phototherapy threshold [HIGH] (pathologic hyperbilirubinemia driven by sepsis/hemolysis). Management: (1) IV D10W bolus 2 mL/kg [HIGH] for glucose 44 mg/dL, (2) blood culture + LP if stable, (3) IV ampicillin + gentamicin (covers GBS, E. coli, Listeria), and (4) intensive phototherapy.",
                phase3Audit = listOf(
                    OptionAudit("A", "Reassure physiologic jaundice", false, "Jaundice with sepsis signs or TSB exceeding hour-specific nomogram at 36h is pathologic."),
                    OptionAudit("B", "Correct glucose + cultures + IV ampicillin/gentamicin + phototherapy", true, "Addresses life-threatening hypoglycemia, covers early neonatal pathogens including Listeria, and lowers neurotoxic unconjugated bilirubin."),
                    OptionAudit("C", "Oral amoxicillin + wait for TSB >20", false, "Neonatal sepsis requires parenteral antibiotics; delaying phototherapy risks acute bilirubin encephalopathy (kernicterus)."),
                    OptionAudit("D", "Immediate exchange transfusion before stabilization", false, "Exchange transfusion is reserved for TSB at exchange threshold (~20-25 mg/dL depending on age/risk) or signs of acute bilirubin encephalopathy (opisthotonos, high-pitched cry), or failure of intensive phototherapy."),
                    OptionAudit("E", "IV ceftriaxone + vancomycin", false, "CRITICAL TRAP: Ceftriaxone displaces bilirubin from albumin (worsening kernicterus) and precipitates fatal calcium-ceftriaxone complexes in neonates; NEVER give ceftriaxone in hyperbilirubinemic neonates [HIGH].")
                ),
                phase4Pearl = "NEVER give Ceftriaxone to a jaundiced neonate (displaces bilirubin -> kernicterus + biliary sludging/calcium precipitation [HIGH]); use Ampicillin + Gentamicin (or Cefotaxime if meningitis/renal failure).",
                phase4TableTitle = "Early-Onset Sepsis & Neonatal Hyperbilirubinemia Traps",
                phase4Headers = listOf("Clinical Scenario", "First-Line Regimen / Action", "Critical Contraindication"),
                phase4Rows = listOf(
                    listOf("Early Sepsis (<72h)", "IV Ampicillin + Gentamicin", "Avoid Ceftriaxone in jaundiced neonates [HIGH]"),
                    listOf("Neonatal Hypoglycemia", "IV D10W 2 mL/kg bolus + infusion", "Do NOT use D50W (hyperosmolarity/IVH risk)"),
                    listOf("Kernicterus Signs", "Immediate double-volume exchange transfusion", "Do not wait for repeat labs if opisthotonic")
                ),
                phase5Synapses = "36h neonate + PROM + hypothermia + jaundice -> Ampicillin + Gentamicin (NEVER Ceftriaxone!) + Phototherapy + D10W 2 mL/kg.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV D10W 2 mL/kg for hypoglycemia, thermoregulation, and blood culture.",
                    nextBestStep = "IV ampicillin + gentamicin + intensive phototherapy (+ LP if hemodynamically stable).",
                    confirmatoryTest = "Blood/CSF culture and hour-specific Bhutani/AAP 2022 bilirubin nomogram."
                )
            ),
            sourceCitation = "AAP 2022 Hyperbilirubinemia Guidelines; Nelson Pediatrics; Ethiopian NICU Protocol / STG 2021."
        ),

        // ===================== 4. ETHICS (3 Questions) =====================
        McqQuestion(
            id = "eth_1",
            subject = Subject.ETHICS,
            topic = "End-of-Life Care, Withdrawal of Life Support & 2025/2026 Ethiopian Ethics",
            priorityTracks = listOf(ExamTrack.ERMP, ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET),
            stem = "A 68-year-old man with end-stage anoxic brain injury after cardiac arrest has remained mechanically ventilated in the ICU for 3 weeks with absent cortical responses and severe multi-organ failure. His family requests withdrawal of mechanical ventilation so he may pass peacefully without prolonged suffering. In this Ethiopian referral hospital, the attending intensivist agrees that continued life-sustaining support is medically non-beneficial.",
            vitalsAndLabs = listOf(
                "GCS 3T (off sedation 72h)",
                "MAP 64 mmHg on norepinephrine",
                "Lactate 4.8 mmol/L",
                "Cr 4.1 mg/dL"
            ),
            leadInQuestion = "Under the 2025/2026 Ethiopian medical ethics regulatory framework (compared with US Step 3 standards), what is the required procedural step before withdrawing mechanical ventilation?",
            options = listOf(
                "Withdraw ventilation immediately based solely on the attending physician's verbal agreement with one relative",
                "Obtain formal multi-professional clinical/ethics committee consensus, verify futility/prognosis, and complete strict legal/family documentation",
                "Administer a lethal IV potassium chloride bolus to hasten comfort (active euthanasia)",
                "Refuse all family discussions because withdrawal of ventilation is universally identical to murder in all jurisdictions",
                "Discharge the patient home on a manual bag-valve mask without palliative planning"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Distinguish active euthanasia from withdrawing non-beneficial life-sustaining treatment (passive withdrawal), and examine how Ethiopian 2025/2026 consensus requirements differ from single-surrogate US autonomy.",
                phase2Solve = "Active euthanasia (administering a lethal agent like KCl) is strictly prohibited in BOTH US medical ethics and Ethiopian law [HIGH]. However, withdrawing futile/non-beneficial life-sustaining support (passive withdrawal with palliative comfort) is ethically permissible when rigorous safeguards are met. Under 2025/2026 Ethiopian medical ethics proclamations/directives, withdrawing life-sustaining support requires multi-professional medical and ethics committee consensus confirming irreversible futility, informed family consensus, and formal medico-legal documentation — rather than a unilateral bedside decision.",
                phase3Audit = listOf(
                    OptionAudit("A", "Immediate unilateral withdrawal by one doctor + one relative", false, "Bypasses required multi-professional consensus and formal documentation under Ethiopian 2025/2026 ethics frameworks."),
                    OptionAudit("B", "Multi-professional consensus, ethics review, and formal documentation", true, "Satisfies 2025/2026 Ethiopian regulatory safeguards for withdrawing life-sustaining care while transitioning to dignified palliative comfort."),
                    OptionAudit("C", "Administer lethal IV KCl bolus", false, "Active euthanasia / physician-assisted hastening with lethal agents is illegal and unethical in both frameworks."),
                    OptionAudit("D", "Refuse all family discussion", false, "Violates beneficence, non-maleficence (preventing futile suffering), and family-centered palliative communication."),
                    OptionAudit("E", "Discharge on manual BVM without palliative plan", false, "Abandonment; fails standard palliative and ethical duties.")
                ),
                phase4Pearl = "Ethics Rule [HIGH]: Withdrawal of futile life support + comfort-focused opioids/sedation for dyspnea = ethically/legally distinct from active euthanasia. In Ethiopia (2025/2026 directives), ALWAYS document multi-professional consensus + ethics committee approval before terminal extubation.",
                phase4TableTitle = "End-of-Life & Withdrawal of Support: Global vs Ethiopia 2025/2026",
                phase4Headers = listOf("Framework", "Decision Authority", "Legal / Procedural Guardrail"),
                phase4Rows = listOf(
                    listOf("USMLE / US Bioethics", "Patient advance directive -> Surrogate (Substituted Judgment -> Best Interests)", "No ethics committee required if surrogate & team agree; active euthanasia illegal"),
                    listOf("Ethiopia (2025/2026 Proclamations)", "Multi-professional team + Hospital Ethics Committee + Family consensus", "Strict written documentation of medical futility; active euthanasia strictly prohibited"),
                    listOf("Palliative Principle", "Double Effect (morphine/midazolam for distress)", "Permissible when intent is symptom relief, never hastening death")
                ),
                phase5Synapses = "Withdrawing ventilator != Active euthanasia; US -> Advance directive / Surrogate hierarchy; Ethiopia 2025/2026 -> Multi-professional + Ethics Committee consensus + written documentation.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Convene multidisciplinary ICU + neurology prognosis assessment and family meeting.",
                    nextBestStep = "Obtain formal multi-professional ethics committee consensus and signed withdrawal/palliative care documentation.",
                    confirmatoryTest = "Serial neurologic exams off sedation (and EEG/apnea test if brain death criteria are evaluated)."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "USMLE / AMA Code of Medical Ethics: Competent patient's living will or designated durable power of attorney / surrogate decides via substituted judgment without mandatory ethics committee sign-off when team and family agree.",
                localEthiopianApproach = "2025/2026 Ethiopian Medical Ethics Proclamations / EFDA-MOH Directives: Withdrawal of life-sustaining treatment (passive withdrawal) requires formal multi-professional consensus, hospital ethics committee endorsement, confirmed medical futility, and strict legal documentation.",
                whyTheyDiffer = "Prevents premature unilateral withdrawal in resource-limited ICUs, protects clinicians from criminal liability, and respects collective family-community decision norms."
            ),
            sourceCitation = "AMA Code of Medical Ethics; 2025/2026 Ethiopian Medical Ethics Proclamations."
        ),

        McqQuestion(
            id = "eth_2",
            subject = Subject.ETHICS,
            topic = "Informed Consent, Capacity & Emergency Exception",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG, ExamTrack.ERMP),
            stem = "A 38-year-old devout Jehovah's Witness is brought to the emergency department by paramedics after a penetrating stab wound to the abdomen. He is alert, oriented x4, understands the risks of hemorrhagic death, and explicitly refuses all blood products, though he consents to surgery and crystalloids. Ten minutes later in the operating room under general anesthesia, his hemoglobin drops to 4.8 g/dL and systolic BP is 65 mmHg.",
            vitalsAndLabs = listOf(
                "Pre-op: Alert, Oriented x4, Capacity intact",
                "Intra-op: BP 65/40 mmHg",
                "Hb 4.8 g/dL"
            ),
            leadInQuestion = "What is the ethically and legally appropriate action regarding blood transfusion?",
            options = listOf(
                "Transfuse 2 units of packed RBCs immediately under the emergency doctrine",
                "Withhold blood products and continue non-blood volume/vasopressor/cell-saver alternatives",
                "Obtain emergency consent from his spouse in the waiting room to override his refusal",
                "Seek a rapid court order while holding surgery until transfusion is permitted",
                "Transfuse only plasma and platelets without informing the family"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Does losing consciousness under anesthesia erase a competent adult's contemporaneous refusal?",
                phase2Solve = "An adult with intact decision-making capacity has the absolute ethical and legal right (Autonomy [HIGH]) to refuse life-saving treatment, including blood transfusion, even if refusal leads to death. Emergency implied consent applies ONLY when capacity/wishes are unknown. A spouse or court CANNOT override a competent adult's prior informed refusal. Use cell-saver (if patient consented to closed-loop autologous salvage), TXA, crystalloids, and surgical hemostasis.",
                phase3Audit = listOf(
                    OptionAudit("A", "Transfuse PRBCs under emergency doctrine", false, "Battery! Emergency exception applies only when the patient lacks capacity AND wishes are unknown."),
                    OptionAudit("B", "Withhold blood products and use non-blood alternatives", true, "Respects valid informed refusal made while fully capacitated."),
                    OptionAudit("C", "Ask spouse to override", false, "Surrogates cannot override an explicit, competent patient's decision."),
                    OptionAudit("D", "Court order to force transfusion", false, "Courts consistently uphold competent adults' refusal of blood (unlike minor children, where parens patriae allows life-saving transfusion!)."),
                    OptionAudit("E", "Secretly transfuse plasma/platelets", false, "Deception and battery; violates autonomy and veracity.")
                ),
                phase4Pearl = "Adult vs Minor Blood Refusal [HIGH]: Competent Adult refuses blood -> RESPECT refusal. Parents refuse life-saving blood for a Minor child -> OVERRIDE parental refusal (emergency treatment first, court/ethics backing; child's life prevails).",
                phase4TableTitle = "Decision-Making Capacity vs Competence & Consent Exceptions",
                phase4Headers = listOf("Scenario", "Ethical / Legal Rule", "Action"),
                phase4Rows = listOf(
                    listOf("Competent Adult Refusal", "Autonomy prevails even if fatal", "Respect refusal; offer non-blood care"),
                    listOf("Parents Refuse for Minor (Emergent)", "Beneficence / Parens patriae", "Treat child immediately; involve legal/ethics"),
                    listOf("Incapacitated + No Surrogate + Emergent", "Implied emergency consent", "Treat immediately to save life/limb")
                ),
                phase5Synapses = "Adult Jehovah's Witness with capacity -> NO blood; Pediatric patient whose parents refuse life-saving blood -> TRANSFUSE immediately.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Assess and document the 4 pillars of capacity (Understand, Appreciate, Reason, Express choice).",
                    nextBestStep = "Honor refusal of blood intraoperatively; optimize surgical hemostasis, TXA, crystalloids, and consented bloodless alternatives.",
                    confirmatoryTest = "Formal capacity assessment (clinical bedside evaluation, NOT psychiatry consult required by default)."
                )
            ),
            sourceCitation = "USMLE Step 3 Bioethics Standards; AMA Ethics; Ethiopian Health Professionals Ethics Code."
        ),

        McqQuestion(
            id = "eth_3",
            subject = Subject.ETHICS,
            topic = "Confidentiality, Medical Error Disclosure & Duty to Warn",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "During an inpatient medicine rotation, a resident accidentally prescribes 10x the intended dose of IV insulin (100 units instead of 10 units) to a 64-year-old diabetic patient. The nurse catches the error 20 minutes after infusion starts when the patient becomes diaphoretic with a capillary glucose of 38 mg/dL. After immediate IV D50W administration, the patient fully recovers without neurologic deficit.",
            vitalsAndLabs = listOf(
                "Before D50W: BG 38 mg/dL, HR 118/min",
                "Post-D50W: BG 124 mg/dL, Alert & oriented"
            ),
            leadInQuestion = "What is the ethically and professionally required next action regarding the patient?",
            options = listOf(
                "Say nothing because the patient recovered fully without permanent harm",
                "Disclose the error promptly, honestly, and empathetically to the patient and file a root-cause safety report",
                "Tell the patient his diabetes worsened spontaneously to preserve trust in the hospital",
                "Wait until discharge and include a vague note in the electronic summary only",
                "Blame the pharmacy and nursing staff during the family discussion"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "Does absence of permanent harm eliminate the ethical duty to disclose a medical error that reached the patient?",
                phase2Solve = "Truth-telling (veracity) and patient safety standards [HIGH] mandate prompt, transparent, non-defensive disclosure of ANY error that reached the patient and caused clinical impact (even transient hypoglycemia). Simultaneously, file an internal non-punitive incident/root-cause analysis (RCA) report (e.g., CPOE dose alerts, high-alert double-checks) to prevent recurrence.",
                phase3Audit = listOf(
                    OptionAudit("A", "Say nothing because no permanent harm", false, "Violates veracity and transparency; errors that reach the patient with clinical effect must be disclosed."),
                    OptionAudit("B", "Prompt, honest disclosure + RCA safety report", true, "Upholds patient autonomy/trust and drives system-level safety improvement (Swiss cheese model)."),
                    OptionAudit("C", "Fabricate spontaneous worsening", false, "Deception destroys trust and constitutes unethical concealment."),
                    OptionAudit("D", "Delay until discharge in vague note", false, "Disclosure must be timely and direct in person."),
                    OptionAudit("E", "Blame pharmacy/nursing", false, "Unprofessional blame-shifting; systems engineering focuses on process fixes, not scapegoating.")
                ),
                phase4Pearl = "Error Disclosure Rule [HIGH]: Disclose facts + apologize empathetically + explain corrective steps + file non-punitive RCA. Never alter medical records retroactively (add an addendum if needed).",
                phase4TableTitle = "Confidentiality & Disclosure Matrix",
                phase4Headers = listOf("Ethical Dilemma", "Standard Action", "Key Exception"),
                phase4Rows = listOf(
                    listOf("Medical Error Reaching Patient", "Honest prompt disclosure + RCA", "Near-miss caught BEFORE reaching patient: RCA mandatory, disclosure optional"),
                    listOf("Credible Threat of Violence", "Duty to Warn/Protect victim & police (Tarasoff)", "Overrides confidentiality"),
                    listOf("HIV+ Patient Refuses Partner Disclosure", "Intensive counseling first -> public health/partner notification per law", "Ethiopia STG: assisted partner notification protocol")
                ),
                phase5Synapses = "Error reached patient -> Disclose + RCA; Never alter old chart notes (write dated addendum); System failure > individual blame.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Stabilize the patient clinically (IV D50W, serial glucose monitoring).",
                    nextBestStep = "Conduct honest, empathetic in-person disclosure with attending/team and submit safety RCA report.",
                    confirmatoryTest = "Root-cause analysis (fishbone/Swiss cheese review) of CPOE and high-alert medication workflow."
                )
            ),
            sourceCitation = "USMLE Step 3 Patient Safety & Ethics; WHO Patient Safety Curriculum; Ethiopian MOH Quality Standard."
        ),

        // ===================== 5. PSYCHIATRY (3 Questions) =====================
        McqQuestion(
            id = "psych_1",
            subject = Subject.PSYCHIATRY,
            topic = "Neuroleptic Malignant Syndrome vs Serotonin Syndrome",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG, ExamTrack.INI_CET),
            stem = "A 32-year-old man with schizophrenia was switched to haloperidol 3 days ago for acute agitation. He now presents with high fever, confusion, profuse diaphoresis, and severe generalized stiffness. On examination, his muscles exhibit uniform 'lead-pipe' rigidity across all ranges of motion without clonus or hyperreflexia. Urine is dark tea-colored.",
            vitalsAndLabs = listOf(
                "T 40.2 C",
                "BP 168/104 mmHg (labile)",
                "HR 128/min",
                "CK 18,400 U/L",
                "WBC 15,600/mm3",
                "Cr 1.9 mg/dL"
            ),
            leadInQuestion = "What is the most appropriate immediate management?",
            options = listOf(
                "Stop haloperidol, give aggressive IV hydration, external cooling, and administer dantrolene or bromocriptine",
                "Stop haloperidol and administer IV cyproheptadine 12 mg",
                "Administer benztropine IM and continue haloperidol at half dose",
                "Give succinylcholine for rapid sequence intubation",
                "Start propranolol and acetaminophen alone while observing"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Look at the reflex and tone exam: 'lead-pipe' rigidity + hyporeflexia vs hyperreflexia + inducible/ocular clonus. Which toxidrome is this?",
                phase2Solve = "Recent dopamine antagonist (haloperidol) + fever (40.2 C) + autonomic instability + lead-pipe rigidity + rhabdomyolysis (CK 18,400, AKI) = Neuroleptic Malignant Syndrome (NMS [HIGH]). Pathophysiology is central D2 receptor blockade in hypothalamus (hyperthermia) and nigrostriatal tract (rigidity). First steps: immediately STOP haloperidol, aggressive IV 0.9% NS hydration (prevent myoglobinuric ATN), cooling, benzodiazepines, and dantrolene (blocks RyR1 calcium release in muscle) or bromocriptine (D2 agonist).",
                phase3Audit = listOf(
                    OptionAudit("A", "Stop haloperidol + IV fluids + cooling + dantrolene/bromocriptine", true, "Addresses D2 blockade, halts skeletal muscle hypermetabolism, and prevents rhabdomyolysis renal failure."),
                    OptionAudit("B", "IV cyproheptadine", false, "5-HT2A antagonist used for Serotonin Syndrome (not available IV anyway — PO/NG only), which presents with hyperreflexia and clonus."),
                    OptionAudit("C", "Benztropine + continue haloperidol", false, "Never continue the offending antipsychotic in NMS; anticholinergics treat acute dystonia, NOT NMS (can worsen hyperthermia by blocking sweating)."),
                    OptionAudit("D", "Succinylcholine", false, "Depolarizing paralytic risks lethal hyperkalemia in rhabdomyolysis and triggers Malignant Hyperthermia! Use rocuronium if intubation needed."),
                    OptionAudit("E", "Propranolol + acetaminophen alone", false, "Acetaminophen is ineffective in hypothalamic/muscular hyperthermia; physical cooling and definitive NMS therapy are required.")
                ),
                phase4Pearl = "NMS vs Serotonin Syndrome [HIGH]: NMS = Lead-pipe rigidity + bradyreflexia + high CK + days onset -> Dantrolene / Bromocriptine. Serotonin Syndrome = Hyperreflexia + Clonus (especially ankle/ocular) + diarrhea + hours onset -> Cyproheptadine.",
                phase4TableTitle = "Drug-Induced Hyperthermic Emergencies",
                phase4Headers = listOf("Feature", "NMS", "Serotonin Syndrome", "Malignant Hyperthermia"),
                phase4Rows = listOf(
                    listOf("Trigger", "Antipsychotics (D2 block)", "SSRIs/MAOIs/Linezolid/Tramadol", "Halothane / Succinylcholine"),
                    listOf("Onset", "Days to weeks", "Minutes to <24 hours", "Minutes in OR"),
                    listOf("Neuromuscular", "Lead-pipe rigidity, hyporeflexia", "Hyperreflexia, clonus, mydriasis", "Masseter spasm, rigidity, high ETCO2"),
                    listOf("Specific Rx", "Dantrolene + Bromocriptine", "Benzos + Cyproheptadine (PO)", "IV Dantrolene 2.5 mg/kg [HIGH]")
                ),
                phase5Synapses = "Lead-pipe + dark urine (CK) -> NMS -> Stop D2 blocker + Dantrolene/Bromocriptine; Clonus + diarrhea -> Serotonin Syndrome -> Cyproheptadine.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Discontinue haloperidol immediately, initiate aggressive IV crystalloid resuscitation and active cooling.",
                    nextBestStep = "Administer dantrolene (for severe rigidity/hyperthermia) and/or bromocriptine + monitor urine output/CK/K+.",
                    confirmatoryTest = "Clinical diagnosis supported by markedly elevated serum CK, leukocytosis, and myoglobinuria."
                )
            ),
            sourceCitation = "DSM-5-TR; APA Practice Guidelines; Harrison's Principles of Internal Medicine."
        ),

        McqQuestion(
            id = "psych_2",
            subject = Subject.PSYCHIATRY,
            topic = "Bipolar Disorder & Lithium Toxicity",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET, ExamTrack.FMGE),
            stem = "A 46-year-old woman with bipolar I disorder stable on lithium carbonate 900 mg/day for 6 years started taking ibuprofen 800 mg TID 10 days ago for knee osteoarthritis. Over the past 3 days, she developed coarse hand tremors, ataxia, slurred speech, vomiting, and confusion. ECG shows flattened T waves.",
            vitalsAndLabs = listOf(
                "BP 108/66 mmHg",
                "HR 88/min",
                "Lithium level 3.2 mEq/L",
                "Cr 2.4 mg/dL (baseline 0.8)",
                "Na+ 135 mEq/L"
            ),
            leadInQuestion = "What is the most appropriate immediate management?",
            options = listOf(
                "Hold lithium and ibuprofen, give IV 0.9% normal saline, and initiate urgent hemodialysis",
                "Administer oral activated charcoal immediately to bind lithium in the gut",
                "Give IV furosemide 40 mg to accelerate renal clearance",
                "Administer sodium polystyrene sulfonate (Kayexalate) orally",
                "Reduce lithium dose to 300 mg/day and recheck level in 1 week"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Why did ibuprofen precipitate lithium toxicity, and why is activated charcoal useless here?",
                phase2Solve = "NSAIDs inhibit renal prostaglandins -> afferent arteriolar vasoconstriction -> decreased GFR -> increased proximal tubular reabsorption of lithium [HIGH] (same mechanism with thiazides and ACEi!). Acute-on-chronic lithium level of 3.2 mEq/L WITH severe neurotoxicity (ataxia, slurred speech, confusion) AND AKI (Cr 2.4) meets EXTRIP/board criteria for urgent hemodialysis [HIGH], alongside stopping lithium/NSAID and giving IV 0.9% NS to restore GFR and Na+ competition.",
                phase3Audit = listOf(
                    OptionAudit("A", "Hold lithium/NSAID + IV 0.9% NS + urgent hemodialysis", true, "Restores renal sodium-coupled clearance and rapidly removes dialyzable small-ion lithium in severe neurotoxicity + AKI."),
                    OptionAudit("B", "Activated charcoal", false, "CLASSIC TRAP: Charcoal does NOT bind elemental metals/ions (Lithium, Iron, Lead, Alcohols, Cyanide) [HIGH]."),
                    OptionAudit("C", "IV furosemide", false, "Volume depletion worsens proximal Na+/Li+ reabsorption and renal toxicity."),
                    OptionAudit("D", "Sodium polystyrene sulfonate", false, "Used for hyperkalemia, not lithium toxicity."),
                    OptionAudit("E", "Reduce lithium to 300 mg/day", false, "Continuing any lithium during toxicity with Cr 2.4 is dangerous.")
                ),
                phase4Pearl = "Drugs that raise Lithium levels [HIGH]: NSAIDs (except aspirin/sulindac less), Thiazides, ACE inhibitors/ARBs, and dehydration. Charcoal does NOT bind Lithium! Hemodialysis if Li+ >4.0 mEq/L [CHECK], or >2.5 mEq/L with severe neurotoxicity/AKI.",
                phase4TableTitle = "Lithium Adverse Effects & Drug Interactions",
                phase4Headers = listOf("System / Trigger", "Presentation", "Key Management"),
                phase4Rows = listOf(
                    listOf("Chronic Renal", "Nephrogenic Diabetes Insipidus (polyuria)", "Amiloride (blocks ENaC Li+ uptake) [HIGH]"),
                    listOf("Endocrine", "Hypothyroidism (5-15%), Hyperparathyroidism", "Check TSH/Ca2+ q6-12m; treat with levothyroxine"),
                    listOf("Teratogenicity", "Ebstein anomaly (atrialized RV, TR)", "Avoid in 1st trimester if possible; fetal echo"),
                    listOf("Acute Toxicity", "Coarse tremor, ataxia, dysarthria, seizures", "Stop Li + IV NS + Hemodialysis (NO charcoal)")
                ),
                phase5Synapses = "Bipolar patient starts NSAID/Thiazide/ACEi -> Ataxia/coarse tremor -> Check Li+ & Cr -> IV NS + Dialysis (NEVER charcoal; Amiloride treats Li-induced NDI!).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Discontinue lithium and ibuprofen, start IV 0.9% NS resuscitation, and obtain nephrology consult.",
                    nextBestStep = "Emergent hemodialysis (given severe neurotoxicity + AKI + Li 3.2 mEq/L).",
                    confirmatoryTest = "Serum lithium level + basic metabolic panel (Cr, Na+, K+) + ECG."
                )
            ),
            sourceCitation = "EXTRIP Workgroup Lithium Guidelines; APA Bipolar Guidelines; Goldfrank's Toxicologic Emergencies."
        ),

        McqQuestion(
            id = "psych_3",
            subject = Subject.PSYCHIATRY,
            topic = "Severe Alcohol Withdrawal (Delirium Tremens) & Wernicke",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 52-year-old man admitted 60 hours ago for tibial fracture repair becomes profoundly agitated, disoriented to time and place, and picks at imaginary insects on his bedsheets. He has a 20-year history of heavy daily alcohol use. Exam reveals diaphoresis, coarse tremor, spider angiomas, and mild ascites.",
            vitalsAndLabs = listOf(
                "T 38.4 C",
                "BP 176/102 mmHg",
                "HR 134/min",
                "AST 140 U/L, ALT 62 U/L",
                "Albumin 2.7 g/dL",
                "Glucose 64 mg/dL"
            ),
            leadInQuestion = "What is the most appropriate immediate pharmacotherapy?",
            options = listOf(
                "IV thiamine 500 mg followed by IV lorazepam symptom-triggered dosing (CIWA-Ar) and dextrose",
                "IV 50% dextrose immediately followed by oral haloperidol 5 mg",
                "IV chlordiazepoxide infusion without thiamine",
                "Oral disulfiram and propranolol monotherapy",
                "IV phenytoin loading dose for seizure prevention"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Two critical rules in one stem: (1) Why Lorazepam instead of Diazepam/Chlordiazepoxide here, and (2) which goes first — Thiamine or Dextrose?",
                phase2Solve = "Onset 48-96 hours post-last drink + disorientation + visual/tactile hallucinations + fever + tachycardia + hypertension = Delirium Tremens (DTs, mortality ~5-15% untreated [CHECK]). Benzodiazepines are first-line via GABA-A potentiation [HIGH]. Because he has cirrhosis signs (AST>ALT 2:1, low albumin, ascites, spider angiomas), choose LOT benzos (Lorazepam, Oxazepam, Temazepam) metabolized by glucuronidation rather than hepatic CYP oxidation [HIGH] to avoid prolonged oversedation. Always give parenteral Thiamine BEFORE or with dextrose to prevent precipitating Wernicke encephalopathy [HIGH].",
                phase3Audit = listOf(
                    OptionAudit("A", "IV thiamine + IV lorazepam (CIWA-Ar) + dextrose", true, "Safe in hepatic dysfunction (LOT benzo) and prevents Wernicke encephalopathy while treating lethal autonomic storm."),
                    OptionAudit("B", "IV D50W before thiamine + haloperidol", false, "Dextrose before thiamine depletes remaining cofactor for pyruvate dehydrogenase -> acute Wernicke encephalopathy; haloperidol lowers seizure threshold and ignores GABA withdrawal."),
                    OptionAudit("C", "Chlordiazepoxide without thiamine", false, "Chlordiazepoxide has long-acting active metabolites cleared by hepatic oxidation (accumulates in cirrhosis) and omits thiamine."),
                    OptionAudit("D", "Disulfiram + propranolol", false, "Disulfiram is for abstinence maintenance, NOT acute withdrawal; beta-blockers mask tachycardia without preventing DTs seizures."),
                    OptionAudit("E", "IV phenytoin", false, "Phenytoin is INEFFECTIVE for alcohol withdrawal seizures [HIGH]; benzodiazepines prevent and treat them.")
                ),
                phase4Pearl = "Alcohol Withdrawal Timeline [HIGH]: 6-24h = Tremulousness/Mild withdrawal; 12-48h = Alcoholic hallucinosis (intact orientation!) & withdrawal seizures; 48-96h = Delirium Tremens (disoriented + autonomic storm). Cirrhosis -> LOT benzos (Lorazepam/Oxazepam/Temazepam).",
                phase4TableTitle = "Alcohol Withdrawal & Nutrition Rules",
                phase4Headers = listOf("Clinical State", "Agent of Choice", "Key Trap"),
                phase4Rows = listOf(
                    listOf("DTs + Normal Liver", "IV Diazepam or Chlordiazepoxide", "Phenobarbital if benzo-refractory"),
                    listOf("DTs + Cirrhosis / Elderly", "IV Lorazepam (glucuronidated)", "Avoid diazepam/chlordiazepoxide accumulation"),
                    listOf("Suspected Wernicke", "IV Thiamine 500 mg TID x 2-3d", "Give BEFORE glucose [HIGH]"),
                    listOf("Withdrawal Seizure", "IV Lorazepam / Diazepam", "Phenytoin does NOT work [HIGH]")
                ),
                phase5Synapses = "Cirrhosis + DTs -> Lorazepam; Thiamine BEFORE Dextrose; Hallucinosis = intact sensorium (12-48h) vs DTs = disoriented + fever/HTN (48-96h).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV Thiamine 500 mg, check/correct glucose & electrolytes (Mg2+, K+, PO4), and start IV lorazepam.",
                    nextBestStep = "ICU admission with symptom-triggered IV lorazepam titration per CIWA-Ar / RASS.",
                    confirmatoryTest = "Clinical diagnosis; exclude head trauma (CT head), meningitis, or sepsis as alternate delirium causes."
                )
            ),
            sourceCitation = "ASAM Alcohol Withdrawal Guideline (2020); DSM-5-TR; Harrison's."
        )
    )
}
