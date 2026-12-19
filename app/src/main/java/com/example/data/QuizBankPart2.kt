package com.example.data

import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuizQuestion

object QuizBankPart2 {
    val questions: List<QuizQuestion> = listOf(
        // MUSCLE (5)
        QuizQuestion(
            "q_ms_1", HistologyCategory.MUSCLE, Difficulty.BEGINNER,
            LocalizedText("Which muscle type is uniquely characterized by dark transverse intercalated discs?", "Toʻq koʻndalang kiritma disklar qaysi muskul turiga xos?"),
            listOf(LocalizedText("Skeletal muscle", "Skelet muskuli"), LocalizedText("Cardiac muscle", "Yurak muskuli"), LocalizedText("Smooth muscle", "Silliq muskul"), LocalizedText("Tendon", "Pay")),
            1,
            LocalizedText("Intercalated discs link cardiomyocytes mechanically and electrically.", "Kiritma disklar kardiomiotsitlarni mexanik va elektr jihatdan birlashtiradi.")
        ),
        QuizQuestion(
            "q_ms_2", HistologyCategory.MUSCLE, Difficulty.BEGINNER,
            LocalizedText("Where are the multiple nuclei located inside a skeletal muscle fiber?", "Skelet muskul tolasidagi koʻp sonli yadrolar qayerda joylashadi?"),
            listOf(LocalizedText("At the center of the fiber", "Tola markazida"), LocalizedText("Directly beneath the sarcolemma (peripheral)", "Sarkolemma ostida (periferiyada)"), LocalizedText("Inside intercalated discs", "Kiritma disklar ichida"), LocalizedText("Within the endomysium", "Endomiziy ichida")),
            1,
            LocalizedText("Tightly packed myofibrils push skeletal muscle nuclei to the extreme periphery.", "Zich joylashgan miofibrillar yadrolarni tolaning chetiga siqib chiqaradi.")
        ),
        QuizQuestion(
            "q_ms_3", HistologyCategory.MUSCLE, Difficulty.INTERMEDIATE,
            LocalizedText("What defines the boundaries of one sarcomere?", "Bitta sarkomerning chegaralarini nima belgilaydi?"),
            listOf(LocalizedText("Two adjacent Z-discs", "Ikki qoʻshni Z-chiziq"), LocalizedText("Two M-lines", "Ikki M-chiziq"), LocalizedText("One I-band only", "Faqat bitta I-disk"), LocalizedText("Two intercalated discs", "Ikki kiritma disk")),
            0,
            LocalizedText("A sarcomere spans from one Z-disc to the next Z-disc and is the fundamental contractile unit.", "Sarkomer bitta Z-chiziqdan keyingisigacha davom etuvchi asosiy qisqarish birligidir.")
        ),
        QuizQuestion(
            "q_ms_4", HistologyCategory.MUSCLE, Difficulty.INTERMEDIATE,
            LocalizedText("Which muscle type lacks visible striations and contains central spindle-shaped nuclei?", "Koʻrinadigan targʻilligi yoʻq va markaziy urchuqsimon yadroli muskul qaysi?"),
            listOf(LocalizedText("Skeletal muscle", "Skelet muskuli"), LocalizedText("Smooth muscle", "Silliq muskul"), LocalizedText("Cardiac muscle", "Yurak muskuli"), LocalizedText("Purkinje fiber", "Purkinye tolasi")),
            1,
            LocalizedText("Smooth muscle cells use lattice-arranged filaments anchored to dense bodies instead of sarcomeres.", "Silliq muskul hujayralari sarkomer oʻrniga zich tanachalarga ulangan filamentlardan foydalanadi.")
        ),
        QuizQuestion(
            "q_ms_5", HistologyCategory.MUSCLE, Difficulty.ADVANCED,
            LocalizedText("Which stem cell enables limited regeneration of adult skeletal muscle after injury?", "Shikastlangandan soʻng skelet muskulining tiklanishini qaysi hujayra taʼminlaydi?"),
            listOf(LocalizedText("Satellite cell", "Satellit hujayra"), LocalizedText("Schwann cell", "Shvann hujayrasi"), LocalizedText("Paneth cell", "Panet hujayrasi"), LocalizedText("Chondroblast", "Xondroblast")),
            0,
            LocalizedText("Quiescent satellite cells lie between the sarcolemma and external lamina of skeletal fibers.", "Satellit hujayralar skelet tolalari sarkolemmasi va tashqi lamina orasida joylashadi.")
        ),
        // NERVOUS (5)
        QuizQuestion(
            "q_nv_1", HistologyCategory.NERVOUS, Difficulty.BEGINNER,
            LocalizedText("What are the basophilic cytoplasmic clumps seen in neuronal cell bodies representing rough ER?", "Neyron tanasidagi donador EPT ni ifodalovchi bazofil toʻplamlar nima deyiladi?"),
            listOf(LocalizedText("Nissl bodies", "Nissl tanachalari"), LocalizedText("Dense bodies", "Zich tanachalar"), LocalizedText("Osteons", "Osteonlar"), LocalizedText("Goblet granules", "Qadahsimon donachalar")),
            0,
            LocalizedText("Nissl bodies (chromatophilic substance) reflect abundant rER and ribosomes needed for protein synthesis.", "Nissl tanachalari oqsil sintezi uchun zarur boʻlgan donador EPT va ribosomalar toʻplamidir.")
        ),
        QuizQuestion(
            "q_nv_2", HistologyCategory.NERVOUS, Difficulty.BEGINNER,
            LocalizedText("Which neuronal process primarily conducts action potentials away from the cell body?", "Harakat potensialini hujayra tanasidan uzoqqa oʻtkazuvchi oʻsimta qaysi?"),
            listOf(LocalizedText("Dendrite", "Dendrit"), LocalizedText("Axon", "Akson"), LocalizedText("Microvillus", "Mikrovorsinka"), LocalizedText("Cilium", "Kiprik")),
            1,
            LocalizedText("Each neuron typically sends a single axon originating at the axon hillock toward target synapses.", "Har bir neyron odatda akson tepaligidan boshlanuvchi bitta akson chiqaradi.")
        ),
        QuizQuestion(
            "q_nv_3", HistologyCategory.NERVOUS, Difficulty.INTERMEDIATE,
            LocalizedText("Which glial cell myelinates axons in the peripheral nervous system (PNS)?", "Periferik nerv tizimida (PNT) aksonlarni qaysi gliyal hujayra miyelinlaydi?"),
            listOf(LocalizedText("Astrocyte", "Astrosit"), LocalizedText("Oligodendrocyte", "Oligodendrotsit"), LocalizedText("Schwann cell", "Shvann hujayrasi"), LocalizedText("Ependymal cell", "Ependima hujayrasi")),
            2,
            LocalizedText("Schwann cells wrap individually around segments of peripheral axons to produce myelin.", "Shvann hujayralari periferik akson segmentlarini alohida oʻrab miyelin hosil qiladi.")
        ),
        QuizQuestion(
            "q_nv_4", HistologyCategory.NERVOUS, Difficulty.INTERMEDIATE,
            LocalizedText("What are the short unmyelinated gaps along an axon responsible for saltatory conduction?", "Sakrovchan oʻtkazishni taʼminlovchi akson boʻylab miyelinsiz oraliqlar nima deyiladi?"),
            listOf(LocalizedText("Nodes of Ranvier", "Ranvye boʻgʻinlari"), LocalizedText("Synaptic clefts", "Sinaptik yoriqlar"), LocalizedText("Central lacteals", "Markaziy lakteallar"), LocalizedText("Canaliculi", "Kanalchalar")),
            0,
            LocalizedText("Voltage-gated sodium channels cluster densely at nodes of Ranvier to regenerate impulses rapidly.", "Kuchlanishga bogʻliq natriy kanallari Ranvye boʻgʻinlarida toʻplanadi.")
        ),
        QuizQuestion(
            "q_nv_5", HistologyCategory.NERVOUS, Difficulty.ADVANCED,
            LocalizedText("Which CNS glial cell serves as the resident immune macrophage?", "Markaziy nerv tizimining rezident makrofagi vazifasini qaysi gliyal hujayra bajaradi?"),
            listOf(LocalizedText("Microglia", "Mikroglia"), LocalizedText("Satellite cell", "Satellit hujayra"), LocalizedText("Astrocyte", "Astrosit"), LocalizedText("Neuron", "Neyron")),
            0,
            LocalizedText("Microglia derive from yolk-sac myeloid progenitors and phagocytose debris during CNS injury.", "Mikroglia MNT shikastlanganda fagotsitoz qiluvchi immun hujayralardir.")
        ),
        // CARDIOVASCULAR (5)
        QuizQuestion(
            "q_cv_1", HistologyCategory.CARDIOVASCULAR, Difficulty.BEGINNER,
            LocalizedText("Which epithelium lines the inner lumen of all blood vessels and heart chambers?", "Barcha qon tomirlar va yurak boʻshliqlarini qaysi epiteliy qoplaydi?"),
            listOf(LocalizedText("Simple columnar", "Bir qavatli ustunsimon"), LocalizedText("Endothelium (simple squamous)", "Endoteliy (bir qavatli yassi)"), LocalizedText("Transitional", "Oʻtuvchi"), LocalizedText("Stratified cuboidal", "Koʻp qavatli kubsimon")),
            1,
            LocalizedText("Endothelium is a specialized simple squamous lining preventing thrombosis and regulating tone.", "Endoteliy trombozni oldini oluvchi va tomir tonusini boshqaruvchi bir qavatli yassi qoplamadir.")
        ),
        QuizQuestion(
            "q_cv_2", HistologyCategory.CARDIOVASCULAR, Difficulty.INTERMEDIATE,
            LocalizedText("Which refractile structure clearly separates tunica intima from tunica media in muscular arteries?", "Mushak arteriyalarida tunica intima va tunica mediani qaysi tuzilma ajratadi?"),
            listOf(LocalizedText("Internal elastic lamina", "Ichki elastik membrana"), LocalizedText("Vasa vasorum", "Vasa vasorum"), LocalizedText("Muscularis mucosae", "Mushak plastinkasi"), LocalizedText("Perichondrium", "Perixondriy")),
            0,
            LocalizedText("The scalloped eosinophilic internal elastic lamina is a diagnostic hallmark of muscular arteries.", "Toʻlqinsimon ichki elastik membrana mushak arteriyalarining muhim diagnostik belgisidir.")
        ),
        QuizQuestion(
            "q_cv_3", HistologyCategory.CARDIOVASCULAR, Difficulty.INTERMEDIATE,
            LocalizedText("Which blood vessels provide the greatest resistance to systemic blood flow?", "Tizimli qon oqimiga eng katta qarshilikni qaysi tomirlar koʻrsatadi?"),
            listOf(LocalizedText("Aorta", "Aorta"), LocalizedText("Arterioles", "Arteriolalar"), LocalizedText("Large veins", "Yirik venalar"), LocalizedText("Venules", "Venulalar")),
            1,
            LocalizedText("Small-diameter arterioles with 1–3 smooth muscle layers regulate blood pressure and distribution.", "1–3 qavat silliq mushakka ega arteriolalar qon bosimi va taqsimotini boshqaradi.")
        ),
        QuizQuestion(
            "q_cv_4", HistologyCategory.CARDIOVASCULAR, Difficulty.INTERMEDIATE,
            LocalizedText("What are the small nutrient blood vessels supplying the outer walls of large arteries and veins?", "Yirik arteriya va venalarning tashqi devorini oziqlantiruvchi mayda tomirlar nima deyiladi?"),
            listOf(LocalizedText("Vasa vasorum", "Vasa vasorum"), LocalizedText("Central lacteals", "Markaziy lakteallar"), LocalizedText("Haversian canals", "Gavers kanallari"), LocalizedText("Purkinje fibers", "Purkinye tolalari")),
            0,
            LocalizedText("Thick outer vascular walls exceed diffusion distance from the lumen and require vasa vasorum.", "Qalin devorlarga boʻshliqdan diffuziya yetmaydi, shuning uchun vasa vasorum zarur.")
        ),
        QuizQuestion(
            "q_cv_5", HistologyCategory.CARDIOVASCULAR, Difficulty.ADVANCED,
            LocalizedText("Which capillary subtype is found in liver sinusoids and bone marrow allowing large proteins and cells to pass?", "Jigar va suyak koʻmigida yirik oqsillar hamda hujayralar oʻtishiga imkon beruvchi kapillyar turi qaysi?"),
            listOf(LocalizedText("Continuous capillary", "Uzluksiz kapillyar"), LocalizedText("Fenestrated capillary", "Fenestrlangan kapillyar"), LocalizedText("Sinusoidal (discontinuous) capillary", "Sinusoidal (uzilishli) kapillyar"), LocalizedText("Muscular venule", "Mushak venulasi")),
            2,
            LocalizedText("Sinusoids have wide intercellular gaps and an incomplete basal lamina for rapid exchange.", "Sinusoidlar keng hujayralararo boʻshliq va toʻliq boʻlmagan bazal laminaga ega.")
        ),
        // DIGESTIVE (5)
        QuizQuestion(
            "q_dg_1", HistologyCategory.DIGESTIVE, Difficulty.BEGINNER,
            LocalizedText("Which four concentric layers form the general wall of the GI tract from lumen outward?", "Oshqozon-ichak devorining boʻshliqdan tashqariga tomon toʻrt qavati qaysilar?"),
            listOf(
                LocalizedText("Mucosa, Submucosa, Muscularis externa, Serosa/Adventitia", "Shilliq, Shilliq osti, Tashqi mushak, Seroza/Adventitsiya"),
                LocalizedText("Intima, Media, Adventitia, Endocardium", "Intima, Media, Adventitsiya, Endokard"),
                LocalizedText("Epidermis, Dermis, Subcutis, Fascia", "Epidermis, Derma, Teri osti, Fassiya"),
                LocalizedText("Perichondrium, Cortex, Medulla, Capsule", "Perixondriy, Poʻstloq, Magʻiz, Kapsula")
            ),
            0,
            LocalizedText("This conserved four-layer plan extends from the esophagus through the large intestine.", "Ushbu toʻrt qavatli tuzilma qiziloʻngachdan yoʻgʻon ichakkacha saqlanadi.")
        ),
        QuizQuestion(
            "q_dg_2", HistologyCategory.DIGESTIVE, Difficulty.BEGINNER,
            LocalizedText("Which thin smooth muscle layer separates the mucosa from the submucosa?", "Shilliq qavatni shilliq ostidan qaysi yupqa silliq mushak qatlami ajratadi?"),
            listOf(LocalizedText("Muscularis mucosae", "Mushak plastinkasi (muscularis mucosae)"), LocalizedText("Internal elastic lamina", "Ichki elastik membrana"), LocalizedText("Basement membrane", "Bazal membrana"), LocalizedText("External serosa", "Tashqi seroza")),
            0,
            LocalizedText("The muscularis mucosae produces subtle local folds and villus movement.", "Mushak plastinkasi vorsinkalarning mahalliy harakatini taʼminlaydi.")
        ),
        QuizQuestion(
            "q_dg_3", HistologyCategory.DIGESTIVE, Difficulty.INTERMEDIATE,
            LocalizedText("Which antimicrobial epithelial cell resides at the base of the crypts of Lieberkühn?", "Liberyukun kriptalarining tubida joylashgan antimikrob hujayra qaysi?"),
            listOf(LocalizedText("Paneth cell", "Panet hujayrasi"), LocalizedText("Parietal cell", "Parietal hujayra"), LocalizedText("Osteoblast", "Osteoblast"), LocalizedText("Chief cell", "Bosh hujayra")),
            0,
            LocalizedText("Paneth cells display bright apical eosinophilic granules containing lysozyme and defensins.", "Panet hujayralari lizotsim va defenzinlarga boy yorqin eozinofil donachalarga ega.")
        ),
        QuizQuestion(
            "q_dg_4", HistologyCategory.DIGESTIVE, Difficulty.INTERMEDIATE,
            LocalizedText("What vessel inside each intestinal villus transports absorbed dietary fats?", "Har bir ichak vorsinkasidagi qaysi tomir soʻrilgan yogʻlarni tashiydi?"),
            listOf(LocalizedText("Central lacteal", "Markaziy limfa kapillyari"), LocalizedText("Vasa vasorum", "Vasa vasorum"), LocalizedText("Venous sinus", "Vena sinusi"), LocalizedText("Arteriole", "Arteriola")),
            0,
            LocalizedText("Central lacteals are blind-ended lymphatic capillaries collecting chylomicrons.", "Markaziy lakteallar xilomikronlarni yigʻuvchi berk uchli limfa kapillyarlaridir.")
        ),
        QuizQuestion(
            "q_dg_5", HistologyCategory.DIGESTIVE, Difficulty.ADVANCED,
            LocalizedText("Which enteric nerve plexus sits between the inner circular and outer longitudinal layers of muscularis externa?", "Tashqi mushakning ichki aylana va tashqi boʻylama qavatlari orasida qaysi nerv chigali joylashgan?"),
            listOf(LocalizedText("Auerbach's myenteric plexus", "Auerbax mushakaro chigali"), LocalizedText("Meissner's submucosal plexus", "Meyssner shilliq osti chigali"), LocalizedText("Choroid plexus", "Qon tomir chigali"), LocalizedText("Brachial plexus", "Yelka chigali")),
            0,
            LocalizedText("Auerbach's (myenteric) plexus drives coordinated peristaltic contractions along the gut wall.", "Auerbax chigali ichak devori peristaltikasini boshqaradi.")
        )
    )

    val allQuestions: List<QuizQuestion> = QuizBankPart1.questions + questions
}
