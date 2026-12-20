package com.example.data

import com.example.model.AnnotationPin
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.Specimen
import com.example.model.SpecimenVisualType

object SpecimenCatalog {

    private val coreSpecimens: List<Specimen> = listOf(
        Specimen(
            id = "spec_epithelium",
            code = "SL-01",
            category = HistologyCategory.EPITHELIAL,
            visualType = SpecimenVisualType.MICROGRAPH_EPITHELIUM,
            isRenderedMicrograph = true,
            title = LocalizedText(
                "Simple Columnar Epithelium (Intestinal Mucosa)",
                "Bir qavatli ustunsimon epiteliy (ichak shilliq qavati)",
                "Однослойный цилиндрический эпителий (слизистая кишки)"
            ),
            latinClassification = "Epithelium simplex columnare",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)", "Гематоксилин и эозин (Г&Э)"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 260f,
            sourceAttribution = LocalizedText(
                "HistoLab illustrative H&E rendering (sample asset — verify with licensed atlas).",
                "HistoLab namunaviy G&E tasviri (namuna — litsenziyalangan atlas bilan tekshiring).",
                "Иллюстративный рендер Г&Э HistoLab (образец — сверяйте с лицензированным атласом)."
            ),
            description = LocalizedText(
                "Tall, polarized absorptive enterocytes form a single orderly layer resting on a basement membrane, interspersed with pale mucin-secreting goblet cells and lined apically by microvilli.",
                "Baland, qutblangan soʻruvchi enterotsitlar bazal membrana ustida bitta tartibli qavat hosil qiladi; ular orasida och shilimshiq ajratuvchi qadahsimon hujayralar va apikal mikrovorsinkalar joylashgan.",
                "Высокие поляризованные энтероциты образуют один ряд на базальной мембране; между ними видны светлые бокаловидные клетки и апикальная щёточная каёмка из микроворсинок."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("ep_1", 1, 0.50f, 0.16f, LocalizedText("Intestinal Lumen", "Ichak boʻshligʻi", "Просвет кишки"), "Lumen intestini", LocalizedText("Free apical space where nutrients contact enterocytes.", "Ozuqa moddalar enterotsitlarga tegadigan erkin boʻshliq.", "Свободная апикальная полость контакта с питательными веществами.")),
                AnnotationPin("ep_2", 2, 0.34f, 0.35f, LocalizedText("Brush Border (Microvilli)", "Choʻtkasimon hoshiya", "Щёточная каёмка (микроворсинки)"), "Limbus striatus", LocalizedText("Actin-supported apical projections expanding absorptive area.", "Soʻrilish yuzasini kengaytiruvchi apikal oʻsimtalar.", "Апикальные выросты, увеличивающие площадь всасывания.")),
                AnnotationPin("ep_3", 3, 0.62f, 0.50f, LocalizedText("Goblet Cell", "Qadahsimon hujayra", "Бокаловидная клетка"), "Exocrinocytus caliciformis", LocalizedText("Unicellular gland packed with pale mucin granules.", "Och mutsin donachalariga boy bir hujayrali bez.", "Одноклеточная железа со светлыми гранулами муцина.")),
                AnnotationPin("ep_4", 4, 0.48f, 0.65f, LocalizedText("Basal Oval Nucleus", "Bazal oval yadro", "Базальное овальное ядро"), "Nucleus basalis", LocalizedText("Aligned basophilic nuclei in the basal third of enterocytes.", "Enterotsitlarning bazal qismidagi bir tekis joylashgan yadrolar.", "Базофильные ядра, выровненные в базальной трети клеток.")),
                AnnotationPin("ep_5", 5, 0.50f, 0.72f, LocalizedText("Basement Membrane", "Bazal membrana", "Базальная мембрана"), "Membrana basalis", LocalizedText("Extracellular sheet anchoring epithelium to lamina propria.", "Epiteliyni xususiy plastinkaga biriktiruvchi qatlam.", "Внеклеточная пластинка, фиксирующая эпителий.")),
                AnnotationPin("ep_6", 6, 0.30f, 0.86f, LocalizedText("Lamina Propria", "Xususiy plastinka", "Собственная пластинка"), "Lamina propria mucosae", LocalizedText("Loose connective tissue containing capillaries and lymphocytes.", "Kapillyar va limfotsitlarga ega gʻovak biriktiruvchi toʻqima.", "Рыхлая соединительная ткань с капиллярами и лимфоцитами."))
            )
        ),
        Specimen(
            id = "spec_connective",
            code = "SL-02",
            category = HistologyCategory.CONNECTIVE,
            visualType = SpecimenVisualType.SCHEMATIC_CONNECTIVE,
            isRenderedMicrograph = false,
            title = LocalizedText("Loose Areolar Connective Tissue", "Gʻovak tolali biriktiruvchi toʻqima", "Рыхлая волокнистая соединительная ткань"),
            latinClassification = "Textus connectivus laxus",
            stain = LocalizedText("H&E / Verhoeff Schematic", "G&E / Verhoeff sxemasi", "Схема Г&Э / Верхоффа"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 300f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Abundant ground substance traversed by wavy collagen bundles, thin elastic fibers, spindle fibroblasts, and immune cells.",
                "Toʻlqinsimon kollagen tutamlari, ingichka elastik tolalar, fibroblastlar va immun hujayralar kesib oʻtuvchi moʻl asosiy modda.",
                "Обилие основного вещества с извитыми пучками коллагена, тонкими эластическими волокнами, фибробластами и иммунными клетками."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("ct_1", 1, 0.32f, 0.32f, LocalizedText("Collagen Fiber Bundle", "Kollagen tutami", "Пучок коллагеновых волокон"), "Fibrae collageni", LocalizedText("Thick wavy eosinophilic type I collagen providing tensile strength.", "Choʻzilishga chidamli qalin eozinofil I-tur kollagen tutamlari.", "Толстые эозинофильные пучки коллагена I типа для прочности.")),
                AnnotationPin("ct_2", 2, 0.68f, 0.28f, LocalizedText("Elastic Fiber", "Elastik tola", "Эластическое волокно"), "Fibra elastica", LocalizedText("Thin branching elastin fiber conferring recoil.", "Qaytish xususiyatini beruvchi ingichka tarmoqlanuvchi tola.", "Тонкие ветвящиеся волокна эластина, обеспечивающие упругость.")),
                AnnotationPin("ct_3", 3, 0.48f, 0.56f, LocalizedText("Fibroblast", "Fibroblast", "Фибробласт"), "Fibroblastus", LocalizedText("Spindle cell synthesizing collagen, elastin, and ground substance.", "Kollagen, elastin va asosiy modda sintezlovchi hujayra.", "Веретеновидная клетка, синтезирующая волокна и матрикс.")),
                AnnotationPin("ct_4", 4, 0.72f, 0.70f, LocalizedText("Mast Cell", "Semiz hujayra", "Тучная клетка"), "Mastocytus", LocalizedText("Granule-rich immune cell releasing histamine and heparin.", "Gistamin va geparin ajratuvchi donador immun hujayra.", "Клетка с базофильными гранулами гистамина и гепарина.")),
                AnnotationPin("ct_5", 5, 0.14f, 0.36f, LocalizedText("Lymphocyte / Immune Cell", "Limfotsit", "Лимфоцит"), "Lymphocytus", LocalizedText("Round basophilic leukocyte defending connective spaces.", "Biriktiruvchi boʻshliqni himoya qiluvchi yumaloq leykotsit.", "Округлый лейкоцит, участвующий в иммунном ответе."))
            )
        ),
        Specimen(
            id = "spec_cartilage",
            code = "SL-03",
            category = HistologyCategory.CARTILAGE_BONE,
            visualType = SpecimenVisualType.MICROGRAPH_CARTILAGE,
            isRenderedMicrograph = true,
            title = LocalizedText("Hyaline Cartilage", "Gialin togʻay", "Гиалиновый хрящ"),
            latinClassification = "Cartilago hyalina",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)", "Гематоксилин и эозин (Г&Э)"),
            baseMagnification = "200×",
            fieldWidthMicrometers = 420f,
            sourceAttribution = LocalizedText("HistoLab illustrative H&E rendering (sample asset).", "HistoLab namunaviy G&E tasviri (namuna).", "Иллюстративный рендер Г&Э HistoLab (образец)."),
            description = LocalizedText(
                "Glassy basophilic matrix of type II collagen and proteoglycans surrounding chondrocytes inside lacunae, edged by perichondrium.",
                "II-tur kollagen va proteoglikanlardan iborat shishasimon bazofil matritsa, lakunalardagi xondrotsitlar va perixondriy.",
                "Стекловидный базофильный матрикс с коллагеном II типа и протеогликанами, хондроцитами в лакунах и надхрящницей."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin("ca_1", 1, 0.50f, 0.14f, LocalizedText("Perichondrium", "Perixondriy", "Надхрящница"), "Perichondrium", LocalizedText("Fibrous vascular sheath supplying nutrients by diffusion.", "Diffuziya orqali oziqlantiruvchi tolali qobiq.", "Волокнистая сосудистая оболочка, питающая хрящ диффузно.")),
                AnnotationPin("ca_2", 2, 0.34f, 0.28f, LocalizedText("Chondroblast", "Xondroblast", "Хондробласт"), "Chondroblastus", LocalizedText("Flattened chondrogenic cell driving appositional growth.", "Appozitsion oʻsishni taʼminlovchi yassi yosh hujayra.", "Уплощённая клетка аппозиционного роста.")),
                AnnotationPin("ca_3", 3, 0.45f, 0.50f, LocalizedText("Isogenous Group", "Izogen guruh", "Изогенная группа"), "Gruppus isogenicus", LocalizedText("Paired/clustered chondrocytes sharing a territory.", "Umumiy hududda joylashgan juft xondrotsitlar klasteri.", "Кластер дочерних хондроцитов в общей лакуне.")),
                AnnotationPin("ca_4", 4, 0.65f, 0.60f, LocalizedText("Territorial Matrix", "Hududiy matritsa", "Территориальный матрикс"), "Matrix territorialis", LocalizedText("Darkly basophilic proteoglycan-rich rim around lacunae.", "Lakuna atrofidagi toʻq bazofil proteoglikan halqasi.", "Темно-базофильный ободок вокруг лакун.")),
                AnnotationPin("ca_5", 5, 0.24f, 0.72f, LocalizedText("Interterritorial Matrix", "Hududlararo matritsa", "Межтерриториальный матрикс"), "Matrix interterritorialis", LocalizedText("Paler matrix separating isogenous clusters.", "Izogen guruhlarni ajratuvchi ochroq matritsa.", "Более светлый матрикс между изогенными группами."))
            )
        ),
        Specimen(
            id = "spec_blood",
            code = "SL-04",
            category = HistologyCategory.BLOOD,
            visualType = SpecimenVisualType.MICROGRAPH_BLOOD,
            isRenderedMicrograph = true,
            title = LocalizedText("Peripheral Blood Smear", "Periferik qon surtmasi", "Мазок периферической крови"),
            latinClassification = "Sanguis periphericus",
            stain = LocalizedText("Wright–Giemsa", "Rayt–Gimza", "Окраска по Райту–Гимзе"),
            baseMagnification = "1000×",
            fieldWidthMicrometers = 85f,
            sourceAttribution = LocalizedText("HistoLab illustrative Wright–Giemsa rendering (sample asset).", "HistoLab namunaviy Rayt–Gimza tasviri (namuna).", "Иллюстративный рендер по Райту–Гимзе HistoLab (образец)."),
            description = LocalizedText(
                "Abundant anucleate biconcave erythrocytes with central pallor alongside neutrophils, lymphocytes, and platelet fragments.",
                "Markaziy oqarishli yadrosiz eritrotsitlar, neytrofillar, limfotsitlar va trombotsitlar.",
                "Многочисленные безъядерные двояковогнутые эритроциты со светлым центром, нейтрофилы, лимфоциты и тромбоциты."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin("bl_1", 1, 0.26f, 0.34f, LocalizedText("Erythrocyte (RBC)", "Eritrotsit", "Эритроцит"), "Erythrocytus", LocalizedText("Anucleate ~7.5 µm biconcave disc carrying hemoglobin.", "Gemoglobin tashuvchi yadrosiz ~7.5 mkm disk.", "Безъядерный двояковогнутый диск ~7.5 мкм.")),
                AnnotationPin("bl_2", 2, 0.56f, 0.42f, LocalizedText("Segmented Neutrophil", "Segmentyadroli neytrofil", "Сегментоядерный нейтрофил"), "Neutrophilocytus", LocalizedText("Most abundant leukocyte with 3–5 nuclear lobes.", "3–5 boʻlakli yadroga ega eng koʻp leykotsit.", "Самый многочисленный лейкоцит с 3–5 долями ядра.")),
                AnnotationPin("bl_3", 3, 0.74f, 0.68f, LocalizedText("Small Lymphocyte", "Kichik limfotsit", "Малый лимфоцит"), "Lymphocytus parvus", LocalizedText("Dense round nucleus occupying most of the cell.", "Hujayraning katta qismini egallagan zich yadro.", "Плотное круглое ядро с узким ободком цитоплазмы.")),
                AnnotationPin("bl_4", 4, 0.36f, 0.72f, LocalizedText("Platelets (Thrombocytes)", "Trombotsitlar", "Тромбоциты"), "Thrombocyti", LocalizedText("Small purple cytoplasmic fragments for hemostasis.", "Qon ivishida qatnashuvchi kichik boʻlakchalar.", "Мелкие безъядерные фрагменты мегакариоцитов."))
            )
        ),
        Specimen(
            id = "spec_cardiac",
            code = "SL-05",
            category = HistologyCategory.MUSCLE,
            visualType = SpecimenVisualType.MICROGRAPH_CARDIAC,
            isRenderedMicrograph = true,
            title = LocalizedText("Cardiac Muscle (Myocardium)", "Yurak muskuli (miokard)", "Сердечная мышца (миокард)"),
            latinClassification = "Textus muscularis cardiacus",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)", "Гематоксилин и эозин (Г&Э)"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 220f,
            sourceAttribution = LocalizedText("HistoLab illustrative H&E rendering (sample asset).", "HistoLab namunaviy G&E tasviri (namuna).", "Иллюстративный рендер Г&Э HistoLab (образец)."),
            description = LocalizedText(
                "Branching striated cardiomyocytes with single central oval nuclei joined end-to-end by dark intercalated discs.",
                "Bitta markaziy oval yadroli tarmoqlanuvchi targʻil kardiomiotsitlar va kiritma disklar.",
                "Ветвящиеся поперечнополосатые кардиомиоциты с центральным ядром и тёмными вставочными дисками."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin("cm_1", 1, 0.42f, 0.44f, LocalizedText("Intercalated Disc", "Kiritma disk", "Вставочный диск"), "Discus intercalaris", LocalizedText("Step-like junction containing desmosomes, fasciae adherentes, and gap junctions.", "Desmosoma va tirqishli birikmalarga ega pogʻonasimon chegara.", "Ступенчатый контакт с десмосомами и щелевыми контактами.")),
                AnnotationPin("cm_2", 2, 0.60f, 0.30f, LocalizedText("Central Oval Nucleus", "Markaziy oval yadro", "Центральное овальное ядро"), "Nucleus centralis", LocalizedText("Single euchromatic nucleus surrounded by perinuclear halo.", "Perinuklear halqa bilan oʻralgan bitta yadro.", "Одиночное ядро в центре волокна.")),
                AnnotationPin("cm_3", 3, 0.28f, 0.60f, LocalizedText("Cross-Striations", "Koʻndalang targʻillik", "Поперечная исчерченность"), "Striae transversae", LocalizedText("Alternating A and I bands reflecting sarcomere alignment.", "Sarkomer tartibini aks ettiruvchi A va I chiziqlar.", "Чередование дисков A и I саркомеров.")),
                AnnotationPin("cm_4", 4, 0.72f, 0.72f, LocalizedText("Branching Fiber Junction", "Tolalar tarmoqlanishi", "Ветвление волокон"), "Anastomosis", LocalizedText("Anastomosing branches forming a functional syncytium.", "Funksional sinsitiy hosil qiluvchi tarmoqlar.", "Анастомозы, формирующие функциональный синцитий."))
            )
        ),
        Specimen(
            id = "spec_nervous",
            code = "SL-06",
            category = HistologyCategory.NERVOUS,
            visualType = SpecimenVisualType.SCHEMATIC_NERVOUS,
            isRenderedMicrograph = false,
            title = LocalizedText("Multipolar Motor Neuron", "Koʻp qutbli harakat neyroni", "Мультиполярный мотонейрон"),
            latinClassification = "Neuron multipolare",
            stain = LocalizedText("Nissl / H&E Schematic", "Nissl / G&E sxemasi", "Схема Ниссля / Г&Э"),
            baseMagnification = "400×",
            fieldWidthMicrometers = 180f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Stellate neuron featuring an 'owl-eye' nucleus, basophilic Nissl bodies, radiating dendrites, and a myelinated axon.",
                "'Boyqush koʻzi' yadroli, Nissl tanachalari, dendritlar va miyelinli aksonga ega yulduzsimon neyron.",
                "Звёздчатый нейрон с ядром типа «совиного глаза», тельцами Ниссля, дендритами и миелинизированным аксоном."
            ),
            difficulty = Difficulty.ADVANCED,
            annotations = listOf(
                AnnotationPin("nr_1", 1, 0.36f, 0.44f, LocalizedText("Owl-Eye Nucleus & Nucleolus", "Yirik yadro va yadrocha", "Ядро «совиный глаз» и ядрышко"), "Nucleus et nucleolus", LocalizedText("Pale euchromatic nucleus with prominent dark nucleolus.", "Yirik yadrochali och euxromatik yadro.", "Светлое эухроматическое ядро с крупным ядрышком.")),
                AnnotationPin("nr_2", 2, 0.28f, 0.56f, LocalizedText("Nissl Bodies (rER)", "Nissl tanachalari", "Тельца Ниссля"), "Corpora chromatophilica", LocalizedText("Basophilic rough ER clumps for protein synthesis.", "Oqsil sintezi uchun donador endoplazmatik toʻr toʻplamlari.", "Базофильные скопления гранулярной ЭПС.")),
                AnnotationPin("nr_3", 3, 0.14f, 0.26f, LocalizedText("Dendrites", "Dendritlar", "Дендриты"), "Dendrita", LocalizedText("Tapering receptive processes receiving synaptic inputs.", "Signal qabul qiluvchi shoxlangan oʻsimtalar.", "Ветвящиеся отростки, принимающие синапсы.")),
                AnnotationPin("nr_4", 4, 0.74f, 0.65f, LocalizedText("Node of Ranvier", "Ranvye boʻgʻini", "Перехват Ранвье"), "Nodus neurofibrae", LocalizedText("Myelin gap enabling saltatory impulse conduction.", "Sakrovchi oʻtkazishni taʼminlovchi boʻgʻin.", "Участок без миелина для сальтаторного проведения.")),
                AnnotationPin("nr_5", 5, 0.84f, 0.22f, LocalizedText("Neuroglia Nuclei", "Neyrogliya yadrolari", "Ядра нейроглии"), "Gliocyti", LocalizedText("Supporting glial cells embedded inside neuropil.", "Neyropildagi tayanch gliya hujayralari.", "Опорные глиальные клетки в нейропиле."))
            )
        ),
        Specimen(
            id = "spec_artery",
            code = "SL-07",
            category = HistologyCategory.CARDIOVASCULAR,
            visualType = SpecimenVisualType.SCHEMATIC_ARTERY,
            isRenderedMicrograph = false,
            title = LocalizedText("Muscular Artery", "Mushak tipidagi arteriya", "Артерия мышечного типа"),
            latinClassification = "Arteria muscularis",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 780f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Three concentric tunics surrounding a round lumen with scalloped internal elastic lamina and thick smooth-muscle media.",
                "Dumaloq boʻshliq, toʻlqinsimon ichki elastik tasma va qalin mushak qavatli uch qatlamli devor.",
                "Три концентрические оболочки вокруг круглого просвета с волнистой внутренней эластической мембраной."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin("ar_1", 1, 0.50f, 0.44f, LocalizedText("Lumen & Endothelium", "Boʻshliq va endoteliy", "Просвет и эндотелий"), "Tunica intima", LocalizedText("Simple squamous endothelium lining the vessel lumen.", "Tomir boʻshligʻini qoplovchi bir qavatli yassi endoteliy.", "Однослойный плоский эндотелий внутренней оболочки.")),
                AnnotationPin("ar_2", 2, 0.34f, 0.50f, LocalizedText("Internal Elastic Lamina", "Ichki elastik membrana", "Внутренняя эластическая мембрана"), "Membrana elastica interna", LocalizedText("Prominent scalloped elastic band separating intima and media.", "Intima va mediani ajratuvchi toʻlqinsimon elastik tasma.", "Волнистая полоса между интимой и медией.")),
                AnnotationPin("ar_3", 3, 0.24f, 0.32f, LocalizedText("Tunica Media", "Tunica media", "Средняя оболочка"), "Tunica media", LocalizedText("Thick concentric smooth muscle layers controlling vessel diameter.", "Tomir kengligini boshqaruvchi qalin silliq mushak qatlami.", "Толстый слой гладкомышечных клеток, регулирующий тонус.")),
                AnnotationPin("ar_4", 4, 0.87f, 0.36f, LocalizedText("Vasa Vasorum", "Tomirlar tomiri", "Сосуды сосудов"), "Vasa vasorum", LocalizedText("Small nutrient vessels inside tunica adventitia.", "Tashqi qavatdagi oziqlantiruvchi mayda tomirlar.", "Питающие сосуды в адвентиции."))
            )
        ),
        Specimen(
            id = "spec_intestine",
            code = "SL-08",
            category = HistologyCategory.DIGESTIVE,
            visualType = SpecimenVisualType.SCHEMATIC_INTESTINE,
            isRenderedMicrograph = false,
            title = LocalizedText("Small Intestine (Villi & Crypts)", "Ingichka ichak (vorsinkalar va kriptalar)", "Тонкая кишка (ворсинки и крипты)"),
            latinClassification = "Intestinum tenue",
            stain = LocalizedText("H&E Schematic", "G&E sxemasi", "Схема Г&Э"),
            baseMagnification = "100×",
            fieldWidthMicrometers = 850f,
            sourceAttribution = LocalizedText("HistoLab vector scientific schematic (sample asset).", "HistoLab ilmiy vektor sxemasi (namuna).", "Научная векторная схема HistoLab (образец)."),
            description = LocalizedText(
                "Finger-like villi with central lacteals, crypts of Lieberkühn with Paneth cells, muscularis mucosae, and vascular submucosa.",
                "Markaziy limfa kapillyarli vorsinkalar, Liberyukun kriptalari, mushak plastinkasi va shilliq osti qavati.",
                "Пальцевидные ворсинки с млечными сосудами, крипты Либеркюна с клетками Панета, мышечная пластинка и подслизистая основа."
            ),
            difficulty = Difficulty.ADVANCED,
            annotations = listOf(
                AnnotationPin("in_1", 1, 0.35f, 0.36f, LocalizedText("Central Lacteal", "Markaziy limfa kapillyari", "Центральный млечный сосуд"), "Vas lymphaticum centrale", LocalizedText("Blind-ended lymphatic vessel absorbing chylomicrons.", "Xilomikronlarni soʻruvchi limfa kapillyari.", "Слепо начинающийся лимфососуд для всасывания жиров.")),
                AnnotationPin("in_2", 2, 0.18f, 0.24f, LocalizedText("Intestinal Villus", "Ichak vorsinkasi", "Кишечная ворсинка"), "Villus intestinalis", LocalizedText("Finger-like mucosal projection expanding absorptive surface.", "Soʻrilish yuzasini kengaytiruvchi barmoqsimon oʻsimta.", "Вырост слизистой оболочки, увеличивающий всасывание.")),
                AnnotationPin("in_3", 3, 0.50f, 0.62f, LocalizedText("Crypt of Lieberkühn", "Liberyukun kriptasi", "Крипта Либеркюна"), "Glandula intestinalis", LocalizedText("Tubular gland containing stem and Paneth cells.", "Oʻzak va Panet hujayralariga ega naychasimon bez.", "Трубчатая железа со стволовыми и клетками Панета.")),
                AnnotationPin("in_4", 4, 0.50f, 0.77f, LocalizedText("Muscularis Mucosae", "Shilliq mushak plastinkasi", "Мышечная пластинка слизистой"), "Lamina muscularis mucosae", LocalizedText("Thin smooth muscle boundary between mucosa and submucosa.", "Shilliq va shilliq ostini ajratuvchi yupqa mushak qatlami.", "Тонкий слой гладких мышц на границе слизистой.")),
                AnnotationPin("in_5", 5, 0.24f, 0.90f, LocalizedText("Submucosal Vessels", "Shilliq osti tomirlari", "Сосуды подслизистой"), "Tela submucosa", LocalizedText("Dense irregular connective tissue carrying vessels and plexus.", "Tomirlar va chigallarni saqlovchi qavat.", "Соединительная ткань с сосудами и сплетением Мейснера."))
            )
        )
    )

    val specimens: List<Specimen> = coreSpecimens + SpecimenCatalogExtended.extraSpecimens

    fun findById(id: String): Specimen = specimens.find { it.id == id } ?: specimens.first()

    fun findByCategory(category: HistologyCategory): Specimen =
        specimens.find { it.category == category } ?: specimens.first()
}
