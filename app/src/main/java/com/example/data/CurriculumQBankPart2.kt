package com.example.data

import com.example.model.ExamTrack
import com.example.model.GuidelineDiscrepancy
import com.example.model.McqQuestion
import com.example.model.OnCourseExplanation
import com.example.model.OptionAudit
import com.example.model.Subject
import com.example.model.ThreeWayDiscrimination
import com.example.model.VisualDiagramType

object CurriculumQBankPart2 {

    val questions: List<McqQuestion> = listOf(
        // ===================== 6. DERMATOLOGY (3 Questions) =====================
        McqQuestion(
            id = "derm_1",
            subject = Subject.DERMATOLOGY,
            topic = "Stevens-Johnson Syndrome / Toxic Epidermal Necrolysis (SJS/TEN)",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 27-year-old man started carbamazepine 16 days ago for post-traumatic trigeminal neuralgia. Three days ago he developed fever, sore throat, and burning eyes. Today he has painful dusky erythematous macules and atypical target lesions over the chest and face with epidermal sloughing when gentle lateral pressure is applied. Severe hemorrhagic crusting involves the lips, oral mucosa, and bilateral conjunctivae. Detached plus detachable skin covers 34% of body surface area.",
            vitalsAndLabs = listOf(
                "T 38.9 C",
                "BP 104/66 mmHg",
                "HR 114/min",
                "Detached/detachable BSA: 34%",
                "Bicarbonate 19 mEq/L",
                "BUN 24 mg/dL"
            ),
            leadInQuestion = "What is the most important immediate step in management?",
            options = listOf(
                "Immediately discontinue carbamazepine, admit to a burn/ICU unit for fluid/wound/ophthalmology care",
                "Continue carbamazepine at half dose and add oral amoxicillin-clavulanate",
                "Start high-dose IV acyclovir alone for herpes simplex-associated erythema multiforme",
                "Apply topical betamethasone ointment and discharge with artificial tears",
                "Perform urgent debridement of all intact blisters and wrap with silver sulfadiazine"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Classify BSA (<10% vs 10-30% vs >30%) and identify the single intervention proven to reduce mortality immediately.",
                phase2Solve = "Drug start 1-3 weeks prior (carbamazepine, allopurinol, lamotrigine, TMP-SMX [HIGH]) + painful dusky targetoid skin + >=2 mucosal surfaces (oral, ocular) + positive Nikolsky sign + >30% BSA detachment = Toxic Epidermal Necrolysis (TEN [HIGH]; <10% = SJS, 10-30% = SJS/TEN overlap). Immediate cessation of the culprit drug is the primary mortality-reducing action, followed by burn-unit-level supportive care (warmed fluids, non-adherent dressings, early ophthalmology consult to prevent symblepharon/blindness).",
                phase3Audit = listOf(
                    OptionAudit("A", "Stop carbamazepine + burn/ICU supportive + ophthalmology care", true, "Halts CD8+ T-cell / granulysin-mediated keratinocyte apoptosis and prevents sepsis, hypovolemia, and corneal scarring."),
                    OptionAudit("B", "Halve carbamazepine + amoxicillin-clavulanate", false, "Continuing the trigger is lethal; prophylactic empiric antibiotics without infection worsen MDR sepsis."),
                    OptionAudit("C", "IV acyclovir alone", false, "Erythema multiforme major (usually HSV/Mycoplasma) has raised typical 3-zone targets and minimal detachment (<10% BSA); this is drug-induced TEN."),
                    OptionAudit("D", "Discharge with topical steroid", false, "34% BSA TEN carries ~30%+ mortality and requires inpatient ICU/burn care."),
                    OptionAudit("E", "Debride intact blisters + silver sulfadiazine", false, "Leave detached/intact epidermis as a biologic dressing; avoid sulfa-based silver sulfadiazine in drug hypersensitivity [HIGH].")
                ),
                phase4Pearl = "BSA Cutoffs [HIGH]: <10% = SJS; 10-30% = SJS/TEN Overlap; >30% = TEN. NEVER give systemic prophylactic antibiotics without signs of sepsis, and NEVER use silver sulfadiazine (sulfa cross-risk).",
                phase4TableTitle = "SCORTEN Prognostic Criteria & SJS/TEN Cutoffs",
                phase4Headers = listOf("Entity", "BSA Detached", "Typical Trigger / Pathology"),
                phase4Rows = listOf(
                    listOf("SJS", "<10% BSA", "Drugs (Allopurinol, Anticonvulsants, TMP-SMX, Nevirapine)"),
                    listOf("SJS/TEN Overlap", "10-30% BSA", "Full-thickness epidermal necrosis + >=2 mucosae"),
                    listOf("TEN", ">30% BSA", "High sepsis/ARDS risk; SCORTEN (Age>40, HR>120, Ca/Malignancy, BSA>10%, BUN>28, HCO3<20, Glu>252)"),
                    listOf("SSSS (Contrast)", "Variable, NO mucosal lesions", "S. aureus exfoliative toxin cleaves Desmoglein-1 (superficial)")
                ),
                phase5Synapses = "Carbamazepine/Allopurinol + Mucosal crusting + >30% Nikolsky+ -> TEN -> Stop drug + Burn unit + Ophthalmology; HLA-B*1502 increases carbamazepine SJS risk in Asian ancestry [HIGH].",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Immediately discontinue carbamazepine and transfer to ICU/burn unit for hemodynamic and airway protection.",
                    nextBestStep = "Consult ophthalmology within 24h, provide non-adherent wound care, warmed IV fluids, and nutritional support.",
                    confirmatoryTest = "Skin punch biopsy (full-thickness epidermal necrosis with subepidermal split) if diagnosis is uncertain."
                )
            ),
            sourceCitation = "UK/BAD SJS-TEN Guidelines; Fitzpatrick's Dermatology; Harrison's."
        ),

        McqQuestion(
            id = "derm_2",
            subject = Subject.DERMATOLOGY,
            topic = "Autoimmune Vesiculobullous Disorders: Pemphigus vs Pemphigoid",
            priorityTracks = listOf(ExamTrack.NEET_PG, ExamTrack.INI_CET, ExamTrack.USMLE_STEP_3),
            stem = "A 56-year-old woman presents with painful, non-healing oral ulcers for 2 months followed by flaccid blisters over her trunk and scalp that rupture easily, leaving raw, weeping erosions. Lateral pressure on perilesional normal skin produces shearing of the epidermis. Direct immunofluorescence (DIF) of perilesional skin demonstrates intercellular net-like IgG and C3 deposition throughout the epidermis.",
            vitalsAndLabs = listOf(
                "T 37.0 C",
                "BP 122/76 mmHg",
                "Nikolsky sign: Positive",
                "DIF: Intercellular 'fishnet' IgG"
            ),
            leadInQuestion = "What is the target autoantigen and first-line systemic treatment?",
            options = listOf(
                "Desmoglein 1 and 3; high-dose systemic corticosteroids plus rituximab (or steroid-sparing immunosuppressant)",
                "Hemidesmosome BP180/BP230; superpotent topical clobetasol alone",
                "Epidermal transglutaminase; strict gluten-free diet and dapsone",
                "Type VII collagen; oral hydroxychloroquine",
                "IgA at dermal papillae tips; oral acyclovir"
            ),
            correctIndex = 0,
            visualDiagram = VisualDiagramType.PEMPHIGUS_VS_PEMPHIGOID,
            visualCaption = "Histologic cleavage plane: Intraepidermal acantholysis (Pemphigus Vulgaris) vs Subepidermal split (Bullous Pemphigoid).",
            explanation = OnCourseExplanation(
                phase1Probe = "Compare oral mucosal involvement, blister tenseness, Nikolsky sign, and DIF pattern between Pemphigus Vulgaris and Bullous Pemphigoid.",
                phase2Solve = "Painful oral erosions + flaccid, easily ruptured blisters + positive Nikolsky sign + intercellular 'fishnet / chicken-wire' IgG on DIF = Pemphigus Vulgaris [HIGH]. Autoantibodies target Desmoglein 3 (mucosal) and Desmoglein 1 (cutaneous), causing intraepidermal suprabasal acantholysis ('tombstone' basal cells). First-line therapy is high-dose systemic corticosteroids + anti-CD20 rituximab (or azathioprine/mycophenolate mofetil).",
                phase3Audit = listOf(
                    OptionAudit("A", "Desmoglein 1/3; systemic corticosteroids + rituximab/immunosuppressant", true, "Directly matches PV autoantigen, DIF fishnet IgG, and first-line remission induction."),
                    OptionAudit("B", "BP180/BP230; topical clobetasol", false, "Describes Bullous Pemphigoid (elderly, TENSE blisters, oral sparing, Nikolsky negative, LINEAR IgG at dermoepidermal junction)."),
                    OptionAudit("C", "Epidermal transglutaminase; gluten-free + dapsone", false, "Describes Dermatitis Herpetiformis (pruritic grouped vesicles on elbows/knees, granular IgA at dermal papillae)."),
                    OptionAudit("D", "Type VII collagen; hydroxychloroquine", false, "Type VII collagen is Epidermolysis Bullosa Acquisita; hydroxychloroquine treats SLE/porphyria cutanea tarda."),
                    OptionAudit("E", "IgA dermal papillae; acyclovir", false, "Mixes Dermatitis Herpetiformis DIF with viral therapy.")
                ),
                phase4Pearl = "Pemphigus Vulgaris [HIGH] = 'V'ulgaris is 'V'ery severe (oral ulcers, flaccid bullae, Nikolsky +, fishnet intraepidermal IgG, Desmoglein 1/3). Bullous Pemphigoid = 'P'emphigoid has 'P'lump tense bullae (elderly, oral sparing, Nikolsky -, linear BMZ IgG, BP180).",
                phase4TableTitle = "Autoimmune Bullous Diseases Comparison",
                phase4Headers = listOf("Disease", "Blister / Oral", "Nikolsky", "DIF / Antigen"),
                phase4Rows = listOf(
                    listOf("Pemphigus Vulgaris", "Flaccid; Oral ALWAYS +", "Positive", "Fishnet IgG / Desmoglein 1 & 3"),
                    listOf("Bullous Pemphigoid", "Tense; Oral rare", "Negative", "Linear BMZ IgG / BP180 & BP230"),
                    listOf("Dermatitis Herpetiformis", "Grouped pruritic vesicles; Celiac", "Negative", "Granular IgA tips / eTG")
                ),
                phase5Synapses = "Fishnet IgG + Tombstone basal cells + Oral erosions -> Pemphigus Vulgaris (Desmoglein 1/3 -> Prednisone + Rituximab).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Obtain lesional biopsy (H&E) and perilesional biopsy (DIF) while providing gentle wound care.",
                    nextBestStep = "Start systemic prednisone + rituximab (or azathioprine/MMF).",
                    confirmatoryTest = "Direct immunofluorescence (DIF) of perilesional normal skin showing intercellular IgG."
                )
            ),
            sourceCitation = "EADV / BAD Pemphigus Vulgaris Guidelines; Bolognia Dermatology."
        ),

        McqQuestion(
            id = "derm_3",
            subject = Subject.DERMATOLOGY,
            topic = "Purpura Fulminans / Meningococcemia & Necrotizing Infections",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.FMGE),
            stem = "A 19-year-old university dormitory student presents with 8 hours of high fever, severe myalgias, headache, and rapidly spreading non-blanching stellate petechiae and purpura over his trunk and legs. He is lethargic with nuchal rigidity.",
            vitalsAndLabs = listOf(
                "T 39.6 C",
                "BP 84/50 mmHg",
                "HR 134/min",
                "Platelets 68,000/mm3",
                "INR 1.8"
            ),
            leadInQuestion = "What is the most appropriate immediate action?",
            options = listOf(
                "Administer IV ceftriaxone immediately and fluid resuscitate before lumbar puncture or CT",
                "Perform immediate lumbar puncture first and wait for Gram stain before giving antibiotics",
                "Order head CT first, then lumbar puncture, then start antibiotics",
                "Give oral doxycycline for Rocky Mountain spotted fever and discharge if afebrile",
                "Administer IV hydrocortisone alone for Waterhouse-Friderichsen syndrome without antibiotics"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "When a septic patient with thrombocytopenia (68k) and coagulopathy (INR 1.8) has purpura + meningitis, should LP precede antibiotics?",
                phase2Solve = "Acute fever + shock + non-blanching petechiae/purpura + meningitis in a young adult in close quarters (dormitory) = Meningococcemia (Neisseria meningitidis [HIGH]) with DIC/purpura fulminans. Never delay IV ceftriaxone (2 g IV [HIGH]) for CT or LP! Furthermore, platelets <50-100k/INR >1.4 is a contraindication to immediate LP (spinal hematoma risk). Give blood cultures (if zero delay) + immediate IV ceftriaxone + crystalloid resuscitation + close-contact chemoprophylaxis (rifampin, ciprofloxacin, or ceftriaxone [HIGH]).",
                phase3Audit = listOf(
                    OptionAudit("A", "Immediate IV ceftriaxone + fluids BEFORE LP or CT", true, "Every 30-60 min antibiotic delay steeply increases mortality in meningococcal shock."),
                    OptionAudit("B", "LP before antibiotics", false, "Fatal delay plus high risk of epidural hematoma with INR 1.8 and platelets 68,000."),
                    OptionAudit("C", "CT -> LP -> Antibiotics", false, "Delays bactericidal therapy for hours."),
                    OptionAudit("D", "Oral doxycycline + discharge", false, "RMSF presents with centripetal palms/soles rash after tick bite; meningococcal shock is an ICU emergency."),
                    OptionAudit("E", "Hydrocortisone without antibiotics", false, "Adrenal hemorrhage (Waterhouse-Friderichsen) requires stress-dose steroids ONLY alongside emergent bactericidal ceftriaxone.")
                ),
                phase4Pearl = "Suspected Meningococcemia [HIGH] -> Immediate IV Ceftriaxone BEFORE LP/CT. Prophylaxis for close contacts (<24h): Single-dose PO Ciprofloxacin 500 mg (adults), IM Ceftriaxone (pregnant), or PO Rifampin x 2 days.",
                phase4TableTitle = "Febrile Petechial / Purpuric Rash Emergencies",
                phase4Headers = listOf("Condition", "Distribution & Clue", "Immediate Action"),
                phase4Rows = listOf(
                    listOf("Meningococcemia", "Trunk/extremities, rapid shock, dorms", "Immediate IV Ceftriaxone + fluids (NO LP delay)"),
                    listOf("RMSF", "Wrists/ankles -> trunk (centripetal), tick", "Immediate PO/IV Doxycycline (even children <8y!)"),
                    listOf("Necrotizing Fasciitis", "Pain out of proportion, crepitus, bullae", "Immediate surgical debridement + Vanc + Pip-Tazo + Clinda")
                ),
                phase5Synapses = "Dorm student + fever + non-blanching purpura + shock -> Immediate IV Ceftriaxone (never wait for LP!) + droplet isolation x24h + close-contact cipro/rifampin.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Immediate IV ceftriaxone 2 g + isotonic crystalloid resuscitation (draw blood cultures simultaneously without delaying abx).",
                    nextBestStep = "ICU vasopressors if fluid-refractory shock, droplet precautions, and contact chemoprophylaxis.",
                    confirmatoryTest = "Blood culture / skin lesion aspirate Gram stain (Gram-negative diplococci) or PCR."
                )
            ),
            sourceCitation = "IDSA Bacterial Meningitis Guidelines; WHO Meningococcal Guidelines; Ethiopian STG 2021."
        ),

        // ===================== 7. ENT (3 Questions) =====================
        McqQuestion(
            id = "ent_1",
            subject = Subject.ENT,
            topic = "Peritonsillar Abscess (Quinsy) vs Deep Neck Infections",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 22-year-old man presents with 4 days of worsening right-sided sore throat, odynophagia, drooling, and a muffled 'hot-potato' voice. On exam, he has marked trismus limiting mouth opening to 1.5 cm, unilateral swelling of the right anterior tonsillar pillar, and deviation of the uvula to the left.",
            vitalsAndLabs = listOf(
                "T 38.6 C",
                "BP 124/78 mmHg",
                "HR 106/min",
                "SpO2 98% on room air",
                "WBC 16,200/mm3"
            ),
            leadInQuestion = "What is the most appropriate next step in management?",
            options = listOf(
                "Perform needle aspiration (or incision & drainage) of the abscess and start IV ampicillin-sulbactam + dexamethasone",
                "Prescribe oral amoxicillin alone and schedule routine ENT follow-up in 1 week",
                "Obtain immediate lateral neck radiograph and perform blind digital palpation",
                "Perform immediate bilateral elective tonsillectomy in the ED",
                "Administer racemic epinephrine and discharge after 2 hours of observation"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Differentiate Peritonsillar Abscess from Epiglottitis and Retropharyngeal Abscess based on trismus, uvular deviation, and airway stability.",
                phase2Solve = "Unilateral tonsillar pillar bulge + contralateral uvular deviation + trismus + 'hot-potato' voice = Peritonsillar Abscess (Quinsy [HIGH]), typically polymicrobial (Group A Strep, Fusobacterium, S. aureus). Antibiotics alone fail to penetrate an organized abscess cavity. Management requires drainage (needle aspiration or I&D) plus polymicrobial beta-lactamase-resistant IV antibiotics (ampicillin-sulbactam or clindamycin) and single-dose dexamethasone to reduce edema/trismus.",
                phase3Audit = listOf(
                    OptionAudit("A", "Needle aspiration/I&D + IV ampicillin-sulbactam + dexamethasone", true, "Source control via drainage plus anaerobic/GAS coverage is definitive treatment."),
                    OptionAudit("B", "Oral amoxicillin alone", false, "Abscesses require drainage; amoxicillin also misses beta-lactamase-producing anaerobes."),
                    OptionAudit("C", "Blind digital palpation + lateral neck X-ray", false, "Quinsy is a clinical diagnosis (intraoral US if uncertain); blind palpation risks airway spasm/rupture."),
                    OptionAudit("D", "Immediate tonsillectomy in ED", false, "Quinsy tonsillectomy is only for failed drainage or recurrent abscesses in the OR, never in the ED."),
                    OptionAudit("E", "Racemic epinephrine + discharge", false, "Treats croup/stridor, not a bacterial parapharyngeal abscess.")
                ),
                phase4Pearl = "ENT Deep Neck / Airway Triad [HIGH]: Peritonsillar abscess -> Trismus + uvular deviation away -> Drain + Amp-Sulbactam. Epiglottitis -> Sitting upright sniffing/tripod, drooling, stridor, NO cough -> Secure airway in OR first (never agitate or use tongue depressor!).",
                phase4TableTitle = "Acute Pediatric & Adult ENT Airway Emergencies",
                phase4Headers = listOf("Condition", "Key Clinical Clues", "First-Line Action"),
                phase4Rows = listOf(
                    listOf("Peritonsillar Abscess", "Trismus, hot-potato voice, uvula deviated away", "Needle aspiration / I&D + Amp-Sulbactam"),
                    listOf("Epiglottitis", "Tripod, drooling, stridor, toxic, NO trismus", "OR endotracheal intubation -> IV Ceftriaxone"),
                    listOf("Retropharyngeal Abscess", "Fever, neck stiffness, refuses neck extension", "CT neck with contrast -> IV Abx + surgical I&D"),
                    listOf("Ludwig Angina", "Submandibular wood-hard bilateral swelling, elevated tongue", "Awake fiberoptic intubation -> IV Amp-Sulbactam")
                ),
                phase5Synapses = "Uvula deviated away + trismus -> Quinsy -> Drain + Amp-Sulbactam; Tripod + drooling + stridor -> Epiglottitis -> OR intubation first (NO tongue blade!).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Assess airway patency, establish IV access, analgesia, and dexamethasone.",
                    nextBestStep = "Needle aspiration or incision & drainage + IV ampicillin-sulbactam (or clindamycin).",
                    confirmatoryTest = "Clinical diagnosis (or intraoral ultrasound / CT neck with contrast if deep neck extension suspected)."
                )
            ),
            sourceCitation = "AAO-HNS Clinical Guidelines; Rosen's Emergency Medicine."
        ),

        McqQuestion(
            id = "ent_2",
            subject = Subject.ENT,
            topic = "Vertigo Differentiation: BPPV vs Stroke (HINTS Exam)",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET, ExamTrack.ERMP),
            stem = "A 63-year-old man with hypertension and diabetes presents with sudden-onset continuous severe vertigo, nausea, and inability to walk unassisted for the past 10 hours. On examination, he has vertical downbeat nystagmus that changes direction with gaze, a normal head impulse test (no corrective saccade), and vertical skew deviation on alternate cover testing.",
            vitalsAndLabs = listOf(
                "BP 184/98 mmHg",
                "HR 82/min",
                "HINTS: Normal Head Impulse, Direction-changing Nystagmus, Skew Deviation present"
            ),
            leadInQuestion = "What is the most appropriate next step in management?",
            options = listOf(
                "Obtain emergent MRI brain/posterior fossa (and CTA head/neck) for suspected posterior circulation stroke",
                "Perform Epley canalith repositioning maneuver and discharge on meclizine",
                "Diagnose benign vestibular neuritis and reassure without imaging",
                "Prescribe low-salt diet and hydrochlorothiazide for Meniere disease",
                "Perform caloric irrigation testing in the outpatient clinic next week"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Remember the INFARCT mnemonic for the HINTS exam in acute continuous vestibular syndrome!",
                phase2Solve = "Acute continuous vertigo + vascular risk factors + central HINTS findings (INFARCT = Impulse Normal, Fast-phase Alternating/direction-changing nystagmus, Refixation on Cover Test [skew deviation]) = Posterior Circulation (Cerebellar/Brainstem) Stroke [HIGH]! Any ONE central HINTS sign has higher sensitivity than early CT and even early DWI-MRI in the first 24h [CHECK]. Emergent stroke evaluation (non-contrast CT to rule out hemorrhage + CTA + MRI brain) is mandatory.",
                phase3Audit = listOf(
                    OptionAudit("A", "Emergent MRI/CTA stroke workup", true, "Normal head impulse + skew deviation + direction-changing/vertical nystagmus strongly indicates central cerebellar/brainstem infarct."),
                    OptionAudit("B", "Epley maneuver + discharge on meclizine", false, "Epley treats BPPV (episodic seconds-long positional vertigo with positive Dix-Hallpike, NOT continuous 10-hour vertigo with skew deviation)."),
                    OptionAudit("C", "Diagnose vestibular neuritis", false, "Peripheral vestibular neuritis shows an ABNORMAL head impulse test (corrective saccade), unidirectional horizontal nystagmus, and NO skew deviation."),
                    OptionAudit("D", "Low-salt diet + HCTZ", false, "Meniere presents with recurrent episodes + fluctuating low-frequency hearing loss + tinnitus + aural fullness."),
                    OptionAudit("E", "Outpatient caloric test", false, "Dangerous delay in an acute cerebellar stroke at risk of brainstem compression/herniation.")
                ),
                phase4Pearl = "HINTS INFARCT [HIGH] (for continuous vertigo + nystagmus): Impulse Normal (no catch-up saccade!), Fast-phase Alternating (direction-changing or vertical nystagmus), or Refixation on Cover Test (skew) = CENTRAL STROKE until proven otherwise!",
                phase4TableTitle = "Vertigo Syndromes & HINTS Bedside Discrimination",
                phase4Headers = listOf("Syndrome", "Duration / Trigger", "Key Diagnostic Sign & Action"),
                phase4Rows = listOf(
                    listOf("BPPV", "Seconds (<1 min), triggered by head roll", "Dix-Hallpike (upbeating torsional) -> Epley maneuver [HIGH]"),
                    listOf("Vestibular Neuritis", "Days, continuous post-viral", "Abnormal Head Impulse (catch-up saccade), unidirectional -> Steroids"),
                    listOf("Posterior Stroke", "Sudden continuous, ataxia", "HINTS central (INFARCT) -> Emergent stroke MRI/CTA"),
                    listOf("Meniere Disease", "Minutes-hours + SNHL + tinnitus", "Endolymphatic hydrops -> Low-salt diet + diuretic/betahistine")
                ),
                phase5Synapses = "Normal Head Impulse in dizzy patient = BAD (Central Stroke); Abnormal catch-up saccade + unidirectional horizontal nystagmus = Peripheral Vestibular Neuritis.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Immediate neurological & HINTS exam, fingerstick glucose, and activate acute stroke protocol.",
                    nextBestStep = "Emergent CT/CTA head & neck (rule out bleed/basilar occlusion) + MRI DWI posterior fossa.",
                    confirmatoryTest = "MRI brain with diffusion-weighted imaging (DWI)."
                )
            ),
            sourceCitation = "GRACE-3 Acute Dizziness Guidelines (2023); AAO-HNS; Kattah et al. HINTS Study."
        ),

        McqQuestion(
            id = "ent_3",
            subject = Subject.ENT,
            topic = "Sudden Sensorineural Hearing Loss & Tuning Fork Localization",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.NEET_PG, ExamTrack.INI_CET),
            stem = "A 44-year-old woman awakens with sudden complete hearing loss in her right ear accompanied by roaring tinnitus. Otoscopy reveals normal bilateral tympanic membranes without cerumen or effusion. On 512-Hz tuning fork testing, Weber lateralizes to the LEFT ear, and Rinne demonstrates air conduction greater than bone conduction bilaterally.",
            vitalsAndLabs = listOf(
                "T 36.8 C",
                "BP 120/76 mmHg",
                "Weber: Lateralizes to LEFT (unaffected) ear",
                "Rinne: AC > BC bilaterally"
            ),
            leadInQuestion = "What is the next best step in management?",
            options = listOf(
                "Perform urgent audiometry and start high-dose oral corticosteroids (e.g., prednisone 1 mg/kg/day) within 2 weeks",
                "Reassure and prescribe oral decongestants + nasal steroids for Eustachian tube dysfunction",
                "Perform canalith repositioning maneuver immediately",
                "Prescribe ciprofloxacin-dexamethasone ear drops for otitis externa",
                "Order immediate surgical tympanoplasty"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Weber goes to the NORMAL left ear and Rinne is AC > BC bilaterally: conductive or sensorineural loss?",
                phase2Solve = "Weber lateralizing AWAY from the deaf right ear + normal Rinne (AC > BC) + normal TM = Right Sudden Sensorineural Hearing Loss (SSNHL [HIGH]). Per AAO-HNS guidelines, urgent pure-tone audiometry (>=30 dB loss over 3 consecutive frequencies within 72h [HIGH]) plus immediate high-dose systemic corticosteroids (prednisone 1 mg/kg/day up to 60 mg/day for 10-14 days [CHECK]) within the 2-week golden window maximizes hearing recovery, followed by MRI IAC with gadolinium to exclude vestibular schwannoma.",
                phase3Audit = listOf(
                    OptionAudit("A", "Urgent audiometry + high-dose oral corticosteroids", true, "Preserves cochlear hair cell/neural function within the critical 2-week treatment window."),
                    OptionAudit("B", "Decongestants for Eustachian tube dysfunction", false, "AAO-HNS explicitly recommends AGAINST routine decongestants/antivirals; delays steroid salvage."),
                    OptionAudit("C", "Epley maneuver", false, "Treats BPPV vertigo, not SSNHL."),
                    OptionAudit("D", "Ciprofloxacin-dexamethasone drops", false, "TM and canal are normal; drops cannot reach the inner ear."),
                    OptionAudit("E", "Tympanoplasty", false, "Repairs TM perforation (conductive), not cochlear/neural SSNHL.")
                ),
                phase4Pearl = "Tuning Fork Rule [HIGH]: Conductive loss = Weber to BAD ear, Rinne BC > AC. Sensorineural loss = Weber to GOOD ear, Rinne AC > BC. SSNHL is a time-critical steroid emergency (offer intratympanic steroid salvage if oral fails/contraindicated).",
                phase4TableTitle = "Hearing Loss & Epistaxis High-Yield Rules",
                phase4Headers = listOf("Clinical Finding", "Diagnosis", "Immediate Priority"),
                phase4Rows = listOf(
                    listOf("Weber -> Good ear; AC > BC", "Sensorineural (SSNHL)", "Audiometry + Prednisone 60 mg/d + MRI IAC (rule out acoustic neuroma)"),
                    listOf("Weber -> Bad ear; BC > AC", "Conductive (effusion/otosclerosis)", "Otoscopy / tympanometry / treat cause"),
                    listOf("Anterior Epistaxis (Kiesselbach)", "90% of nosebleeds", "Pinch soft alae 15 min leaning forward -> Oxymetazoline -> AgNO3 cautery"),
                    listOf("Posterior Epistaxis (Woodruff)", "Elderly/HTN, blood down pharynx", "Posterior Foley/balloon pack + admit (watch hypoxia/aspirate)")
                ),
                phase5Synapses = "Sudden unilateral deafness + normal TM + Weber to normal ear -> SSNHL -> High-dose Prednisone NOW + MRI IAC later.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Otoscopy (exclude cerumen/effusion) + 512-Hz Rinne/Weber + start systemic prednisone urgently.",
                    nextBestStep = "MRI internal auditory canal with gadolinium to exclude vestibular schwannoma.",
                    confirmatoryTest = "Pure-tone audiometry (>=30 dB sensorineural loss at 3 contiguous frequencies)."
                )
            ),
            sourceCitation = "AAO-HNS Sudden Hearing Loss Guideline (2019); Bailey's Head & Neck Surgery."
        ),

        // ===================== 8. OPHTHALMOLOGY (3 Questions) =====================
        McqQuestion(
            id = "ophth_1",
            subject = Subject.OPHTHALMOLOGY,
            topic = "Acute Angle-Closure Glaucoma",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 66-year-old hyperopic woman develops severe throbbing right eye pain, blurred vision, halos around lights, and two episodes of vomiting 1 hour after sitting in a darkened movie theater. Exam reveals marked conjunctival injection, a hazy steamy cornea, a shallow anterior chamber, and a mid-dilated (6 mm) pupil non-reactive to light. The globe feels rock-hard on gentle palpation.",
            vitalsAndLabs = listOf(
                "BP 154/92 mmHg",
                "HR 90/min",
                "Intraocular pressure (IOP): 58 mmHg OD, 15 mmHg OS"
            ),
            leadInQuestion = "What is the most appropriate immediate medical and definitive management?",
            options = listOf(
                "Give IV acetazolamide + topical timolol + brimonidine + pilocarpine (once IOP drops), then definitive laser peripheral iridotomy",
                "Administer topical atropine 1% to relieve ciliary spasm and patch the eye",
                "Start topical latanoprost monotherapy and recheck IOP in 1 week",
                "Immediate ocular massage and IV methylprednisolone",
                "Topical ciprofloxacin drops for bacterial conjunctivitis"
            ),
            correctIndex = 0,
            visualDiagram = VisualDiagramType.ACUTE_ANGLE_CLOSURE_EYE,
            visualCaption = "Pupillary block mechanism: Iris bows forward in darkened room -> trabecular meshwork obstruction -> IOP spike.",
            explanation = OnCourseExplanation(
                phase1Probe = "Why did a dark theater trigger this, and why is atropine fatal to the optic nerve here?",
                phase2Solve = "Dim light -> physiologic mydriasis -> iris-lens apposition -> pupillary block -> trapped aqueous pushes peripheral iris against trabecular meshwork -> Acute Angle-Closure Glaucoma [HIGH] (rock-hard globe, steamy cornea, mid-dilated fixed pupil, halos, nausea/vomiting). Immediate IOP-lowering cocktail: IV acetazolamide 500 mg [HIGH] (halts aqueous production) + topical beta-blocker (timolol) + alpha-agonist (brimonidine) + topical steroid, plus pilocarpine (miotic to pull iris away from angle; works best once IOP falls <40 mmHg so iris sphincter isn't ischemic). Definitive cure: Laser Peripheral Iridotomy (LPI) on BOTH eyes [HIGH].",
                phase3Audit = listOf(
                    OptionAudit("A", "IV acetazolamide + timolol/brimonidine + pilocarpine -> LPI", true, "Rapidly lowers IOP to prevent permanent optic nerve ischemia, followed by curative LPI (and prophylactic LPI in fellow eye)."),
                    OptionAudit("B", "Topical atropine + eye patch", false, "Atropine dilates the pupil and worsens angle closure! Never dilate a shallow anterior chamber."),
                    OptionAudit("C", "Latanoprost monotherapy + 1 week follow-up", false, "Prostaglandin analogs take hours to days and are far too slow for an ocular emergency causing ischemic optic neuropathy."),
                    OptionAudit("D", "Ocular massage + IV methylprednisolone", false, "Ocular massage is a historic maneuver for CRAO; IV steroids treat giant cell arteritis, not pupillary block."),
                    OptionAudit("E", "Topical ciprofloxacin", false, "Bacterial conjunctivitis has purulent discharge, normal pupil, clear cornea, and normal IOP.")
                ),
                phase4Pearl = "Acute Red Eye Triad [HIGH]: Steamy cornea + Mid-dilated fixed pupil + Halos/Nausea = Acute Angle-Closure Glaucoma (IOP >40-50). Definitive cure = Bilateral Laser Peripheral Iridotomy (don't forget the fellow eye!).",
                phase4TableTitle = "Acute Red Eye Emergency Differentiation",
                phase4Headers = listOf("Diagnosis", "Pupil / Cornea", "Pain / Discharge", "Key Action"),
                phase4Rows = listOf(
                    listOf("Acute Angle Closure", "Mid-dilated fixed; steamy cornea", "Severe pain + N/V, halos", "IV Acetazolamide + Timolol + Pilocarpine -> LPI"),
                    listOf("Anterior Uveitis", "Constricted (miotic), ciliary flush", "Photophobia, consensual pain", "Topical steroid + cycloplegic (after ruling out glaucoma/HSV!)"),
                    listOf("HSV Keratitis", "Dendritic ulcer on fluorescein", "Gritty photophobia", "Topical/PO Antiviral (NEVER topical steroids!)"),
                    listOf("Scleritis", "Deep violaceous injection, no blanch with phenylephrine", "Severe boring pain waking from sleep", "Systemic NSAIDs/steroids + autoimmune workup")
                ),
                phase5Synapses = "Dark theater + mid-dilated fixed pupil + vomiting -> Acute Angle Closure -> Acetazolamide + Timolol + Pilocarpine -> Bilateral LPI.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV acetazolamide 500 mg + topical timolol/brimonidine/apraclonidine (+ IV mannitol if refractory).",
                    nextBestStep = "Topical pilocarpine 1-2% once IOP falls + definitive bilateral laser peripheral iridotomy.",
                    confirmatoryTest = "Tonometry (markedly elevated IOP) and gonioscopy (closed iridocorneal angle)."
                )
            ),
            sourceCitation = "AAO Preferred Practice Pattern: Primary Angle-Closure Disease; Yanoff & Duker."
        ),

        McqQuestion(
            id = "ophth_2",
            subject = Subject.OPHTHALMOLOGY,
            topic = "Central Retinal Artery Occlusion (CRAO)",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET, ExamTrack.FMGE),
            stem = "A 72-year-old man with atrial fibrillation and carotid atherosclerosis experiences sudden, complete, painless loss of vision in his right eye 45 minutes ago. Pupillary exam reveals a right relative afferent pupillary defect (RAPD). Fundoscopy shows diffuse retinal pallor/whitening with a bright orange-red spot at the fovea and attenuated arterioles with box-carring.",
            vitalsAndLabs = listOf(
                "BP 158/86 mmHg",
                "HR 94/min (irregularly irregular)",
                "Visual acuity: Hand motion OD, 20/25 OS",
                "RAPD: Present OD"
            ),
            leadInQuestion = "After urgent stroke/ophthalmology evaluation, what is the critical systemic workup that must NOT be missed?",
            options = listOf(
                "Immediate ESR/CRP to exclude Giant Cell Arteritis, plus carotid duplex, echocardiogram, and brain MRI stroke workup",
                "Topical pilocarpine and laser peripheral iridotomy",
                "Intravitreal anti-VEGF injection alone and outpatient follow-up in 1 month",
                "Immediate orbital CT to rule out retrobulbar hematoma",
                "Oral acetazolamide for 30 days as outpatient"
            ),
            correctIndex = 0,
            visualDiagram = VisualDiagramType.CRAO_FUNDUS,
            visualCaption = "Fundus schematic: Diffuse ischemic retinal whitening sparing the foveal choroidal blood supply ('cherry-red spot').",
            explanation = OnCourseExplanation(
                phase1Probe = "CRAO is literally a retinal stroke. Why must you check ESR/CRP in EVERY patient >50 years old with CRAO?",
                phase2Solve = "Sudden painless monocular vision loss + RAPD + pale ischemic retina + 'cherry-red spot' (intact choroidal supply under thin fovea) = Central Retinal Artery Occlusion (CRAO [HIGH]). Most cases are thromboembolic (carotid plaque or AFib), so CRAO carries high near-term cerebral stroke risk requiring immediate stroke workup (MRI DWI, carotid Doppler, echo). Crucially, ~5% of CRAOs in patients >50 years are caused by Giant Cell Arteritis (GCA); missing GCA risks bilateral permanent blindness within days, so STAT ESR/CRP is mandatory [HIGH].",
                phase3Audit = listOf(
                    OptionAudit("A", "STAT ESR/CRP for GCA + stroke/carotid/cardiac workup", true, "Protects the fellow eye from GCA blindness (high-dose IV methylprednisolone immediately if suspected) and prevents cerebral stroke."),
                    OptionAudit("B", "Topical pilocarpine + LPI", false, "Treats angle-closure glaucoma, which causes painful red eye, not painless CRAO."),
                    OptionAudit("C", "Intravitreal anti-VEGF", false, "Used for wet AMD, diabetic macular edema, or CRVO macular edema, not acute arterial occlusion."),
                    OptionAudit("D", "Orbital CT for retrobulbar hematoma", false, "Retrobulbar hematoma presents post-trauma/surgery with proptosis and tense orbit requiring lateral canthotomy."),
                    OptionAudit("E", "Outpatient acetazolamide for 30 days", false, "Acute CRAO is an ocular & cerebrovascular stroke emergency requiring immediate inpatient/stroke-center evaluation.")
                ),
                phase4Pearl = "Cherry-Red Spot Differential [HIGH]: Adult acute painless vision loss = CRAO (also check GCA!). Infant with neurodegeneration + exaggerated startle = Tay-Sachs (NO hepatosplenomegaly) or Niemann-Pick (WITH hepatosplenomegaly).",
                phase4TableTitle = "Sudden Painless Monocular Vision Loss",
                phase4Headers = listOf("Condition", "Fundus Appearance", "Key Action"),
                phase4Rows = listOf(
                    listOf("CRAO", "Pale retina + Cherry-red spot + box-carring", "Stroke workup + STAT ESR/CRP (rule out GCA)"),
                    listOf("CRVO", "'Blood & thunder' (diffuse hemorrhages, tortuous veins)", "Hypercoagulable/HTN workup + anti-VEGF if macular edema"),
                    listOf("Retinal Detachment", "Flashes/floaters -> curtain; gray billowing retina", "Urgent vitreoretinal surgical repair"),
                    listOf("Vitreous Hemorrhage", "Sudden floaters, absent red reflex (DM/trauma)", "B-scan US if fundus obscured -> vitrectomy/laser")
                ),
                phase5Synapses = "Cherry-red spot + RAPD -> CRAO (Retinal Stroke) -> Check ESR/CRP (GCA?) + Carotid/Echo/MRI Brain!",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Emergent ophthalmology + stroke team activation; STAT ESR/CRP (give IV methylprednisolone immediately if GCA suspected).",
                    nextBestStep = "MRI brain (DWI), carotid artery imaging, and echocardiography for embolic source + secondary stroke prevention.",
                    confirmatoryTest = "Dilated fundoscopic exam (pale retina, cherry-red fovea) +/- fluorescein angiography."
                )
            ),
            sourceCitation = "AHA Scientific Statement on CRAO (2021); AAO Retina Guidelines."
        ),

        McqQuestion(
            id = "ophth_3",
            subject = Subject.OPHTHALMOLOGY,
            topic = "Chemical Ocular Burn & Visual Field Localization",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.FMGE, ExamTrack.ERMP),
            stem = "A 33-year-old construction worker gets wet alkaline cement splashed into both eyes. He arrives 10 minutes later with severe blepharospasm, tearing, and corneal clouding.",
            vitalsAndLabs = listOf(
                "T 36.9 C",
                "BP 132/82 mmHg",
                "HR 98/min",
                "Conjunctival pH: 10.5 (alkaline)"
            ),
            leadInQuestion = "What is the single most urgent FIRST action upon arrival?",
            options = listOf(
                "Measure formal Snellen visual acuity in both eyes before touching the lids",
                "Perform immediate, copious normal saline or Ringer's lactate irrigation until ocular surface pH normalizes to 7.0-7.4",
                "Neutralize the alkali directly by instilling weak acetic acid drops",
                "Apply pressure patches to both eyes and refer to outpatient ophthalmology tomorrow",
                "Perform slit-lamp fluorescein exam before any irrigation"
            ),
            correctIndex = 1,
            explanation = OnCourseExplanation(
                phase1Probe = "What is the ONE ocular emergency where you skip measuring visual acuity FIRST?",
                phase2Solve = "Chemical ocular burn (especially ALKALI, which causes liquefactive necrosis [HIGH] and penetrates deep into the anterior chamber within minutes, worse than acid coagulation necrosis!) is the ONLY eye emergency where immediate copious irrigation takes precedence OVER checking visual acuity [HIGH]. Irrigate continuously with isotonic saline or RL (2+ liters, sweeping fornices to remove trapped cement particulates) until pH stabilizes at 7.0-7.4.",
                phase3Audit = listOf(
                    OptionAudit("A", "Formal Snellen acuity first", false, "Every second of delay allows deeper alkaline liquefactive necrosis of the cornea and iris."),
                    OptionAudit("B", "Immediate copious isotonic irrigation until pH 7.0-7.4", true, "Flushes caustic agent and halts ongoing tissue destruction; recheck pH 10-15 min after stopping to ensure no residual particulate."),
                    OptionAudit("C", "Instill weak acid to neutralize", false, "Exothermic acid-base neutralization generates heat and compounds chemical injury with thermal burn."),
                    OptionAudit("D", "Patch and defer to tomorrow", false, "Causes permanent corneal perforation and blindness."),
                    OptionAudit("E", "Slit-lamp exam before irrigation", false, "Never delay irrigation for slit lamp.")
                ),
                phase4Pearl = "Alkali vs Acid Burn [HIGH]: Alkali (cement, lye, ammonia) = Liquefactive necrosis (WORSE, penetrates deep). Acid = Coagulative necrosis (forms protein barrier). Chemical burn = ONLY time you irrigate BEFORE checking visual acuity!",
                phase4TableTitle = "High-Yield Visual Field & Ocular Trauma Rules",
                phase4Headers = listOf("Lesion / Injury", "Classic Deficit / Mechanism", "Key Clinical Action"),
                phase4Rows = listOf(
                    listOf("Chemical Burn", "Alkali liquefactive > Acid coagulative", "Irrigate FIRST (before VA!) until pH 7.0-7.4"),
                    listOf("Optic Chiasm (Pituitary)", "Bitemporal hemianopia", "MRI sella + prolactin/IGF-1/cortisol"),
                    listOf("Temporal Lobe (Meyer Loop)", "Contralateral superior quadrantanopia ('Pie in sky')", "MRI brain (MCA/temporal)"),
                    listOf("Occipital Cortex (PCA)", "Homonymous hemianopia WITH macular sparing", "Dual blood supply (MCA+PCA) at macula")
                ),
                phase5Synapses = "Cement/lye in eye -> Irrigate IMMEDIATELY before visual acuity (NEVER neutralize with acid!); Evert lids to remove cement grit.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Immediate copious irrigation (topical proparacaine for comfort, sweep fornices) until pH 7.0-7.4.",
                    nextBestStep = "Measure visual acuity, slit-lamp fluorescein exam (grade limbal ischemia), topical cycloplegic/antibiotic + ophthalmology.",
                    confirmatoryTest = "Litmus/pH strip test repeated 10-15 min post-irrigation."
                )
            ),
            sourceCitation = "AAO Ocular Trauma Guidelines; Wills Eye Manual."
        ),

        // ===================== 9. INTERNAL MEDICINE (3 Questions) =====================
        McqQuestion(
            id = "im_1",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "Acute Pericarditis & Uremic Pericarditis",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET, ExamTrack.ERMP),
            stem = "A 35-year-old man presents with 24 hours of sharp, pleuritic substernal chest pain that worsens when lying supine and improves when leaning forward. He had a mild upper respiratory infection 1 week ago. Exam reveals a scratchy, triphasic sound best heard at the left lower sternal border with the patient leaning forward.",
            vitalsAndLabs = listOf(
                "T 37.8 C",
                "BP 122/76 mmHg",
                "HR 96/min",
                "Troponin I: Normal (<0.02 ng/mL)",
                "CRP: 48 mg/L",
                "ECG: Diffuse concave-upward ST elevations + PR depression (PR elevation in aVR)"
            ),
            leadInQuestion = "Assuming normal renal function and no large effusion on echo, what is the first-line pharmacologic therapy?",
            options = listOf(
                "High-dose NSAID (e.g., ibuprofen) plus colchicine for 3 months",
                "Oral prednisone monotherapy 60 mg/day for 4 weeks",
                "Emergent coronary angiography and dual antiplatelet therapy",
                "IV heparin infusion and alteplase thrombolysis",
                "Urgent pericardiocentesis in the catheterization lab"
            ),
            correctIndex = 0,
            visualDiagram = VisualDiagramType.PERICARDITIS_ECG,
            visualCaption = "ECG schematic: Diffuse concave ST-segment elevation across non-coronary territories with PR-segment depression.",
            explanation = OnCourseExplanation(
                phase1Probe = "Distinguish acute pericarditis from STEMI on ECG, and recall why early steroids are avoided in uncomplicated viral pericarditis.",
                phase2Solve = "Pleuritic positional chest pain (better leaning forward) + friction rub + diffuse concave ST elevation + PR depression (and ST depression / PR elevation in aVR) = Acute Idiopathic/Viral Pericarditis [HIGH] (requires >=2 of 4 ESC diagnostic criteria: positional pain, friction rub, diffuse ST/PR changes, new/worsening effusion). First-line therapy per ESC/ACC guidelines is NSAID (ibuprofen 600 mg TID or aspirin) tapered over weeks PLUS colchicine 0.5 mg BID (or daily if <70 kg) for 3 months [HIGH], which halves recurrence rates.",
                phase3Audit = listOf(
                    OptionAudit("A", "High-dose NSAID + colchicine for 3 months", true, "Evidence-based first-line (COPE/ICAP trials); colchicine reduces recurrence by ~50%."),
                    OptionAudit("B", "Prednisone monotherapy", false, "Corticosteroids are second-line ONLY (NSAID/colchicine failure, autoimmune, or pregnancy) because early steroids markedly INCREASE recurrence [HIGH]."),
                    OptionAudit("C", "Coronary angiography + DAPT", false, "STEMI has convex ST elevations localized to coronary territories with reciprocal ST depressions and troponin rise."),
                    OptionAudit("D", "IV heparin + alteplase", false, "Anticoagulation/thrombolysis in pericarditis precipitates fatal hemorrhagic cardiac tamponade [HIGH]."),
                    OptionAudit("E", "Urgent pericardiocentesis", false, "No Beck triad, no pulsus paradoxus (>10 mmHg), and no large effusion/tamponade.")
                ),
                phase4Pearl = "Pericarditis Traps [HIGH]: (1) Avoid early steroids (increase recurrence!), (2) Avoid anticoagulation (hemorrhagic tamponade!), (3) If UREMIC pericarditis (BUN >60, dialysis patient) -> NSAIDs/colchicine do NOT fix it; definitive treatment is urgent HEMODIALYSIS (often heparin-free)!",
                phase4TableTitle = "Pericarditis vs STEMI vs Tamponade",
                phase4Headers = listOf("Feature", "Acute Pericarditis", "STEMI", "Cardiac Tamponade"),
                phase4Rows = listOf(
                    listOf("ECG", "Diffuse concave ST up + PR depression", "Localized convex ST up + reciprocal down", "Low voltage + Electrical alternans"),
                    listOf("Pain", "Pleuritic, better leaning forward", "Crushing pressure, unchanged with posture", "Dyspnea, shock"),
                    listOf("First-Line Rx", "NSAID + Colchicine (3 mo)", "PCI / DAPT / Heparin", "Emergent Pericardiocentesis")
                ),
                phase5Synapses = "Diffuse concave ST up + PR depression -> NSAID + Colchicine (NO early steroids, NO heparin); BUN 90 + friction rub -> Urgent Hemodialysis!",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "12-lead ECG, troponin (rule out myopericarditis), CRP, and transthoracic echocardiogram.",
                    nextBestStep = "Ibuprofen (or aspirin) + colchicine x 3 months + exercise restriction until CRP/symptoms resolve.",
                    confirmatoryTest = "Clinical diagnosis (>=2 of 4 ESC criteria); echo evaluates effusion/tamponade."
                )
            ),
            sourceCitation = "ESC Pericardial Diseases Guidelines; ICAP Trial (NEJM); Harrison's."
        ),

        McqQuestion(
            id = "im_2",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "Severe Falciparum Malaria vs Bacterial Meningitis",
            priorityTracks = listOf(ExamTrack.ERMP, ExamTrack.USMLE_STEP_3, ExamTrack.FMGE),
            stem = "A 26-year-old man returns from lowland agricultural work in Gambella, Ethiopia with 3 days of high spiking fevers, confusion, and dark cola-colored urine. On exam he is jaundiced, stuporous (GCS 10), and has mild splenomegaly without neck stiffness. Rapid peripheral thick/thin blood smear demonstrates 7% Plasmodium falciparum parasitemia.",
            vitalsAndLabs = listOf(
                "T 39.4 C",
                "BP 96/60 mmHg",
                "HR 122/min",
                "Hb 6.4 g/dL",
                "Glucose 42 mg/dL",
                "Cr 3.3 mg/dL",
                "Lactate 5.6 mmol/L"
            ),
            leadInQuestion = "What is the first-line antimalarial therapy?",
            options = listOf(
                "Immediate IV artesunate 2.4 mg/kg at 0, 12, and 24 hours (then daily) plus IV dextrose for hypoglycemia",
                "Oral artemether-lumefantrine (Coartem) via nasogastric tube only",
                "Oral chloroquine 600 mg base immediately",
                "IV quinine without glucose monitoring as preferred first-line over artesunate",
                "Wait 24 hours for blood cultures before initiating antimalarials"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Identify all WHO severe malaria criteria present here, and recall why IV artesunate outperformed quinine in SEAQUAMAT & AQUAMAT.",
                phase2Solve = "Impaired consciousness (cerebral malaria), hypoglycemia (<40-45 mg/dL), severe anemia (Hb <7), AKI (Cr >3), hyperlactatemia (>5), jaundice, and hyperparasitemia (>5% in non-immune / >10% [CHECK]) = Severe Falciparum Malaria [HIGH]. Per WHO, CDC, and Ethiopian STG 2021, IV artesunate 2.4 mg/kg [HIGH] at 0h, 12h, 24h, then every 24h (until able to tolerate oral ACT for 3 days) is the unequivocal first-line drug — cutting mortality by ~35% vs IV quinine (which also worsens insulin-mediated hypoglycemia!). Correct hypoglycemia immediately with IV dextrose.",
                phase3Audit = listOf(
                    OptionAudit("A", "IV artesunate 2.4 mg/kg (0, 12, 24h) + IV dextrose", true, "Fastest parasite clearance (kills ring stages too), lowest mortality (AQUAMAT/SEAQUAMAT), and safer than quinine."),
                    OptionAudit("B", "Oral artemether-lumefantrine alone", false, "Oral therapy is strictly for UNCOMPLICATED falciparum malaria; severe malaria requires parenteral artesunate."),
                    OptionAudit("C", "Oral chloroquine", false, "Widespread P. falciparum chloroquine resistance; chloroquine is reserved for P. vivax/ovale/malariae."),
                    OptionAudit("D", "IV quinine preferred over artesunate", false, "Quinine is second-line ONLY if IV artesunate is unavailable; causes severe hypoglycemia, cinchonism, and QTc prolongation."),
                    OptionAudit("E", "Delay for blood cultures", false, "Untreated cerebral malaria is rapidly fatal within hours; start IV artesunate immediately (and add empiric ceftriaxone if bacterial sepsis/meningitis cannot be excluded).")
                ),
                phase4Pearl = "Severe Malaria Rule [HIGH]: IV Artesunate 2.4 mg/kg (3.0 mg/kg if child <20 kg [HIGH]!) at 0, 12, 24h -> switch to full 3-day oral ACT (artemether-lumefantrine) once tolerating PO. Monitor Hb 1-4 weeks later for post-artesunate delayed hemolysis (PADH).",
                phase4TableTitle = "Malaria Therapy: Uncomplicated vs Severe (WHO & Ethiopian STG 2021)",
                phase4Headers = listOf("Category", "Species / Severity", "First-Line Treatment"),
                phase4Rows = listOf(
                    listOf("Severe Malaria (All)", "GCS drop, Shock, Hypoglycemia, Hb<7, AKI", "IV Artesunate 2.4 mg/kg (>=20kg) or 3.0 mg/kg (<20kg)"),
                    listOf("Uncomplicated P. falciparum", "Alert, tolerating PO, no organ dysfunction", "PO Artemether-Lumefantrine (Coartem) x 3d + single-dose Primaquine (gametocyte transmission block, Ethio STG)"),
                    listOf("Uncomplicated P. vivax", "High prevalence in Ethiopia highlands", "Chloroquine 3d + Primaquine 14d (radical cure; check G6PD!)")
                ),
                phase5Synapses = "Cerebral malaria / Blackwater fever -> IV Artesunate (3.0 mg/kg if <20 kg) + IV Dextrose; Quinine causes HYPOGLYCEMIA; Check delayed hemolysis (PADH) post-artesunate.",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV D10W/D50W for hypoglycemia + immediate IV artesunate 2.4 mg/kg + blood smear/RDT.",
                    nextBestStep = "Complete >=24h IV artesunate -> full 3-day PO artemether-lumefantrine + screen for coexisting bacterial sepsis.",
                    confirmatoryTest = "Thick and thin Giemsa blood smears (species + % parasitemia)."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "CDC / US Step 3: IV artesunate 2.4 mg/kg for all weights; G6PD quantitative testing before primaquine radical cure; routine blood cultures in all febrile travelers.",
                localEthiopianApproach = "Ethiopian STG 2021 / National Malaria Elimination Guideline: Uses weight-adjusted pediatric IV artesunate 3.0 mg/kg for <20 kg [HIGH], adds single low-dose primaquine (0.25 mg/kg) to Coartem for P. falciparum transmission interruption, and emphasizes dual P. vivax + P. falciparum epidemiology.",
                whyTheyDiffer = "Ethiopia has co-endemic P. vivax (~30-40% of cases) and P. falciparum, requiring transmission-blocking primaquine and pediatric pharmacokinetic dosing adjustments."
            ),
            sourceCitation = "WHO Malaria Guidelines (2023); CDC; Ethiopian STG 2021."
        ),

        McqQuestion(
            id = "im_3",
            subject = Subject.INTERNAL_MEDICINE,
            topic = "DKA Management & Critical Potassium Thresholds",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.NEET_PG),
            stem = "A 21-year-old woman with type 1 diabetes presents with 2 days of vomiting, polyuria, and Kussmaul respirations. She is given 1 L of 0.9% normal saline in the first hour. Initial labs have just returned showing severe hyperglycemia and anion-gap metabolic acidosis, alongside marked hypokalemia.",
            vitalsAndLabs = listOf(
                "BP 98/62 mmHg",
                "HR 124/min",
                "RR 28/min",
                "Glucose 540 mg/dL",
                "pH 7.12, HCO3 8 mEq/L, AG 26",
                "Serum K+ 2.9 mEq/L",
                "Na+ 132 mEq/L (corrected Na+ ~139)"
            ),
            leadInQuestion = "What is the next best step in management?",
            options = listOf(
                "Hold insulin infusion and administer IV KCl 20-40 mEq/hr until K+ >= 3.3 mEq/L, while continuing IV fluids",
                "Start IV regular insulin bolus 0.1 U/kg + 0.1 U/kg/hr infusion immediately before potassium",
                "Administer IV sodium bicarbonate 100 mEq immediately for pH 7.12",
                "Switch fluids to D5-0.45% NaCl immediately with glucose 540 mg/dL",
                "Give subcutaneous glargine 20 units and discharge once vomiting stops"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Before starting insulin in DKA, what is the mandatory serum potassium cutoff?",
                phase2Solve = "Although total body potassium is ALWAYS depleted in DKA (3-5 mEq/kg deficit [HIGH]), acidosis shifts K+ extracellularly so serum K+ often looks normal/high. Presenting with K+ 2.9 mEq/L (<3.3 mEq/L [HIGH]) signals catastrophic total-body depletion. Starting insulin drives K+ intracellularly, precipitating fatal ventricular fibrillation or respiratory muscle paralysis! Per ADA DKA/HHS consensus, HOLD insulin and infuse IV KCl (20-40 mEq/hr [HIGH]) until serum K+ >= 3.3 mEq/L, while continuing isotonic fluids.",
                phase3Audit = listOf(
                    OptionAudit("A", "Hold insulin + give IV KCl until K+ >=3.3 mEq/L", true, "Prevents lethal insulin-induced hypokalemic arrhythmia."),
                    OptionAudit("B", "Start IV insulin immediately", false, "Contraindicated when K+ <3.3 mEq/L; causes severe hypokalemic cardiac arrest."),
                    OptionAudit("C", "IV sodium bicarbonate for pH 7.12", false, "Bicarbonate is NOT given unless pH <6.9 [HIGH]; worsens hypokalemia, intracellular acidosis, and cerebral edema risk."),
                    OptionAudit("D", "Switch to D5-0.45% NaCl now", false, "Add dextrose ONLY once blood glucose falls to ~200-250 mg/dL [HIGH] to keep insulin running until anion gap closes."),
                    OptionAudit("E", "Subcutaneous glargine + discharge", false, "Severe DKA requires inpatient IV regular insulin and hourly metabolic monitoring.")
                ),
                phase4Pearl = "DKA Potassium Thresholds [HIGH]: K+ <3.3 -> HOLD insulin, give KCl first; K+ 3.3-5.2 -> Give 20-30 mEq KCl per liter + start insulin; K+ >5.2 -> Start insulin WITHOUT K+, recheck q2h. NEVER stop IV insulin just because glucose hits 200 — add D5 and continue until Anion Gap closes (<12) + overlap SQ basal insulin by 1-2 hours!",
                phase4TableTitle = "ADA DKA Action Thresholds",
                phase4Headers = listOf("Lab / Step", "Threshold", "Action"),
                phase4Rows = listOf(
                    listOf("Serum K+", "<3.3 mEq/L", "HOLD insulin; give KCl 20-40 mEq/hr first [HIGH]"),
                    listOf("Blood Glucose", "<=200-250 mg/dL", "Add D5 to 0.45% NaCl; reduce insulin rate; DO NOT stop insulin"),
                    listOf("Arterial/Venous pH", "<6.9 (only)", "Consider 100 mmol NaHCO3 over 2h + KCl"),
                    listOf("Resolution", "AG <=12, HCO3 >=15-18, pH >7.3", "Give SQ basal insulin, overlap IV infusion 1-2h before stopping")
                ),
                phase5Synapses = "DKA + K+ <3.3 -> K+ BEFORE Insulin; Glucose <200 -> Add D5 (don't stop insulin until AG closes); Stop IV insulin -> Overlap SQ basal 1-2 hours!",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "IV 0.9% NS 15-20 mL/kg first hour + BMP/VBG/ketones.",
                    nextBestStep = "Hold insulin and infuse IV KCl until K+ >=3.3 mEq/L, then start IV regular insulin 0.1 U/kg/hr.",
                    confirmatoryTest = "Serum beta-hydroxybutyrate, venous pH, and calculated anion gap."
                )
            ),
            sourceCitation = "ADA Standards of Care 2024/2025; Kitabchi DKA/HHS Consensus."
        ),

        // ===================== 10. MISCELLANEOUS (3 Questions) =====================
        McqQuestion(
            id = "misc_1",
            subject = Subject.MISCELLANEOUS,
            topic = "Biostatistics: NNT, Predictive Values & Screening Bias",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.INI_CET, ExamTrack.NEET_PG),
            stem = "A randomized controlled trial evaluates a new oral anticoagulant vs standard therapy over 2 years in 2,000 patients with atrial fibrillation. The 2-year stroke incidence is 4.0% in the standard therapy group and 1.5% in the new anticoagulant group (p = 0.002). Separately, a new rapid screening assay for a tropical parasite (sensitivity 95%, specificity 90%) is deployed in a low-prevalence highland clinic (prevalence 2%) vs a high-prevalence lowland clinic (prevalence 40%).",
            vitalsAndLabs = listOf(
                "Control Event Rate (CER) = 4.0%",
                "Experimental Event Rate (EER) = 1.5%",
                "Screening Sens = 95%, Spec = 90%"
            ),
            leadInQuestion = "What is the Number Needed to Treat (NNT) to prevent one stroke over 2 years, and how does Positive Predictive Value (PPV) behave in the highland vs lowland clinic?",
            options = listOf(
                "NNT = 40; PPV is markedly HIGHER in the high-prevalence (40%) lowland clinic",
                "NNT = 25; PPV is independent of disease prevalence",
                "NNT = 62.5; PPV is higher in the low-prevalence (2%) highland clinic",
                "NNT = 40; Sensitivity and specificity drop in the lowland clinic",
                "NNT = 2.5; Negative predictive value increases in the high-prevalence clinic"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "Calculate Absolute Risk Reduction (ARR) first (not Relative Risk Reduction!), and remember which test metrics depend on prevalence vs stay intrinsic to the test.",
                phase2Solve = "Calculated ARR = CER - EER = 4.0% - 1.5% = 2.5% = 0.025. NNT = 1 / ARR = 1 / 0.025 = 40 [HIGH] (notice Relative Risk Reduction is (4.0-1.5)/4.0 = 62.5%, a common distractor!). For Bayes/predictive values: Sensitivity and Specificity are intrinsic to the test and do NOT change with prevalence. However, Positive Predictive Value (PPV) increases directly as prevalence increases [HIGH] (at 2% prevalence, PPV is only ~16%; at 40% prevalence, PPV rises to ~86%!).",
                phase3Audit = listOf(
                    OptionAudit("A", "NNT = 40; PPV higher in high-prevalence lowland clinic", true, "1 / (0.04 - 0.015) = 40; higher pre-test probability boosts PPV."),
                    OptionAudit("B", "NNT = 25; PPV independent", false, "PPV strongly depends on prevalence; NNT=25 uses wrong ARR (4%)."),
                    OptionAudit("C", "NNT = 62.5; PPV higher in low-prevalence", false, "62.5% is the RRR (Relative Risk Reduction), not NNT; low prevalence produces mostly false positives (low PPV)."),
                    OptionAudit("D", "NNT = 40; Sens/Spec drop", false, "Sensitivity and specificity are intrinsic properties independent of prevalence (except spectrum bias)."),
                    OptionAudit("E", "NNT = 2.5; NPV increases", false, "Forgot percentage decimal (1/2.5 vs 1/0.025); NPV actually DECREASES as prevalence rises.")
                ),
                phase4Pearl = "Biostats Core [HIGH]: ARR = CER - EER; NNT = 1 / ARR (always round UP if fractional in patient counts). High Prevalence -> High PPV, Low NPV. Sensitivity & Specificity -> Fixed (no prevalence change). Lead-Time Bias = earlier diagnosis looks like longer survival without delaying death!",
                phase4TableTitle = "USMLE Step 3 & INI-CET Biostats Quick Sheet",
                phase4Headers = listOf("Metric / Bias", "Formula / Concept", "Prevalence / Study Effect"),
                phase4Rows = listOf(
                    listOf("NNT / NNH", "1 / |CER - EER| (1 / ARR or 1 / ARI)", "Uses ABSOLUTE risk, never RRR"),
                    listOf("PPV / NPV", "PPV = TP/(TP+FP); NPV = TN/(TN+FN)", "Prevalence UP -> PPV UP, NPV DOWN"),
                    listOf("Lead-Time Bias", "Screening finds disease earlier; same death date", "Artificial survival gain (fix: mortality rate)"),
                    listOf("Length-Time Bias", "Screening catches slow indolent tumors", "Overestimates benefit of screening")
                ),
                phase5Synapses = "NNT = 1 / ARR (never 1 / RRR); Prevalence UP -> PPV UP; SnNOut (high Sensitivity rules OUT) & SpPIn (high Specificity rules IN).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Convert percentages to decimals (0.040 - 0.015 = 0.025) before taking reciprocal.",
                    nextBestStep = "Verify prevalence direction: higher pre-test probability always raises PPV.",
                    confirmatoryTest = "2x2 contingency table verification (TP, FP, FN, TN)."
                )
            ),
            sourceCitation = "USMLE Step 3 Biostatistics; Fletcher Clinical Epidemiology."
        ),

        McqQuestion(
            id = "misc_2",
            subject = Subject.MISCELLANEOUS,
            topic = "Forensic Medicine & Toxicology: Organophosphate vs Acetaminophen",
            priorityTracks = listOf(ExamTrack.ERMP, ExamTrack.NEET_PG, ExamTrack.USMLE_STEP_3),
            stem = "A 24-year-old agricultural worker is brought in 45 minutes after an intentional ingestion of an unknown liquid pesticide. He is confused, coughing copious frothy secretions, vomiting, and passing loose stools. Exam shows pinpoint 1-mm pupils, profuse diaphoresis, diffuse expiratory wheezes, coarse pulmonary crackles, and widespread skeletal muscle fasciculations.",
            vitalsAndLabs = listOf(
                "T 36.6 C",
                "BP 92/58 mmHg",
                "HR 44/min",
                "RR 28/min",
                "SpO2 84% on room air"
            ),
            leadInQuestion = "After securing airway suctioning and decontamination, what is the first-line antidote sequence?",
            options = listOf(
                "IV atropine titrated rapidly until pulmonary secretions clear (bronchorrhea stops), followed by IV pralidoxime (2-PAM)",
                "IV pralidoxime alone without atropine",
                "IV physostigmine to reverse muscarinic toxicity",
                "Immediate IV flumazenil and naloxone",
                "Administer atropine strictly until pupils dilate to >6 mm even if lungs are dry"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "What kills the organophosphate-poisoned patient fastest, and what is the clinical endpoint for stopping atropine escalation?",
                phase2Solve = "DUMBBELSS / SLUDGE muscarinic overload (Diarrhea, Urination, Miosis, Bronchorrhea/Bronchospasm, Emesis, Lacrimation, Salivation, Sweating + bradycardia) + nicotinic fasciculations = Organophosphate poisoning [HIGH] (irreversible acetylcholinesterase phosphorylation — very high incidence in Ethiopia/South Asia!). Bronchorrhea/hypoxia is the #1 immediate killer. Give IV Atropine (double dose q5min [HIGH] until lungs are DRY and secretions clear — NOT pupil dilation!), then IV Pralidoxime (2-PAM) to regenerate AChE at nicotinic NMJ BEFORE 'aging' occurs!",
                phase3Audit = listOf(
                    OptionAudit("A", "IV atropine to dry secretions + IV pralidoxime", true, "Atropine reverses lethal muscarinic bronchorrhea/bradycardia; 2-PAM reverses nicotinic muscle weakness/fasciculations."),
                    OptionAudit("B", "Pralidoxime alone", false, "Does not rapidly reverse acute muscarinic bronchorrhea and respiratory arrest."),
                    OptionAudit("C", "IV physostigmine", false, "Physostigmine IS a cholinesterase inhibitor (antidote for anticholinergic poisoning, NOT cholinergic poisoning — would kill this patient!)."),
                    OptionAudit("D", "Flumazenil + naloxone", false, "Reverses benzos/opioids; organophosphate poisoning requires antimuscarinic + oxime therapy."),
                    OptionAudit("E", "Titrate atropine to pupil dilation", false, "CLASSIC TRAP: Pupil dilation lags behind or is unreliable; endpoint of atropinization is CLEAR LUNGS / cessation of bronchorrhea [HIGH].")
                ),
                phase4Pearl = "Toxicology Antidote Endpoints [HIGH]: Organophosphate -> Atropine endpoint = DRY LUNGS (never pupils!) + 2-PAM (give early before AChE aging). Acetaminophen -> NAC if >=4h level above Rumack-Matthew nomogram (150 mcg/mL at 4h [HIGH]) or unknown time/hepatotoxicity.",
                phase4TableTitle = "High-Yield Toxicology Antidote Pairs",
                phase4Headers = listOf("Toxin", "Hallmark Presentation", "Antidote & Endpoint"),
                phase4Rows = listOf(
                    listOf("Organophosphates", "SLUDGE + Miosis + Bradycardia + Fasciculations", "Atropine (dry lungs!) + Pralidoxime (2-PAM)"),
                    listOf("Acetaminophen", "RUQ pain, AST/ALT >1000 at 24-72h", "N-acetylcysteine (replenishes glutathione)"),
                    listOf("Methanol / Ethylene Glycol", "High-AG acidosis + osmolal gap + vision/renal", "Fomepizole (or Ethanol) + Folate/Pyridoxine"),
                    listOf("Beta-blocker / CCB", "Refractory bradycardia + shock (+ hyperglycemia in CCB)", "Glucagon / High-dose Insulin-Euglycemia + Ca2+")
                ),
                phase5Synapses = "Killer B's of Organophosphates (Bronchorrhea, Bronchospasm, Bradycardia) -> Titrate Atropine until lungs clear + Pralidoxime; Decontaminate clothes/skin (staff wear PPE!).",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "PPE, remove clothing/wash skin, airway suctioning, 100% O2, and IV atropine bolus.",
                    nextBestStep = "Escalate IV atropine until bronchorrhea clears + start IV pralidoxime (2-PAM) infusion.",
                    confirmatoryTest = "Clinical toxidrome (RBC acetylcholinesterase or serum butyrylcholinesterase activity if available; never wait for lab)."
                )
            ),
            sourceCitation = "WHO / Ethiopian STG 2021 Poisoning Guidelines; Goldfrank's Toxicologic Emergencies."
        ),

        McqQuestion(
            id = "misc_3",
            subject = Subject.MISCELLANEOUS,
            topic = "Diagnostic Radiology & Radiation Safety in Pregnancy",
            priorityTracks = listOf(ExamTrack.USMLE_STEP_3, ExamTrack.ERMP, ExamTrack.INI_CET),
            stem = "A 28-year-old woman at 22 weeks' gestation presents with 14 hours of periumbilical pain migrating to the right lower quadrant, anorexia, and low-grade fever. Abdominal exam shows localized RLQ tenderness and guarding. A graded-compression abdominal ultrasound is inconclusive because the appendix is not visualized.",
            vitalsAndLabs = listOf(
                "T 38.0 C",
                "BP 114/70 mmHg",
                "HR 102/min",
                "WBC 14,100/mm3",
                "Urinalysis: Negative"
            ),
            leadInQuestion = "What is the most appropriate next diagnostic imaging step?",
            options = listOf(
                "MRI abdomen and pelvis without intravenous gadolinium",
                "CT abdomen and pelvis with oral and IV contrast immediately",
                "Delay all imaging and observe with serial exams for 48 hours",
                "Diagnostic barium enema",
                "SPECT-CT nuclear medicine scan"
            ),
            correctIndex = 0,
            explanation = OnCourseExplanation(
                phase1Probe = "In a pregnant patient with inconclusive ultrasound for appendicitis, compare MRI (non-contrast) vs CT vs expectant delay!",
                phase2Solve = "Acute appendicitis is the most common non-obstetric surgical emergency in pregnancy [HIGH]. Graded-compression ultrasound is always FIRST-LINE (zero ionizing radiation). When US is non-diagnostic/inconclusive in a hemodynamically stable pregnant patient, ACR Appropriateness Criteria recommend MRI abdomen/pelvis WITHOUT gadolinium [HIGH] (sensitivity ~96%, specificity ~97%, zero ionizing radiation; gadolinium crosses the placenta and is avoided unless essential). Do not delay diagnosis for 48h because perforated appendicitis markedly raises fetal loss rate (~20-35% vs <2% unperforated [CHECK]).",
                phase3Audit = listOf(
                    OptionAudit("A", "MRI abdomen/pelvis without IV gadolinium", true, "High accuracy with zero ionizing radiation and avoids fetal gadolinium exposure."),
                    OptionAudit("B", "Immediate CT abdomen/pelvis", false, "CT (10-25 mGy) is below the 50-100 mGy deterministic fetal threshold, so it is acceptable ONLY if MRI is unavailable and delay risks perforation; MRI is preferred first."),
                    OptionAudit("C", "Observe 48 hours without imaging", false, "Perforation rate rises steeply after 24-36h, causing severe maternal-fetal morbidity."),
                    OptionAudit("D", "Barium enema", false, "Obsolete for appendicitis and carries significant pelvic radiation."),
                    OptionAudit("E", "SPECT-CT", false, "Inappropriate radiopharmaceutical + radiation exposure.")
                ),
                phase4Pearl = "Pregnancy Imaging Rules [HIGH]: (1) US -> Non-contrast MRI -> Low-dose CT (if MRI unavailable; NEVER withhold life-saving CT PE/trauma imaging because diagnostic CT dose <50 mGy threshold!). (2) Avoid IV Gadolinium in pregnancy.",
                phase4TableTitle = "Diagnostic Radiology & Radiation Thresholds",
                phase4Headers = listOf("Modality / Rule", "Typical Fetal Dose", "Pregnancy Guidance"),
                phase4Rows = listOf(
                    listOf("Ultrasound / Non-contrast MRI", "0 mGy", "Preferred 1st & 2nd line in pregnancy"),
                    listOf("Chest X-ray (shielded) / V/Q / CTPA", "<0.1 mGy / ~0.2-0.5 mGy", "Safe & mandatory if PE suspected!"),
                    listOf("Abdominal/Pelvic CT", "10-25 mGy", "Use if MRI unavailable & surgery depends on it"),
                    listOf("Deterministic Fetal Risk Threshold", ">50-100 mGy", "Single diagnostic CT does NOT exceed 50 mGy [HIGH]")
                ),
                phase5Synapses = "Pregnant appendicitis + inconclusive US -> Non-contrast MRI; If MRI unavailable (e.g., district hospital) -> Surgical clinical judgment or low-dose CT rather than letting appendix perforate!",
                threeWay = ThreeWayDiscrimination(
                    initialStep = "Graded-compression abdominal ultrasound + surgical consultation.",
                    nextBestStep = "MRI abdomen/pelvis without gadolinium (or surgical exploration/CT if MRI unavailable).",
                    confirmatoryTest = "MRI showing dilated non-compressible appendix (>6-7 mm) with periappendiceal inflammation."
                )
            ),
            guidelineDiscrepancy = GuidelineDiscrepancy(
                internationalStandard = "ACR / ACOG: Graded-compression US followed by non-contrast MRI abdomen/pelvis when US is non-diagnostic.",
                localEthiopianApproach = "Ethiopian Regional / Teaching Hospitals: Where 1.5T MRI is unavailable or wait times exceed hours, surgical exploration (diagnostic laparoscopy/open appendectomy) or modified Alvarado clinical scoring + repeat focused US is favored over risking appendiceal perforation.",
                whyTheyDiffer = "Limited MRI access outside major urban centers means timely clinical-surgical decision-making prevents fatal perforation."
            ),
            sourceCitation = "ACR Appropriateness Criteria; ACOG Committee Opinion 723."
        )
    )
}
