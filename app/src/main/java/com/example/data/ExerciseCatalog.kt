package com.example.data

import com.example.model.CompareExercise
import com.example.model.Difficulty
import com.example.model.IdentifyExercise
import com.example.model.LabelExercise
import com.example.model.LabelTarget
import com.example.model.LocalizedText
import com.example.model.MatchPairItem
import com.example.model.ScavengerClue

data class SlidePinChallenge(
    val id: String,
    val specimenId: String,
    val targetPinId: String,
    val prompt: LocalizedText,
    val explanation: LocalizedText
)

object ExerciseCatalog {

    val identifyExercises: List<IdentifyExercise> = listOf(
        // Beginner
        IdentifyExercise(
            id = "id_ep",
            specimenId = "spec_epithelium",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Observe the single row of tall cells, pale mucus-filled oval cells, and apical fringe bordering a free lumen.",
                "Erkin boʻshliq chegarasidagi bitta qator baland hujayralar, och shilimshiq hujayralar va apikal hoshiyani kuzating.",
                "Обратите внимание на один ряд высоких клеток, светлые слизистые клетки и апикальную каёмку у свободного просвета."
            ),
            options = listOf(
                LocalizedText("Simple Columnar Epithelium", "Bir qavatli ustunsimon epiteliy", "Однослойный цилиндрический эпителий"),
                LocalizedText("Stratified Squamous Epithelium", "Koʻp qavatli yassi epiteliy", "Многослойный плоский эпителий"),
                LocalizedText("Hyaline Cartilage", "Gialin togʻay", "Гиалиновый хрящ"),
                LocalizedText("Smooth Muscle Tissue", "Silliq muskul toʻqimasi", "Гладкая мышечная ткань")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Aligned basal oval nuclei, goblet cells, and an apical microvillous brush border are classic hallmarks of simple columnar absorptive epithelium.",
                "Bir tekis bazal oval yadrolar, qadahsimon hujayralar va apikal mikrovorsinkali hoshiya bir qavatli ustunsimon epiteliyning klassik belgilaridir.",
                "Выровненные базальные овальные ядра, бокаловидные клетки и щёточная каёмка характерны для однослойного цилиндрического эпителия."
            ),
            hint = LocalizedText(
                "Count the nuclear rows and look for pale unicellular mucin glands.",
                "Yadro qatorlari sonini sanang va och mutsin hujayralarini izlang.",
                "Посчитайте ряды ядер и найдите светлые одноклеточные слизистые железы."
            )
        ),
        IdentifyExercise(
            id = "id_blood",
            specimenId = "spec_blood",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Note abundant uniform pink circular discs lacking nuclei alongside rare purple multi-lobed and round leukocytes.",
                "Yadrosiz pushti dumaloq disklar hamda kam sonli binafsha boʻlakli va yumaloq leykotsitlarga eʼtibor bering.",
                "Обратите внимание на обилие розовых безъядерных дисков и редкие фиолетовые сегментированные и круглые лейкоциты."
            ),
            options = listOf(
                LocalizedText("Loose Connective Tissue", "Gʻovak biriktiruvchi toʻqima", "Рыхлая соединительная ткань"),
                LocalizedText("Peripheral Blood Smear", "Periferik qon surtmasi", "Мазок периферической крови"),
                LocalizedText("Compact Bone (Osteon)", "Zich suyak (osteon)", "Компактная кость (остеон)"),
                LocalizedText("Adipose Tissue", "Yogʻ toʻqimasi", "Жировая ткань")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Anucleate biconcave erythrocytes with central pallor, segmented neutrophils, small lymphocytes, and platelets clearly indicate peripheral blood.",
                "Markaziy oqarishli yadrosiz eritrotsitlar, segmentyadroli neytrofil, limfotsit va trombotsitlar periferik qon surtmasini aniq koʻrsatadi.",
                "Безъядерные двояковогнутые эритроциты, сегментоядерные нейтрофилы, лимфоциты и тромбоциты определяют мазок крови."
            ),
            hint = LocalizedText(
                "Most cells lack nuclei and show central pallor on Wright–Giemsa stain.",
                "Aksariyat hujayralarda yadro yoʻq va markazi oqargan.",
                "Большинство клеток без ядер и имеют светлый центр при окраске по Райту–Гимзе."
            )
        ),
        IdentifyExercise(
            id = "id_ct",
            specimenId = "spec_connective",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Identify the tissue dominated by loose ground substance, thick wavy collagen bundles, thin elastic threads, and spindle cells.",
                "Moʻl asosiy modda, qalin toʻlqinsimon kollagen tutamlari, ingichka elastik tolalar va urchuqsimon hujayralar ustun boʻlgan toʻqimani aniqlang.",
                "Определите ткань с обилием основного вещества, извитыми пучками коллагена, тонкими эластическими нитями и фибробластами."
            ),
            options = listOf(
                LocalizedText("Dense Regular Tendon", "Zich tartibli pay toʻqimasi", "Плотная оформленная ткань сухожилия"),
                LocalizedText("Skeletal Muscle", "Skelet muskuli", "Скелетная мышца"),
                LocalizedText("Loose Areolar Connective Tissue", "Gʻovak tolali biriktiruvchi toʻqima", "Рыхлая волокнистая соединительная ткань"),
                LocalizedText("Transitional Epithelium", "Oʻtuvchi epiteliy", "Переходный эпителий")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Unlike tightly packed tendon fibers, loose areolar connective tissue displays abundant open ground substance with diverse fiber types and fibroblasts.",
                "Zich joylashgan pay tolalaridan farqli ravishda, gʻovak biriktiruvchi toʻqima och asosiy modda va turli tolalar hamda fibroblastlarga boy.",
                "В отличие от сухожилия, рыхлая соединительная ткань содержит много основного вещества, разные волокна и разнообразные клетки."
            ),
            hint = LocalizedText(
                "Fibers run irregularly in multiple directions with abundant empty-appearing space.",
                "Tolalar tartibsiz yoʻnalgan va oralarida koʻp boʻsh asosiy modda bor.",
                "Волокна идут в разных направлениях среди большого объёма основного вещества."
            )
        ),
        IdentifyExercise(
            id = "id_skeletal",
            specimenId = "spec_skeletal_muscle",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Parallel unbranched cylinders show prominent cross-striations and flattened nuclei pushed directly beneath the plasma membrane.",
                "Parallel tarmoqlanmagan silindrsimon tolalarda aniq koʻndalang targʻillik va sarkolemma ostiga siqilgan yassi yadrolar koʻrinadi.",
                "Параллельные неветвящиеся волокна имеют чёткую исчерченность и уплощённые ядра прямо под сарколеммой."
            ),
            options = listOf(
                LocalizedText("Skeletal Muscle", "Skelet muskuli", "Скелетная мышца"),
                LocalizedText("Cardiac Muscle", "Yurak muskuli", "Сердечная мышца"),
                LocalizedText("Smooth Muscle", "Silliq muskul", "Гладкая мышца"),
                LocalizedText("Elastic Cartilage", "Elastik togʻay", "Эластический хрящ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Peripheral subsarcolemmal nuclei inside unbranched multinucleated striated fibers distinguish skeletal muscle from cardiac and smooth muscle.",
                "Tarmoqlanmagan koʻp yadroli targʻil tolalardagi periferik yadrolar skelet muskulini yurak va silliq muskuldan ajratadi.",
                "Периферические ядра под сарколеммой в неветвящихся многоядерных волокнах отличают скелетную мышцу."
            ),
            hint = LocalizedText(
                "Look at whether nuclei sit at the center or pressed against the fiber edge.",
                "Yadrolar tola markazida yoki chetida joylashganligiga eʼtibor bering.",
                "Обратите внимание, находятся ли ядра в центре или у края волокна."
            )
        ),
        IdentifyExercise(
            id = "id_skin",
            specimenId = "spec_skin",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Identify the multilayered barrier featuring a thick anucleate surface layer, dark granular band, dermal papillae, and coiled glands.",
                "Qalin yadrosiz yuza qavat, toʻq donador qavat, derma soʻrgʻichlari va oʻralgan bezlarga ega koʻp qavatli toʻsiqni aniqlang.",
                "Определите многослойный покров с толстым безъядерным поверхностным слоем, зернистым слоем, сосочками дермы и потовыми железами."
            ),
            options = listOf(
                LocalizedText("Esophageal Mucosa", "Qiziloʻngach shilliq qavati", "Слизистая пищевода"),
                LocalizedText("Thick Skin", "Qalin teri", "Толстая кожа"),
                LocalizedText("Bronchial Wall", "Bronx devori", "Стенка бронха"),
                LocalizedText("Renal Cortex", "Buyrak poʻstlogʻi", "Кора почки")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A thick keratinized stratum corneum overlying stratum granulosum and eccrine glands identifies thick (glabrous) skin such as palm or sole.",
                "Qalin muguz qavat, donador qavat va ekkrin ter bezlari kaft yoki tovonning qalin terisiga xos.",
                "Толстый ороговевающий роговой слой над зернистым слоем и эккриновые потовые железы типичны для толстой кожи."
            ),
            hint = LocalizedText(
                "Notice the absence of hair follicles and the enormous pink surface layer.",
                "Soch follikulalari yoʻqligiga va qalin pushti muguz qavatga qarang.",
                "Обратите внимание на отсутствие волосяных фолликулов и мощный роговой слой."
            )
        ),
        // Intermediate
        IdentifyExercise(
            id = "id_cart",
            specimenId = "spec_cartilage",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Notice the smooth glassy basophilic matrix, paired cells inside clear lacunae, and pink fibrous sheath along the edge.",
                "Silliq shishasimon bazofil matritsa, shaffof lakunalardagi juft hujayralar va chetdagi pushti tolali qobiqni kuzating.",
                "Обратите внимание на гладкий стекловидный базофильный матрикс, парные клетки в лакунах и розовую надхрящницу по краю."
            ),
            options = listOf(
                LocalizedText("Elastic Cartilage", "Elastik togʻay", "Эластический хрящ"),
                LocalizedText("Fibrocartilage", "Tolali togʻay", "Волокнистый хрящ"),
                LocalizedText("Hyaline Cartilage", "Gialin togʻay", "Гиалиновый хрящ"),
                LocalizedText("Spongy (Trabecular) Bone", "Gʻovak suyak", "Губчатая кость")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Hyaline cartilage exhibits a homogeneous glassy matrix (type II collagen masked by proteoglycans), isogenous groups in lacunae, and a fibrous perichondrium.",
                "Gialin togʻay bir jinsli shishasimon matritsa, lakunalardagi izogen guruhlar va tolali perixondriy bilan xarakterlanadi.",
                "Гиалиновый хрящ имеет однородный стекловидный матрикс, изогенные группы в лакунах и надхрящницу."
            ),
            hint = LocalizedText(
                "Look for clusters of 2–4 chondrocytes sharing a basophilic territorial rim.",
                "Toʻq bazofil halqa ichidagi 2–4 ta xondrotsit klasterlarini izlang.",
                "Ищите группы из 2–4 хондроцитов в общем базофильном территориальном матриксе."
            )
        ),
        IdentifyExercise(
            id = "id_cardiac",
            specimenId = "spec_cardiac",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Observe striated branching fibers bearing single central oval nuclei and sharp transverse dark step-like junctions.",
                "Bitta markaziy oval yadroli tarmoqlanuvchi targʻil tolalar va keskin koʻndalang toʻq pogʻonasimon birikmalarni kuzating.",
                "Наблюдайте ветвящиеся исчерченные волокна с одним центральным ядром и тёмными ступенчатыми контактами."
            ),
            options = listOf(
                LocalizedText("Skeletal Muscle", "Skelet muskuli", "Скелетная мышца"),
                LocalizedText("Cardiac Muscle", "Yurak muskuli", "Сердечная мышца"),
                LocalizedText("Smooth Muscle", "Silliq muskul", "Гладкая мышца"),
                LocalizedText("Dense Connective Tissue", "Zich biriktiruvchi toʻqima", "Плотная соединительная ткань")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Only cardiac muscle combines cross-striations, branching anastomoses, central single nuclei, and intercalated discs.",
                "Faqat yurak muskulida koʻndalang targʻillik, tarmoqlanish, bitta markaziy yadro va kiritma disklar birgalikda uchraydi.",
                "Только сердечная мышца сочетает исчерченность, ветвление, центральные ядра и вставочные диски."
            ),
            hint = LocalizedText(
                "Search for transverse dark stair-step lines joining two fibers end-to-end.",
                "Ikki tolani birlashtiruvchi pogʻonasimon toʻq chiziqlarni toping.",
                "Найдите тёмные поперечные ступенчатые линии между соседними клетками."
            )
        ),
        IdentifyExercise(
            id = "id_artery",
            specimenId = "spec_artery",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Examine the thick concentric wall featuring a scalloped inner elastic band, abundant smooth muscle, and outer fibrous sheath.",
                "Toʻlqinsimon ichki elastik tasma, qalin silliq mushak qatlami va tashqi tolali qobiqli konsentrik devorni tahlil qiling.",
                "Изучите толстую концентрическую стенку с волнистой внутренней эластической мембраной, мощной медией и адвентицией."
            ),
            options = listOf(
                LocalizedText("Large Vein", "Yirik vena", "Крупная вена"),
                LocalizedText("Lymphatic Capillary", "Limfa kapillyari", "Лимфатический капилляр"),
                LocalizedText("Muscular Artery", "Mushak tipidagi arteriya", "Артерия мышечного типа"),
                LocalizedText("Peripheral Nerve Trunk", "Periferik nerv poyasi", "Периферический нервный ствол")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "A circular lumen, prominent wavy internal elastic lamina, and thick smooth-muscle tunica media identify a muscular (distributing) artery.",
                "Dumaloq boʻshliq, yaqqol toʻlqinsimon ichki elastik membrana va qalin tunica media mushak tipidagi arteriyani bildiradi.",
                "Круглый просвет, выраженная внутренняя эластическая мембрана и толстая мышечная медиа типичны для артерии мышечного типа."
            ),
            hint = LocalizedText(
                "Compare wall thickness to lumen diameter: arteries keep a thick round profile.",
                "Devor qalinligini boʻshliq diametriga qiyoslang: arteriyalar dumaloq shaklda qoladi.",
                "Сравните толщину стенки с просветом: артерии сохраняют круглую форму."
            )
        ),
        IdentifyExercise(
            id = "id_bone_osteon",
            specimenId = "spec_bone_osteon",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Concentric mineralized rings surround a central vascular canal and radiate fine spider-like lacunae bounded by a cement line.",
                "Konsentrik minerallashgan halqalar markaziy tomirli kanalni oʻraydi va sement chizigʻi bilan chegaralangan.",
                "Концентрические обызвествлённые кольца окружают центральный канал с остеоцитами в лакунах и линией цементации."
            ),
            options = listOf(
                LocalizedText("Compact Bone (Osteon)", "Zich suyak (osteon)", "Компактная кость (остеон)"),
                LocalizedText("Hyaline Cartilage", "Gialin togʻay", "Гиалиновый хрящ"),
                LocalizedText("Muscular Artery", "Mushak tipidagi arteriya", "Артерия мышечного типа"),
                LocalizedText("Hepatic Lobule", "Jigar boʻlakchasi", "Печёночная долька")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The Haversian canal, concentric lamellae, osteocytes in lacunae with canaliculi, and outer cement line define compact bone osteons.",
                "Gavers kanali, konsentrik plastinkalar, kanalchalarga ega lakunalardagi osteotsitlar va sement chizigʻi osteonni belgilaydi.",
                "Гаверсов канал, концентрические пластинки, лакуны с остеоцитами и линия цементации образуют остеон компактной кости."
            ),
            hint = LocalizedText(
                "Look for radiating canaliculi connecting dark almond-shaped cells to the center.",
                "Markazga yoʻnalgan nozik kanalchalari boʻlgan bodomsimon hujayralarga qarang.",
                "Ищите радиальные канальцы, соединяющие тёмные лакуны с центральным каналом."
            )
        ),
        // Advanced
        IdentifyExercise(
            id = "id_nervous",
            specimenId = "spec_nervous",
            difficulty = Difficulty.ADVANCED,
            prompt = LocalizedText(
                "Look for the stellate cell body with basophilic cytoplasmic clumps, an 'owl-eye' nucleus, and a segmented lipid-insulated process.",
                "Bazofil sitoplazmatik toʻplamlarga, 'boyqush koʻzi' yadrosiga va segmentlangan lipidli oʻsimtaga ega yulduzsimon hujayrani kuzating.",
                "Найдите звёздчатое тело клетки с базофильными глыбками, ядром «совиного глаза» и сегментированным миелинизированным отростком."
            ),
            options = listOf(
                LocalizedText("Multipolar Motor Neuron", "Koʻp qutbli harakat neyroni", "Мультиполярный мотонейрон"),
                LocalizedText("Osteocyte in Lacuna", "Lakuna ichidagi osteotsit", "Остеоцит в лакуне"),
                LocalizedText("Macrophage", "Makrofag", "Макрофаг"),
                LocalizedText("Purkinje Fiber", "Purkinye tolasi", "Волокно Пуркинье")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Large euchromatic nucleus with prominent nucleolus, Nissl bodies (rER), multiple dendrites, and a myelinated axon with nodes of Ranvier define a multipolar neuron.",
                "Yirik yadrochali och yadro, Nissl tanachalari, koʻp dendritlar va Ranvye boʻgʻinli miyelinli akson koʻp qutbli neyronni belgilaydi.",
                "Крупное эухроматическое ядро, тельца Ниссля, дендриты и миелиновый аксон с перехватами Ранвье характерны для мотонейрона."
            ),
            hint = LocalizedText(
                "Spot the single prominent dark nucleolus inside a pale round nucleus.",
                "Och yumaloq yadro ichidagi bitta yirik toʻq yadrochaga eʼtibor bering.",
                "Найдите одно крупное тёмное ядрышко внутри светлого круглого ядра."
            )
        ),
        IdentifyExercise(
            id = "id_intestine",
            specimenId = "spec_intestine",
            difficulty = Difficulty.ADVANCED,
            prompt = LocalizedText(
                "Evaluate the finger-like mucosal projections containing central lymphatic channels above tubular glands and muscularis mucosae.",
                "Markaziy limfa kapillyariga ega barmoqsimon shilliq oʻsimtalar, naychasimon bezlar va mushak plastinkasini baholang.",
                "Оцените пальцевидные выросты слизистой с центральными млечными сосудами над трубчатыми железами и мышечной пластинкой."
            ),
            options = listOf(
                LocalizedText("Esophageal Mucosa", "Qiziloʻngach shilliq qavati", "Слизистая пищевода"),
                LocalizedText("Gastric Fundus", "Oshqozon tubi", "Дно желудка"),
                LocalizedText("Small Intestine Mucosa", "Ingichka ichak shilliq qavati", "Слизистая тонкой кишки"),
                LocalizedText("Tracheal Mucosa", "Traxeya shilliq qavati", "Слизистая трахеи")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Villi containing central lacteals combined with crypts of Lieberkühn and goblet-cell-rich epithelium uniquely characterize the small intestine.",
                "Markaziy limfa kapillyarli vorsinkalar, Liberyukun kriptalari va qadahsimon hujayrali epiteliy ingichka ichakka xosdir.",
                "Ворсинки с млечными сосудами в сочетании с криптами Либеркюна однозначно указывают на тонкую кишку."
            ),
            hint = LocalizedText(
                "Colon has crypts without villi; only one segment features finger-like villi.",
                "Yoʻgʻon ichakda vorsinkalar yoʻq; barmoqsimon oʻsimtalar faqat bitta qismda uchraydi.",
                "В толстой кишке нет ворсинок; пальцевидные выросты имеются только в тонкой кишке."
            )
        ),
        // University Exam
        IdentifyExercise(
            id = "id_liver",
            specimenId = "spec_liver",
            difficulty = Difficulty.UNIVERSITY_EXAM,
            prompt = LocalizedText(
                "Hexagonal units feature radiating eosinophilic cell cords converging on a single thin-walled vessel, with triads at peripheral corners.",
                "Oltiburchak birliklarda markaziy yupqa devorli tomirga yoʻnalgan eozinofil hujayra ustunlari va burchaklarda triadalar bor.",
                "Шестиугольные дольки содержат радиальные балки клеток к центральной вене и триады по периферическим углам."
            ),
            options = listOf(
                LocalizedText("Pancreatic Lobule", "Oshqozon osti bezi boʻlakchasi", "Долька поджелудочной железы"),
                LocalizedText("Hepatic Lobule", "Jigar boʻlakchasi", "Печёночная долька"),
                LocalizedText("Lymph Node Cortex", "Limfa tuguni poʻstlogʻi", "Кора лимфоузла"),
                LocalizedText("Renal Medulla", "Buyrak magʻiz qavati", "Мозговое вещество почки")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Classic hexagonal hepatic lobules radiate hepatocyte cords around a central vein while portal triads (portal venule, hepatic arteriole, bile duct) occupy corners.",
                "Klassik oltiburchak jigar boʻlakchalarida gepatosit ustunlari markaziy vena atrofida joylashadi va burchaklarda portal triadalar turadi.",
                "Классические шестиугольные печёночные дольки с центральной веной и портальными триадами уникальны для печени."
            ),
            hint = LocalizedText(
                "Look at the corner bundle containing three distinct lumens: vein, artery, and duct.",
                "Burchakdagi uchta boʻshliqli (vena, arteriya, oʻt yoʻli) tuzilmaga qarang.",
                "Посмотрите на угловой пучок из трёх просветов: вены, артерии и протока."
            )
        ),
        IdentifyExercise(
            id = "id_lymph_node",
            specimenId = "spec_lymph_node",
            difficulty = Difficulty.UNIVERSITY_EXAM,
            prompt = LocalizedText(
                "Identify this encapsulated organ displaying a subcapsular sinus, pale spherical germinal centers, and an underlying T-cell paracortex.",
                "Subkapsulyar sinus, och sferik germinal markazlar va T-limfotsitli parakorteksga ega kapsulali aʼzoni aniqlang.",
                "Определите орган в капсуле с субкапсулярным синусом, светлыми центрами размножения и T-зоной паракортекса."
            ),
            options = listOf(
                LocalizedText("Thymus", "Timus", "Тимус"),
                LocalizedText("Spleen", "Taloq", "Селезёнка"),
                LocalizedText("Lymph Node", "Limfa tuguni", "Лимфатический узел"),
                LocalizedText("Thyroid Gland", "Qalqonsimon bez", "Щитовидная железа")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Only lymph nodes combine a subcapsular sinus directly beneath the capsule with cortical B-cell follicles containing germinal centers and a T-cell paracortex.",
                "Faqat limfa tugunida kapsula ostidagi sinus, koʻpayish markazli B-follikulalar va T-hujayrali parakorteks birgalikda uchraydi.",
                "Только лимфоузел сочетает субкапсулярный синус, корковые B-фолликулы и паракортекс."
            ),
            hint = LocalizedText(
                "Spleen lacks a subcapsular sinus; thymus contains Hassall corpuscles instead of germinal centers.",
                "Taloqda subkapsulyar sinus yoʻq; timusda Gassal tanachalari bor.",
                "В селезёнке нет субкапсулярного синуса, а в тимусе нет центров размножения."
            )
        )
    )

    val labelExercises: List<LabelExercise> = SpecimenCatalog.specimens.map { specimen ->
        val selectedPins = specimen.annotations.take(5)
        LabelExercise(
            id = "lbl_${specimen.id}",
            specimenId = specimen.id,
            title = specimen.title,
            instruction = LocalizedText(
                "Tap each numbered marker on the specimen and match it to the accurate histological structure.",
                "Preparatdagi har bir raqamli belgini bosing va mos gistologik tuzilmani tanlang.",
                "Нажмите на каждый пронумерованный маркер на препарате и выберите верную гистологическую структуру."
            ),
            targets = selectedPins.map { pin ->
                LabelTarget(
                    pinId = pin.id,
                    number = pin.number,
                    correctOption = pin.label,
                    latinTerm = pin.latinTerm
                )
            }
        )
    }

    val findFeatureTargets: List<SlidePinChallenge> = listOf(
        SlidePinChallenge(
            id = "ff_goblet",
            specimenId = "spec_epithelium",
            targetPinId = "ep_3",
            prompt = LocalizedText(
                "Locate the unicellular gland filled with pale mucin droplets (Goblet Cell).",
                "Och mutsin tomchilari bilan toʻlgan bir hujayrali bezni (qadahsimon hujayra) toping.",
                "Найдите одноклеточную железу, заполненную светлыми гранулами муцина (бокаловидная клетка)."
            ),
            explanation = LocalizedText(
                "Goblet cells appear pale and chalice-shaped between tall absorptive enterocytes.",
                "Qadahsimon hujayralar baland enterotsitlar orasida och va kosa shaklida koʻrinadi.",
                "Бокаловидные клетки выглядят светлыми и чашеобразными между энтероцитами."
            )
        ),
        SlidePinChallenge(
            id = "ff_disc",
            specimenId = "spec_cardiac",
            targetPinId = "cm_1",
            prompt = LocalizedText(
                "Tap the specialized step-like junction linking adjacent cardiomyocytes.",
                "Qoʻshni kardiomiotsitlarni bogʻlovchi pogʻonasimon birikmani bosing.",
                "Нажмите на специализированный ступенчатый контакт между кардиомиоцитами."
            ),
            explanation = LocalizedText(
                "Intercalated discs contain fasciae adherentes, desmosomes, and gap junctions.",
                "Kiritma disklar desmosomalar va tirqishli birikmalardan iborat.",
                "Вставочные диски содержат десмосомы и щелевые контакты."
            )
        ),
        SlidePinChallenge(
            id = "ff_ranvier",
            specimenId = "spec_nervous",
            targetPinId = "nr_4",
            prompt = LocalizedText(
                "Locate the bare axonal gap enabling saltatory impulse conduction.",
                "Sakrovchi impuls oʻtkazishni taʼminlovchi miyelinsiz oraliqni toping.",
                "Найдите безмиелиновый промежуток аксона для сальтаторного проведения."
            ),
            explanation = LocalizedText(
                "Nodes of Ranvier concentrate voltage-gated sodium channels between myelin sheaths.",
                "Ranvye boʻgʻinlarida kuchlanishga bogʻliq natriy kanallari toʻplangan.",
                "В перехватах Ранвье сосредоточены потенциалзависимые натриевые каналы."
            )
        ),
        SlidePinChallenge(
            id = "ff_iel",
            specimenId = "spec_artery",
            targetPinId = "ar_2",
            prompt = LocalizedText(
                "Tap the scalloped elastic boundary separating tunica intima from tunica media.",
                "Tunica intima va mediani ajratuvchi toʻlqinsimon elastik chegarani bosing.",
                "Нажмите на волнистую эластическую границу между интимой и медией."
            ),
            explanation = LocalizedText(
                "The internal elastic lamina is prominently wrinkled in muscular arteries.",
                "Ichki elastik membrana mushak tipidagi arteriyalarda yaqqol toʻlqinsimon koʻrinadi.",
                "Внутренняя эластическая мембрана хорошо выражена в артериях мышечного типа."
            )
        ),
        SlidePinChallenge(
            id = "ff_portal",
            specimenId = "spec_liver",
            targetPinId = "lv_3",
            prompt = LocalizedText(
                "Locate the corner bundle containing portal venule, hepatic arteriole, and bile ductule.",
                "Portal venula, arteriola va oʻt yoʻli joylashgan burchak tutamini toping.",
                "Найдите угловой комплекс из воротной венулы, печёночной артериолы и желчного протока."
            ),
            explanation = LocalizedText(
                "Portal triads mark the corners of the classical hexagonal hepatic lobule.",
                "Portal triadalar klassik oltiburchak jigar boʻlakchasi burchaklarida joylashadi.",
                "Портальные триады расположены по углам классической печёночной дольки."
            )
        ),
        SlidePinChallenge(
            id = "ff_bubble",
            specimenId = "spec_histotech",
            targetPinId = "ht_2",
            prompt = LocalizedText(
                "Identify the refractile dark-rimmed circular artifact trapped beneath the coverslip.",
                "Qoplama oyna ostida qolgan qora hoshiyali dumaloq artefaktni bosing.",
                "Укажите преломляющий круглый артефакт с тёмным ободком под покровным стеклом."
            ),
            explanation = LocalizedText(
                "Air bubbles are common mounting artifacts easily confused with lipid vacuoles or glands.",
                "Havo pufaklari lipid vakuolalari bilan adashtirilishi mumkin boʻlgan keng tarqalgan artefaktdir.",
                "Пузырьки воздуха — частый артефакт, который важно отличать от жировых вакуолей."
            )
        )
    )

    val identifyCellTargets: List<SlidePinChallenge> = listOf(
        SlidePinChallenge(
            id = "ic_neutrophil",
            specimenId = "spec_blood",
            targetPinId = "bl_2",
            prompt = LocalizedText(
                "Tap the multi-lobed phagocytic leukocyte defending against acute bacterial infection.",
                "Oʻtkir bakterial infeksiyaga qarshi kurashuvchi koʻp boʻlakli fagotsitar leykotsitni bosing.",
                "Нажмите на сегментоядерный фагоцитирующий лейкоцит, защищающий от бактерий."
            ),
            explanation = LocalizedText(
                "Segmented neutrophils have 3–5 nuclear lobes joined by thin chromatin strands.",
                "Segmentyadroli neytrofillarda ingichka xromatin bilan bogʻlangan 3–5 yadro boʻlagi boʻladi.",
                "Сегментоядерный нейтрофил имеет 3–5 долей ядра."
            )
        ),
        SlidePinChallenge(
            id = "ic_fibroblast",
            specimenId = "spec_connective",
            targetPinId = "ct_3",
            prompt = LocalizedText(
                "Select the resident spindle cell responsible for collagen and ground substance synthesis.",
                "Kollagen va asosiy moddani sintezlovchi urchuqsimon hujayrani bosing.",
                "Выберите веретеновидную клетку, синтезирующую коллаген и основное вещество."
            ),
            explanation = LocalizedText(
                "Fibroblasts are the most abundant structural cells in loose connective tissue.",
                "Fibroblastlar gʻovak biriktiruvchi toʻqimadagi eng koʻp tayanch hujayralardir.",
                "Фибробласты — основные структурные клетки рыхлой соединительной ткани."
            )
        ),
        SlidePinChallenge(
            id = "ic_osteocyte",
            specimenId = "spec_bone_osteon",
            targetPinId = "bo_3",
            prompt = LocalizedText(
                "Tap the mature bone cell resting inside a mineralized lacuna.",
                "Minerallashgan lakuna ichidagi yetuk suyak hujayrasini bosing.",
                "Нажмите на зрелую костную клетку внутри обызвествлённой лакуны."
            ),
            explanation = LocalizedText(
                "Osteocytes communicate through gap junctions inside radiating canaliculi.",
                "Osteotsitlar kanalchalar ichidagi tirqishli birikmalar orqali bogʻlanadi.",
                "Остеоциты сообщаются через щелевые контакты в костных канальцах."
            )
        ),
        SlidePinChallenge(
            id = "ic_pneumo2",
            specimenId = "spec_lung",
            targetPinId = "lg_4",
            prompt = LocalizedText(
                "Locate the cuboidal alveolar cell that synthesizes pulmonary surfactant.",
                "Oʻpka surfaktantini ishlab chiqaruvchi kubsimon alveola hujayrasini toping.",
                "Найдите кубическую альвеолярную клетку, синтезирующую сурфактант."
            ),
            explanation = LocalizedText(
                "Type II pneumocytes lower alveolar surface tension and serve as progenitors for Type I cells.",
                "II tur pnevmotsitlar sirt tarangligini pasaytiradi va I tur hujayralarga aylanadi.",
                "Пневмоциты II типа снижают поверхностное натяжение и восстанавливают эпителий."
            )
        ),
        SlidePinChallenge(
            id = "ic_chondroblast",
            specimenId = "spec_cartilage",
            targetPinId = "ca_2",
            prompt = LocalizedText(
                "Tap the flattened peripheral cell responsible for appositional cartilage growth.",
                "Togʻayning appozitsion oʻsishini taʼminlovchi yassi periferik hujayrani bosing.",
                "Нажмите на уплощённую периферическую клетку аппозиционного роста хряща."
            ),
            explanation = LocalizedText(
                "Chondroblasts beneath the perichondrium lay down new matrix at the surface.",
                "Perixondriy ostidagi xondroblastlar yuzada yangi matritsa sintezlaydi.",
                "Хондробласты под надхрящницей формируют новый матрикс на поверхности."
            )
        )
    )

    val matchPairs: List<MatchPairItem> = listOf(
        MatchPairItem(
            id = "mp_1",
            structure = LocalizedText("Goblet Cell", "Qadahsimon hujayra", "Бокаловидная клетка"),
            functionDesc = LocalizedText("Secretes protective mucin onto mucosal surfaces", "Shilliq qavat yuzasiga himoya mutsini ajratadi", "Выделяет защитный муцин на слизистые оболочки"),
            latinTerm = "Exocrinocytus caliciformis"
        ),
        MatchPairItem(
            id = "mp_2",
            structure = LocalizedText("Intercalated Disc", "Kiritma disk", "Вставочный диск"),
            functionDesc = LocalizedText("Synchronizes cardiac contraction via gap junctions", "Tirqishli birikmalar orqali yurak qisqarishini sinxronlaydi", "Синхронизирует сокращение кардиомиоцитов"),
            latinTerm = "Discus intercalaris"
        ),
        MatchPairItem(
            id = "mp_3",
            structure = LocalizedText("Type II Pneumocyte", "II tur pnevmotsit", "Пневмоцит II типа"),
            functionDesc = LocalizedText("Produces surfactant preventing alveolar collapse", "Alveola yopishishini oldini oluvchi surfaktant ishlaydi", "Синтезирует сурфактант против спадения альвеол"),
            latinTerm = "Pneumocytus typi II"
        ),
        MatchPairItem(
            id = "mp_4",
            structure = LocalizedText("Central Lacteal", "Markaziy limfa kapillyari", "Центральный млечный сосуд"),
            functionDesc = LocalizedText("Absorbs dietary lipids as chylomicrons in villi", "Vorsinkada xilomikron lipidlarini soʻradi", "Всасывает хиломикроны в ворсинках кишки"),
            latinTerm = "Vas lymphaticum centrale"
        ),
        MatchPairItem(
            id = "mp_5",
            structure = LocalizedText("Osteocyte", "Osteotsit", "Остеоцит"),
            functionDesc = LocalizedText("Maintains calcified bone matrix inside lacunae", "Lakuna ichida minerallashgan suyak matritsasini saqlaydi", "Поддерживает минерализованный матрикс кости"),
            latinTerm = "Osteocytus"
        ),
        MatchPairItem(
            id = "mp_6",
            structure = LocalizedText("Glomerulus", "Koptokcha (glomerula)", "Клубочек"),
            functionDesc = LocalizedText("Filters blood plasma into Bowman's space", "Qon plazmasini Boumen boʻshligʻiga filtrlaydi", "Фильтрует плазму крови в пространство Боумена"),
            latinTerm = "Glomerulus"
        ),
        MatchPairItem(
            id = "mp_7",
            structure = LocalizedText("Nissl Bodies", "Nissl tanachalari", "Тельца Ниссля"),
            functionDesc = LocalizedText("Synthesize neuronal proteins on rough ER", "Donador EPTda neyron oqsillarini sintezlaydi", "Синтезируют белки нейрона на гранулярной ЭПС"),
            latinTerm = "Corpora chromatophilica"
        ),
        MatchPairItem(
            id = "mp_8",
            structure = LocalizedText("Mast Cell", "Semiz hujayra", "Тучная клетка"),
            functionDesc = LocalizedText("Releases histamine & heparin in inflammation", "Yalligʻlanishda gistamin va geparin ajratadi", "Выделяет гистамин и гепарин при воспалении"),
            latinTerm = "Mastocytus"
        )
    )

    val compareExercises: List<CompareExercise> = listOf(
        CompareExercise(
            id = "cmp_muscle",
            specimenAId = "spec_skeletal_muscle",
            specimenBId = "spec_cardiac",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Which key histological feature distinguishes Specimen B (Cardiac) from Specimen A (Skeletal)?",
                "Qaysi asosiy gistologik belgi B preparatni (Yurak) A preparatdan (Skelet) ajratadi?",
                "Какой главный признак отличает препарат B (сердечная) от препарата A (скелетная)?"
            ),
            options = listOf(
                LocalizedText("Presence of intercalated discs & branching fibers", "Kiritma disklar va tolalarning tarmoqlanishi", "Наличие вставочных дисков и ветвления волокон"),
                LocalizedText("Presence of cross-striations", "Koʻndalang targʻillik mavjudligi", "Наличие поперечной исчерченности"),
                LocalizedText("Complete absence of actin filaments", "Aktin filamentlarining yoʻqligi", "Полное отсутствие актина"),
                LocalizedText("Peripheral flattened nuclei", "Periferik yassi yadrolar", "Периферические уплощённые ядра")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Both skeletal and cardiac muscle are striated, but only cardiac fibers branch and connect via intercalated discs with central single nuclei.",
                "Ikkala muskul ham targʻil, ammo faqat yurak tolalari tarmoqlanadi va kiritma disklar orqali ulanadi.",
                "Обе мышцы поперечнополосатые, но только сердечные волокна ветвятся и имеют вставочные диски."
            )
        ),
        CompareExercise(
            id = "cmp_cart_bone",
            specimenAId = "spec_cartilage",
            specimenBId = "spec_bone_osteon",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "How does nutrient supply differ between Specimen A (Hyaline Cartilage) and Specimen B (Compact Bone)?",
                "A preparat (Gialin togʻay) va B preparat (Zich suyak) oziqlanishi nimasi bilan farqlanadi?",
                "Чем отличается питание препарата A (гиалиновый хрящ) от препарата B (компактная кость)?"
            ),
            options = listOf(
                LocalizedText("Cartilage is avascular and nourished by diffusion; bone has Haversian vessels", "Togʻay tomirsiz, diffuziya bilan; suyak Gavers tomirlari bilan oziqlanadi", "Хрящ бессосудистый (диффузия), а кость питается через гаверсовы сосуды"),
                LocalizedText("Bone is completely avascular", "Suyak mutlaqo tomirsiz", "Кость полностью лишена сосудов"),
                LocalizedText("Cartilage contains central Haversian canals", "Togʻayda markaziy Gavers kanallari bor", "В хряще имеются гаверсовы каналы"),
                LocalizedText("Both are supplied exclusively by synovial fluid", "Ikkalasi ham faqat sinovial suyuqlik bilan oziqlanadi", "Обе ткани питаются только синовиальной жидкостью")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Hyaline cartilage lacks intrinsic blood vessels and heals slowly, whereas compact bone contains rich vascular networks in central canals and canaliculi.",
                "Gialin togʻayda tomirlar yoʻq, suyak esa Gavers kanallari va kanalchalar orqali qon bilan taʼminlanadi.",
                "Гиалиновый хрящ лишён сосудов, тогда как остеоны пронизаны сосудистыми каналами."
            )
        ),
        CompareExercise(
            id = "cmp_ep_skin",
            specimenAId = "spec_epithelium",
            specimenBId = "spec_skin",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Compare the primary protective vs. absorptive specialization seen in Specimen A vs. Specimen B.",
                "A (Ichak epiteliysi) va B (Qalin teri) preparatlari funksiyasini taqqoslang.",
                "Сравните главную функцию препаратов A (эпителий кишки) и B (толстая кожа)."
            ),
            options = listOf(
                LocalizedText("A absorbs via microvilli; B resists abrasion via thick keratinized layers", "A mikrovorsinkalar bilan soʻradi; B qalin muguz qavat bilan himoya qiladi", "A всасывает через микроворсинки; B защищает толстым роговым слоем"),
                LocalizedText("A resists friction with keratin; B filters urine", "A keratin bilan himoya qiladi; B siydik filtrlaydi", "A ороговевает; B фильтрует мочу"),
                LocalizedText("Both are single-layered ciliated tissues", "Ikkalasi ham bir qavatli kiprikli", "Обе ткани однослойные мерцательные"),
                LocalizedText("B contains abundant goblet cells on its surface", "B yuzasida koʻp qadahsimon hujayralar bor", "На поверхности B много бокаловидных клеток")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Simple columnar epithelium maximizes absorption with minimal diffusion distance, while stratified squamous keratinized skin prioritizes mechanical protection.",
                "Bir qavatli ustunsimon epiteliy soʻrilishga, koʻp qavatli muguzlanuvchi teri esa mexanik himoyaga moslashgan.",
                "Однослойный цилиндрический эпителий нужен для всасывания, а ороговевающая кожа — для защиты."
            )
        ),
        CompareExercise(
            id = "cmp_kidney_liver",
            specimenAId = "spec_liver",
            specimenBId = "spec_kidney",
            difficulty = Difficulty.UNIVERSITY_EXAM,
            prompt = LocalizedText(
                "Which anatomical landmark immediately separates Specimen A (Hepatic Lobule) from Specimen B (Renal Cortex)?",
                "Qaysi belgi A (Jigar boʻlakchasi) va B (Buyrak poʻstlogʻi) ni darhol ajratishga yordam beradi?",
                "Какой ориентир сразу отличает A (долька печени) от B (кора почки)?"
            ),
            options = listOf(
                LocalizedText("Radiating hepatocyte cords vs. round glomerulus in Bowman's space", "Radiar gepatosit ustunlari vs Boumen boʻshligʻidagi koptokcha", "Радиальные балки гепатоцитов против клубочка в капсуле Боумена"),
                LocalizedText("Both contain portal triads", "Ikkalasida ham portal triada bor", "В обоих есть портальные триады"),
                LocalizedText("Skeletal muscle surrounds the renal corpuscle", "Buyrak tanachasi skelet muskuli bilan oʻralgan", "Почечное тельце окружено скелетной мышцей"),
                LocalizedText("Neither contains capillary beds", "Ikkalasida ham kapillyarlar yoʻq", "В обеих тканях отсутствуют капилляры")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The renal corpuscle presents a distinctive capillary tuft suspended inside an empty capsular space, whereas hepatic lobules show cords converging on a central vein.",
                "Buyrakda Boumen boʻshligʻidagi koptokcha, jigarda esa markaziy venaga yoʻnalgan gepatosit ustunlari yaqqol ajralib turadi.",
                "В почке виден клубочек в пространстве Боумена, а в печени — радиальные балки вокруг центральной вены."
            )
        )
    )

    val scavengerClues: List<ScavengerClue> = listOf(
        ScavengerClue(
            id = "sc_1",
            specimenId = "spec_epithelium",
            targetPinId = "ep_2",
            clue = LocalizedText(
                "Clue 1: Find the actin-supported apical fringe that expands intestinal absorptive surface area.",
                "1-maslahat: Ichakning soʻrilish yuzasini kengaytiruvchi apikal aktin hoshiyasini toping.",
                "Подсказка 1: Найдите апикальную каёмку из микроворсинок, увеличивающую всасывание."
            ),
            explanation = LocalizedText("Brush border (microvilli) lines the apical pole of enterocytes.", "Choʻtkasimon hoshiya enterotsitlarning apikal qutbida joylashgan.", "Щёточная каёмка выстилает апикальный полюс энтероцитов.")
        ),
        ScavengerClue(
            id = "sc_2",
            specimenId = "spec_blood",
            targetPinId = "bl_4",
            clue = LocalizedText(
                "Clue 2: Locate the tiny purple anucleate cytoplasmic fragments critical for clotting.",
                "2-maslahat: Qon ivishida muhim boʻlgan kichik binafsha yadrosiz boʻlakchalarni toping.",
                "Подсказка 2: Найдите мелкие фиолетовые безъядерные фрагменты, необходимые для свёртывания крови."
            ),
            explanation = LocalizedText("Platelets bud off from bone marrow megakaryocytes.", "Trombotsitlar suyak iligi megakariotsitlaridan ajraladi.", "Тромбоциты отшнуровываются от мегакариоцитов костного мозга.")
        ),
        ScavengerClue(
            id = "sc_3",
            specimenId = "spec_cartilage",
            targetPinId = "ca_1",
            clue = LocalizedText(
                "Clue 3: Tap the fibrous vascular sheath providing nutrition to hyaline cartilage.",
                "3-maslahat: Gialin togʻayni oziqlantiruvchi tolali tomirli qobiqni bosing.",
                "Подсказка 3: Нажмите на волокнистую сосудистую оболочку, питающую гиалиновый хрящ."
            ),
            explanation = LocalizedText("Perichondrium wraps hyaline and elastic cartilage (absent on articular surfaces).", "Perixondriy boʻgʻim yuzasidan tashqari gialin va elastik togʻayni qoplaydi.", "Надхрящница покрывает гиалиновый хрящ, кроме суставных поверхностей.")
        ),
        ScavengerClue(
            id = "sc_4",
            specimenId = "spec_intestine",
            targetPinId = "in_1",
            clue = LocalizedText(
                "Clue 4: Find the blind-ended lymphatic vessel inside the intestinal villus.",
                "4-maslahat: Ichak vorsinkasi ichidagi yopiq limfa kapillyarini toping.",
                "Подсказка 4: Найдите слепо заканчивающийся лимфососуд внутри кишечной ворсинки."
            ),
            explanation = LocalizedText("The central lacteal transports absorbed fats toward thoracic duct.", "Markaziy limfa kapillyari soʻrilgan yogʻlarni tashiydi.", "Центральный млечный сосуд транспортирует жиры.")
        ),
        ScavengerClue(
            id = "sc_5",
            specimenId = "spec_kidney",
            targetPinId = "kd_2",
            clue = LocalizedText(
                "Clue 5: Locate the capsular cavity where initial plasma ultrafiltrate collects.",
                "5-maslahat: Birlamchi plazma ultrafiltrati toʻplanadigan kapsula boʻshligʻini toping.",
                "Подсказка 5: Найдите полость капсулы, где собирается первичный ультрафильтрат."
            ),
            explanation = LocalizedText("Bowman's space drains directly into the proximal convoluted tubule.", "Boumen boʻshligʻi toʻgʻridan-toʻgʻri proksimal naychaga ochiladi.", "Пространство Боумена переходит в проксимальный каналец.")
        ),
        ScavengerClue(
            id = "sc_6",
            specimenId = "spec_lymph_node",
            targetPinId = "ln_3",
            clue = LocalizedText(
                "Clue 6: Tap the pale cortical center where activated B lymphoblasts proliferate.",
                "6-maslahat: Faollashgan B-limfoblastlar koʻpayadigan och poʻstloq markazini bosing.",
                "Подсказка 6: Нажмите на светлую зону коры, где размножаются B-лимфобласты."
            ),
            explanation = LocalizedText("Germinal centers form inside secondary lymphoid follicles during antigen challenge.", "Koʻpayish markazlari antigen taʼsirida ikkilamchi follikulalarda shakllanadi.", "Центры размножения формируются во вторичных фолликулах.")
        )
    )
}
