package com.example.data

import com.example.model.AnnotationPin
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.Specimen
import com.example.model.SpecimenVisualType

object SpecimenCatalogExtended {

    val extraSpecimens: List<Specimen> = listOf(
        Specimen(
            id = "spec_histotech",
            code = "SL-09",
            category = HistologyCategory.GENERAL_HISTOLOGY,
            visualType = SpecimenVisualType.SCHEMATIC_HISTOTECH,
            isRenderedMicrograph = false,
            title = LocalizedText("Tissue Section & Common Artifacts", "Toʻqima kesmasi va artefaktlar", "Гистологический срез и артефакты"),
            latinClassification = "Praeparatum histologicum",
            stain = LocalizedText("H&E / IHC Concept Schematic", "G&E / IGX sxemasi", "Схема Г&Э / ИГХ"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 640f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Illustrates proper H&E staining contrast alongside common processing artifacts: shrinkage cleft, knife chatter, fold, and trapped air bubble.",
                "Toʻgʻri G&E boʻyalish bilan birga keng tarqalgan artefaktlarni koʻrsatadi: qisqarish yoriqlari, pichoq izi, burma va havo pufagi.",
                "Демонстрирует контраст окраски Г&Э и частые артефакты: усадочную щель, следы ножа, складку и пузырёк воздуха."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("ht_1", 1, 0.24f, 0.30f, LocalizedText("Well-Fixed Parenchyma", "Sifatli fiksatsiya hududi", "Качественно фиксированный участок"), "Textus fixatus", LocalizedText("Uniform hematoxylin nuclei and eosin cytoplasm without tears.", "Yorilmagan bir tekis G&E boʻyalgan hujayralar.", "Равномерная окраска ядер и цитоплазмы без разрывов.")),
                AnnotationPin("ht_2", 2, 0.72f, 0.28f, LocalizedText("Air Bubble Artifact", "Havo pufagi artefakti", "Артефакт: пузырёк воздуха"), "Bulla aeris", LocalizedText("Refractile dark-rimmed circle trapped under the coverslip.", "Qoplama oyna ostida qolgan yaltiroq doira.", "Тёмный преломляющий ободок под покровным стеклом.")),
                AnnotationPin("ht_3", 3, 0.34f, 0.70f, LocalizedText("Tissue Fold Artifact", "Toʻqima burmasi", "Артефакт: складка среза"), "Plica sectionis", LocalizedText("Over-stained double-thick dark band created during mounting.", "Qalin ikki qavatli toʻq rangli chiziq.", "Перекрашенная двойная тёмная полоса.")),
                AnnotationPin("ht_4", 4, 0.74f, 0.68f, LocalizedText("Shrinkage Cleft", "Qisqarish yorigʻi", "Усадочная щель"), "Fissura retractionis", LocalizedText("Artificial empty space from rapid dehydration.", "Tez degidratatsiyadan hosil boʻlgan sunʼiy boʻshliq.", "Искусственное пространство из-за быстрой проводки."))
            )
        ),
        Specimen(
            id = "spec_bone_osteon",
            code = "SL-10",
            category = HistologyCategory.CARTILAGE_BONE,
            visualType = SpecimenVisualType.SCHEMATIC_BONE_OSTEON,
            isRenderedMicrograph = false,
            title = LocalizedText("Compact Bone (Osteon / Haversian System)", "Zich suyak (osteon / Gavers tizimi)", "Компактная кость (остеон)"),
            latinClassification = "Osteonum (systema Haversianum)",
            stain = LocalizedText("Ground Bone Schematic", "Shliflangan suyak sxemasi", "Схема шлифа кости"),
            baseMagnification = "200×",
            fieldWidthMicrometers = 440f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Cross-section showing concentric lamellae, central Haversian canal, osteocytes in lacunae linked by canaliculi, and cement line.",
                "Konsentrik plastinkalar, markaziy Gavers kanali, lakunalardagi osteotsitlar va sement chizigʻi koʻndalang kesmasi.",
                "Поперечный срез: концентрические пластинки, гаверсов канал, остеоциты в лакунах с канальцами и линия цементации."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin("bo_1", 1, 0.50f, 0.50f, LocalizedText("Haversian (Central) Canal", "Gavers markaziy kanali", "Гаверсов канал"), "Canalis centralis", LocalizedText("Houses capillaries, lymphatics, and unmyelinated nerves.", "Kapillyar, limfa va nervlarni saqlovchi kanal.", "Содержит капилляры, лимфососуды и нервы.")),
                AnnotationPin("bo_2", 2, 0.32f, 0.44f, LocalizedText("Concentric Lamellae", "Konsentrik plastinkalar", "Концентрические пластинки"), "Lamellae concentricae", LocalizedText("Calcified type I collagen rings alternating fiber angles.", "Kollagen yoʻnalishi navbatlashgan ohaklangan halqalar.", "Обызвествлённые коллагеновые кольца.")),
                AnnotationPin("bo_3", 3, 0.66f, 0.38f, LocalizedText("Osteocyte in Lacuna", "Lakunadagi osteotsit", "Остеоцит в лакуне"), "Osteocytus", LocalizedText("Mature bone cell maintaining mineralized matrix.", "Mineral matritsani saqlovchi yetuk suyak hujayrasi.", "Зрелая клетка, поддерживающая матрикс кости.")),
                AnnotationPin("bo_4", 4, 0.50f, 0.84f, LocalizedText("Cement Line", "Sement chizigʻi", "Линия цементации"), "Linea cementans", LocalizedText("Outer boundary separating osteon from interstitial lamellae.", "Osteonni oraligʻi plastinkadan ajratuvchi chegara.", "Граница остеона со вставочными пластинками."))
            )
        ),
        Specimen(
            id = "spec_skeletal_muscle",
            code = "SL-11",
            category = HistologyCategory.MUSCLE,
            visualType = SpecimenVisualType.SCHEMATIC_SKELETAL_MUSCLE,
            isRenderedMicrograph = false,
            title = LocalizedText("Skeletal Muscle (Longitudinal)", "Skelet muskuli (boʻylama kesma)", "Скелетная мышца (продольный срез)"),
            latinClassification = "Textus muscularis striatus skeletalis",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 250f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Parallel unbranched multinucleated cylindrical fibers displaying sarcomeric A/I striations and peripheral subsarcolemmal nuclei.",
                "Parallel tarmoqlanmagan koʻp yadroli tolalar, A/I targʻillik va periferik yadrolar.",
                "Параллельные неветвящиеся многоядерные волокна с дисками A/I и периферическими ядрами."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("sm_1", 1, 0.28f, 0.24f, LocalizedText("Peripheral Nucleus", "Periferik yadro", "Периферическое ядро"), "Nucleus subsarcolemmalis", LocalizedText("Flattened nucleus pushed directly beneath the sarcolemma.", "Sarkolemma ostiga siqilgan yassi yadro.", "Уплощённое ядро прямо под сарколеммой.")),
                AnnotationPin("sm_2", 2, 0.56f, 0.42f, LocalizedText("A Band (Dark)", "A-chiziq (toʻq)", "Диск A (тёмный)"), "Discus A", LocalizedText("Anisotropic band containing overlapping myosin and actin.", "Miozin va aktin ustma-ust joylashgan qism.", "Анизотропный диск с перекрытием миозина и актина.")),
                AnnotationPin("sm_3", 3, 0.64f, 0.42f, LocalizedText("I Band (Light) & Z Disc", "I-chiziq va Z-plastinka", "Диск I и линия Z"), "Discus I", LocalizedText("Isotropic actin-only band bisected by a thin Z line.", "Z-chiziq kesib oʻtuvchi faqat aktinli och hudud.", "Изотропный светлый диск, разделённый Z-линией.")),
                AnnotationPin("sm_4", 4, 0.44f, 0.68f, LocalizedText("Endomysium", "Endomiziy", "Эндомизий"), "Endomysium", LocalizedText("Delicate reticular connective sleeve around each fiber.", "Har bir tola atrofidagi nozik retikulyar qobiq.", "Тонкая ретикулярная оболочка вокруг каждого волокна."))
            )
        ),
        Specimen(
            id = "spec_liver",
            code = "SL-12",
            category = HistologyCategory.DIGESTIVE,
            visualType = SpecimenVisualType.SCHEMATIC_LIVER,
            isRenderedMicrograph = false,
            title = LocalizedText("Hepatic Lobule & Portal Triad", "Jigar boʻlakchasi va portal triada", "Печёночная долька и портальная триада"),
            latinClassification = "Lobulus hepaticus",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 950f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Hexagonal classic lobule with radiating hepatocyte plates converging toward a central vein, bordered by portal triads.",
                "Markaziy venaga yoʻnalgan gepatosit plastinkalari va burchaklarda portal triadali oltiburchak boʻlakcha.",
                "Шестиугольная долька с радиальными печёночными балками к центральной вене и портальными триадами по углам."
            ),
            difficulty = Difficulty.UNIVERSITY_EXAM,
            annotations = listOf(
                AnnotationPin("lv_1", 1, 0.50f, 0.50f, LocalizedText("Central Vein", "Markaziy vena", "Центральная вена"), "Vena centralis", LocalizedText("Collects blood from converging hepatic sinusoids.", "Sinusoidlardan qon yigʻuvchi markaziy vena.", "Собирает кровь из синусоидных капилляров.")),
                AnnotationPin("lv_2", 2, 0.34f, 0.42f, LocalizedText("Hepatocyte Cords", "Gepatosit ustunlari", "Печёночные балки"), "Trabeculae hepaticae", LocalizedText("One-to-two-cell-thick polygonal plates performing metabolism.", "Metabolizm bajaruvchi poligonal hujayra qatorlari.", "Трабекулы полигональных гепатоцитов.")),
                AnnotationPin("lv_3", 3, 0.78f, 0.24f, LocalizedText("Portal Triad", "Portal triada", "Портальная триада"), "Trias portalis", LocalizedText("Contains portal venule, hepatic arteriole, and bile ductule.", "Portal venula, arteriola va oʻt yoʻlidan iborat.", "Ветвь воротной вены, печёночной артерии и желчный проток.")),
                AnnotationPin("lv_4", 4, 0.62f, 0.58f, LocalizedText("Hepatic Sinusoid", "Jigar sinusoidi", "Синусоид печени"), "Vas sinusoideum", LocalizedText("Fenestrated capillary channel lined with Kupffer macrophages.", "Kupfer makrofaglari joylashgan keng kapillyar.", "Фенестрированный капилляр с клетками Купфера."))
            )
        ),
        Specimen(
            id = "spec_kidney",
            code = "SL-13",
            category = HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE,
            visualType = SpecimenVisualType.SCHEMATIC_KIDNEY,
            isRenderedMicrograph = false,
            title = LocalizedText("Renal Corpuscle & Cortex", "Buyrak tanachasi va poʻstloq qavat", "Почечное тельце и кора почки"),
            latinClassification = "Corpusculum renale",
            stain = LocalizedText("H&E / PAS Schematic", "G&E / PAS sxemasi", "Схема Г&Э / ШИК"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 280f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Glomerular capillary tuft surrounded by Bowman's capsular space, surrounded by brush-bordered proximal and pale distal tubules.",
                "Boumen kapsulasi boʻshligʻi bilan oʻralgan koptokcha, proksimal va distal naychalar.",
                "Клубочек капилляров в капсуле Боумена в окружении проксимальных и дистальных канальцев."
            ),
            difficulty = Difficulty.ADVANCED,
            annotations = listOf(
                AnnotationPin("kd_1", 1, 0.46f, 0.48f, LocalizedText("Glomerulus", "Koptokcha (glomerula)", "Клубочек"), "Glomerulus", LocalizedText("High-pressure fenestrated capillary tuft filtering plasma.", "Plazmani filtrlaydigan yuqori bosimli kapillyarlar.", "Фенестрированный клубочек для ультрафильтрации.")),
                AnnotationPin("kd_2", 2, 0.30f, 0.34f, LocalizedText("Bowman's Space", "Boumen boʻshligʻi", "Пространство Боумена"), "Spatium capsulare", LocalizedText("Collects initial ultrafiltrate before entering PCT.", "Birlamchi siydik toʻplanadigan boʻshliq.", "Полость сбора первичного ультрафильтрата.")),
                AnnotationPin("kd_3", 3, 0.78f, 0.36f, LocalizedText("Proximal Convoluted Tubule", "Proksimal egri naycha", "Проксимальный каналец"), "Tubulus contortus proximalis", LocalizedText("Eosinophilic cuboidal cells with prominent brush border.", "Choʻtkasimon hoshiyali eozinofil kubsimon hujayralar.", "Эозинофильные клетки с выраженной щёточной каёмкой.")),
                AnnotationPin("kd_4", 4, 0.76f, 0.74f, LocalizedText("Distal Convoluted Tubule", "Distal egri naycha", "Дистальный каналец"), "Tubulus contortus distalis", LocalizedText("Wider clear lumen lacking microvillous brush border.", "Kengroq och boʻshliqli, choʻtkasimon hoshiyasiz naycha.", "Широкий светлый просвет без щёточной каёмки."))
            )
        ),
        Specimen(
            id = "spec_lung",
            code = "SL-14",
            category = HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE,
            visualType = SpecimenVisualType.SCHEMATIC_LUNG,
            isRenderedMicrograph = false,
            title = LocalizedText("Bronchiole & Alveolar Sacs", "Bronxiola va alveola qopchalari", "Бронхиола и альвеолярные мешочки"),
            latinClassification = "Bronchiolus et alveoli pulmonis",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 720f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Cartilage-free bronchiole ringed by smooth muscle surrounded by thin-walled air-filled alveoli lined by type I and II pneumocytes.",
                "Togʻaysiz silliq mushakli bronxiola va I/II tur pnevmotsitli yupqa devorli alveolalar.",
                "Безхрящевая бронхиола с гладкой мускулатурой и тонкостенные альвеолы с пневмоцитами I и II типов."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin("lg_1", 1, 0.34f, 0.44f, LocalizedText("Bronchiole Lumen", "Bronxiola boʻshligʻi", "Просвет бронхиолы"), "Bronchiolus", LocalizedText("Star-shaped airway lined by ciliated & club cells, no cartilage.", "Togʻaysiz kiprikli va Klara hujayrali havo yoʻli.", "Складчатый просвет без хряща с клетками Клара.")),
                AnnotationPin("lg_2", 2, 0.34f, 0.62f, LocalizedText("Smooth Muscle Ring", "Silliq mushak halqasi", "Кольцо гладких мышц"), "Tunica muscularis", LocalizedText("Governs bronchoconstriction and dilation.", "Bronx torayishi va kengayishini boshqaradi.", "Регулирует просвет бронхиолы.")),
                AnnotationPin("lg_3", 3, 0.72f, 0.36f, LocalizedText("Type I Pneumocyte", "I tur pnevmotsit", "Пневмоцит I типа"), "Pneumocytus typi I", LocalizedText("Ultra-thin squamous cell forming the blood–air barrier.", "Gaz almashinuv toʻsigʻini hosil qiluvchi yassi hujayra.", "Тончайшая клетка аэрогематического барьера.")),
                AnnotationPin("lg_4", 4, 0.68f, 0.66f, LocalizedText("Type II Pneumocyte", "II tur pnevmotsit", "Пневмоцит II типа"), "Pneumocytus typi II", LocalizedText("Cuboidal septal cell secreting pulmonary surfactant.", "Surfaktant ishlab chiqaruvchi kubsimon hujayra.", "Кубическая клетка, синтезирующая сурфактант."))
            )
        ),
        Specimen(
            id = "spec_skin",
            code = "SL-15",
            category = HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY,
            visualType = SpecimenVisualType.SCHEMATIC_SKIN,
            isRenderedMicrograph = false,
            title = LocalizedText("Thick Skin (Epidermis & Dermis)", "Qalin teri (epidermis va derma)", "Толстая кожа (эпидермис и дерма)"),
            latinClassification = "Cutis crassa",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 880f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Keratinized stratified squamous epithelium exhibiting thick stratum corneum, granular layer, dermal papillae, and coiled eccrine glands.",
                "Qalin muguz qavatli koʻp qavatli yassi epiteliy, donador qavat, derma soʻrgʻichlari va ter bezlari.",
                "Многослойный плоский ороговевающий эпителий с толстым роговым слоем, сосочками дермы и потовыми железами."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("sk_1", 1, 0.50f, 0.16f, LocalizedText("Stratum Corneum", "Muguz qavat", "Роговой слой"), "Stratum corneum", LocalizedText("Anucleate flattened keratinized squames forming barrier.", "Yadrosiz muguzlangan yassi hujayralar toʻsigʻi.", "Безъядерные ороговевшие чешуйки защитного барьера.")),
                AnnotationPin("sk_2", 2, 0.50f, 0.36f, LocalizedText("Stratum Granulosum", "Donador qavat", "Зернистый слой"), "Stratum granulosum", LocalizedText("Basophilic keratohyalin granules driving lipid sealing.", "Lipid qatlamini shakllantiruvchi keratogialin donachalari.", "Базофильные гранулы кератогиалина.")),
                AnnotationPin("sk_3", 3, 0.32f, 0.54f, LocalizedText("Dermal Papilla", "Derma soʻrgʻichi", "Сосочек дермы"), "Papilla dermalis", LocalizedText("Interdigitating loose CT bringing capillaries and Meissner corpuscles.", "Kapillyar va Meysner tanachali derma oʻsimtasi.", "Рыхлая ткань с капиллярами и тельцами Мейснера.")),
                AnnotationPin("sk_4", 4, 0.72f, 0.78f, LocalizedText("Eccrine Sweat Gland", "Ekkrin ter bezi", "Эккриновая потовая железа"), "Glandula sudorifera", LocalizedText("Simple coiled tubular gland aiding thermoregulation.", "Termoregulyatsiyada qatnashuvchi oʻralgan bez.", "Трубчатая потовая железа для терморегуляции."))
            )
        ),
        Specimen(
            id = "spec_lymph_node",
            code = "SL-16",
            category = HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY,
            visualType = SpecimenVisualType.SCHEMATIC_LYMPH_NODE,
            isRenderedMicrograph = false,
            title = LocalizedText("Lymph Node (Cortex & Germinal Center)", "Limfa tuguni (poʻstloq va koʻpayish markazi)", "Лимфатический узел (кора и центр размножения)"),
            latinClassification = "Nodus lymphoideus",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 800f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Encapsulated lymphoid organ with subcapsular sinus, B-cell secondary follicle containing a pale germinal center, and T-cell paracortex.",
                "Subkapsulyar sinusli kapsula, och germinal markazli B-limfotsit follikulalari va T-limfotsit parakorteksi.",
                "Капсула, субкапсулярный синус, вторичные B-фолликулы со светлыми центрами размножения и T-зона паракортекса."
            ),
            difficulty = Difficulty.UNIVERSITY_EXAM,
            annotations = listOf(
                AnnotationPin("ln_1", 1, 0.50f, 0.12f, LocalizedText("Fibrous Capsule", "Tolali kapsula", "Фиброзная капсула"), "Capsula", LocalizedText("Dense irregular collagen enclosing the lymph node.", "Limfa tugunini oʻrovchi zich biriktiruvchi kapsula.", "Плотная волокнистая капсула узла.")),
                AnnotationPin("ln_2", 2, 0.50f, 0.22f, LocalizedText("Subcapsular Sinus", "Subkapsulyar sinus", "Субкапсулярный синус"), "Sinus subcapsularis", LocalizedText("Channel receiving afferent lymph rich in antigen.", "Afferent limfa kiruvchi kanal.", "Канал поступления афферентной лимфы.")),
                AnnotationPin("ln_3", 3, 0.34f, 0.48f, LocalizedText("Germinal Center", "Koʻpayish markazi", "Центр размножения"), "Centrum germinale", LocalizedText("Pale active hub of proliferating B lymphoblasts.", "Faol B-limfoblastlar koʻpayadigan och markaz.", "Светлая зона пролиферации B-лимфобластов.")),
                AnnotationPin("ln_4", 4, 0.72f, 0.70f, LocalizedText("Paracortex (T-Cell Zone)", "Parakorteks (T-hudud)", "Паракортекс (T-зона)"), "Paracortex", LocalizedText("Contains T lymphocytes and high endothelial venules (HEVs).", "T-limfotsitlar va baland endoteliyli venulalar hududi.", "T-лимфоциты и венулы с высоким эндотелием."))
            )
        )
    )
}
