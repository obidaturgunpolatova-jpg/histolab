package com.example.data

import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuizQuestion

object QuizBankPart2 {
    val questions: List<QuizQuestion> = listOf(
        // MUSCLE (4)
        QuizQuestion("q_ms_1", HistologyCategory.MUSCLE, Difficulty.BEGINNER,
            LocalizedText("Which dark junction links cardiomyocytes end-to-end?", "Kardiomiotsitlarni uchma-uch biriktiruvchi toʻq chegara nima?", "Какой тёмный контакт соединяет кардиомиоциты?"),
            listOf(LocalizedText("Intercalated disc", "Kiritma disk", "Вставочный диск"), LocalizedText("Z-line only", "Faqat Z-chiziq", "Только Z-линия"), LocalizedText("Node of Ranvier", "Ranvye boʻgʻini", "Перехват Ранвье"), LocalizedText("Cement line", "Sement chizigʻi", "Линия цементации")),
            0, LocalizedText("Intercalated discs synchronize electrical and mechanical heartbeats.", "Kiritma disklar elektr va mexanik sinxronizatsiya beradi.", "Вставочные диски обеспечивают синхронное сокращение миокарда."), specimenId = "spec_cardiac"),
        QuizQuestion("q_ms_2", HistologyCategory.MUSCLE, Difficulty.INTERMEDIATE,
            LocalizedText("Where are nuclei positioned inside longitudinal skeletal muscle fibers?", "Boʻylama skelet mushak tolalarida yadrolar qayerda joylashgan?", "Где расположены ядра скелетного мышечного волокна?"),
            listOf(LocalizedText("Multiple, peripheral subsarcolemmal", "Koʻp, periferik sarkolemma ostida", "Множественные, по периферии под сарколеммой"), LocalizedText("Single, central", "Bitta, markazda", "Одно в центре"), LocalizedText("Inside intercalated discs", "Kiritma diskda", "В диске"), LocalizedText("Absent", "Yoʻq", "Отсутствуют")),
            0, LocalizedText("Peripheral flattening maximizes room for contractile myofibrils.", "Periferik joylashuv miofibrillalarga joy ochadi.", "Периферическое положение освобождает объём для миофибрилл."), specimenId = "spec_skeletal_muscle"),
        QuizQuestion("q_ms_3", HistologyCategory.MUSCLE, Difficulty.ADVANCED,
            LocalizedText("In skeletal muscle, triads reside at which sarcomeric boundary?", "Skelet muskulida triadalar qaysi chegarada joylashgan?", "Где расположены триады скелетной мышцы?"),
            listOf(LocalizedText("A–I junction", "A–I chegarasida", "На границе дисков A и I"), LocalizedText("Z-disc", "Z-diskda", "У Z-диска"), LocalizedText("M-line", "M-chiziqda", "У M-линии"), LocalizedText("Endomysium", "Endomiziyda", "В эндомизии")),
            0, LocalizedText("Skeletal fibers have 2 triads per sarcomere; cardiac has diads at Z-discs.", "Skeletda A–I chegarasida 2 triada bor.", "В скелетной мышце триады лежат на границе A–I.")),
        QuizQuestion("q_ms_4", HistologyCategory.MUSCLE, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Which muscle cell population enables limited skeletal muscle regeneration?", "Skelet muskuli regeneratsiyasini qaysi hujayralar taʼminlaydi?", "Какие клетки обеспечивают регенерацию скелетных мышц?"),
            listOf(LocalizedText("Satellite stem cells", "Satellit oʻzak hujayralar", "Клетки-сателлиты"), LocalizedText("Pericytes only", "Faqat peritsitlar", "Только перициты"), LocalizedText("Fibrocytes", "Fibrotsitlar", "Фиброциты"), LocalizedText("Schwann cells", "Shvann hujayralari", "Шванновские клетки")),
            0, LocalizedText("Quiescent satellite cells proliferate and fuse into damaged myofibers.", "Satellit hujayralar shikastlangan tolaga qoʻshilib tiklaydi.", "Сателлиты делятся и сливаются, восстанавливая волокно.")),

        // NERVOUS (4)
        QuizQuestion("q_nr_1", HistologyCategory.NERVOUS, Difficulty.BEGINNER,
            LocalizedText("Nissl bodies visible inside neuronal somas correspond to:", "Neyron tanasidagi Nissl tanachalari nimadan iborat?", "Тельца Ниссля в теле нейрона представляют собой:"),
            listOf(LocalizedText("Rough endoplasmic reticulum", "Donador endoplazmatik toʻr", "Гранулярную ЭПС"), LocalizedText("Mitochondria", "Mitoxondriya", "Митохондрии"), LocalizedText("Lipid droplets", "Yogʻ tomchilari", "Капли липидов"), LocalizedText("Myelin", "Miyelin", "Миелин")),
            0, LocalizedText("Dense rER and free ribosomes synthesize neurotransmitters and structural proteins.", "Donador ET oqsillarni intensiv sintezlaydi.", "Гранулярная ЭПС обеспечивает синтез белков нейрона."), specimenId = "spec_nervous"),
        QuizQuestion("q_nr_2", HistologyCategory.NERVOUS, Difficulty.INTERMEDIATE,
            LocalizedText("Which CNS glial cell wraps multiple axons to form myelin?", "Qaysi MNS gliyasi koʻplab aksonlarni miyelin bilan oʻraydi?", "Какая клетка ЦНС миелинизирует сразу несколько аксонов?"),
            listOf(LocalizedText("Oligodendrocyte", "Oligodendrosit", "Олигодендроцит"), LocalizedText("Schwann cell", "Shvann hujayrasi", "Шванновская клетка"), LocalizedText("Astrocyte", "Astrosit", "Астроцит"), LocalizedText("Microglia", "Mikrogliya", "Микроглия")),
            0, LocalizedText("One oligodendrocyte can myelinate up to ~50 CNS axons.", "Oligodendrosit ~50 tagacha MNS aksonini oʻraydi.", "Один олигодендроцит обслуживает до 50 аксонов ЦНС.")),
        QuizQuestion("q_nr_3", HistologyCategory.NERVOUS, Difficulty.ADVANCED,
            LocalizedText("Demyelination of PNS Schwann cells causes which clinical disorder?", "PNS Shvann hujayralari demiyelinizatsiyasi qaysi kasallikni beradi?", "Демиелинизация шванновских клеток ПНС вызывает:"),
            listOf(LocalizedText("Guillain–Barré syndrome", "Giyen–Barre sindromi", "Синдром Гийена–Барре"), LocalizedText("Multiple sclerosis", "Koʻp tarqalgan skleroz", "Рассеянный склероз"), LocalizedText("Parkinson disease", "Parkinson kasalligi", "Болезнь Паркинсона"), LocalizedText("Pemphigus", "Pemfigus", "Пузырчатку")),
            0, LocalizedText("Autoimmune attack on PNS myelin produces ascending weakness.", "PNS miyelin shikastlanishi koʻtariluvchi falajlik beradi.", "Аутоиммунное поражение ПНС вызывает восходящий парез."), isClinicalCorrelation = true),
        QuizQuestion("q_nr_4", HistologyCategory.NERVOUS, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Large flask-shaped neurons arranged between molecular and granular layers identify:", "Molekulyar va donador qavat orasidagi kolbasimon neyronlar qayerga xos?", "Грушевидные нейроны между молекулярным и зернистым слоями характерны для:"),
            listOf(LocalizedText("Cerebellum (Purkinje cells)", "Miyacha (Purkinye hujayralari)", "Мозжечка (клетки Пуркинье)"), LocalizedText("Spinal cord", "Orqa miya", "Спинного мозга"), LocalizedText("Autonomic ganglion", "Avtonom gangliy", "Вегетативного ганглия"), LocalizedText("Retina", "Toʻr parda", "Сетчатки")),
            0, LocalizedText("Purkinje cells characterize the 3-layer cerebellar cortex.", "Purkinye hujayralari 3 qavatli miyacha poʻstlogʻiga xos.", "Клетки Пуркинье формируют средний слой коры мозжечка.")),

        // CARDIOVASCULAR (4)
        QuizQuestion("q_cv_1", HistologyCategory.CARDIOVASCULAR, Difficulty.BEGINNER,
            LocalizedText("Which vessel layer is thickest in a muscular artery?", "Mushak arteriyasida qaysi qavat eng qalin?", "Какая оболочка наиболее толстая в мышечной артерии?"),
            listOf(LocalizedText("Tunica media", "Tunica media", "Средняя оболочка (media)"), LocalizedText("Tunica intima", "Tunica intima", "Интима"), LocalizedText("Tunica adventitia", "Tunica adventitsiya", "Адвентиция"), LocalizedText("Endocardium", "Endokard", "Эндокард")),
            0, LocalizedText("Thick concentric smooth muscle controls vascular tone.", "Qalin silliq mushak tomir tonusini boshqaradi.", "Толстый мышечный слой регулирует просвет сосуда."), specimenId = "spec_artery"),
        QuizQuestion("q_cv_2", HistologyCategory.CARDIOVASCULAR, Difficulty.INTERMEDIATE,
            LocalizedText("Which vessel segment provides the highest resistance regulating mean arterial pressure?", "Bosimni belgilovchi eng katta qarshilik qaysi tomirda?", "Какие сосуды создают основное периферическое сопротивление?"),
            listOf(LocalizedText("Arterioles", "Arteriolalar", "Артериолы"), LocalizedText("Aorta", "Aorta", "Аорта"), LocalizedText("Venules", "Venulalar", "Венулы"), LocalizedText("Vena cava", "Kovak vena", "Полая вена")),
            0, LocalizedText("Arteriolar smooth muscle finely tunes systemic resistance.", "Arteriolalar umumiy qarshilikni boshqaradi.", "Артериолы регулируют артериальное давление.")),
        QuizQuestion("q_cv_3", HistologyCategory.CARDIOVASCULAR, Difficulty.ADVANCED,
            LocalizedText("Weibel–Palade bodies inside endothelial cells store:", "Endoteliydagi Veybel–Palade tanachalari nimani saqlaydi?", "Тельца Вейбеля–Паладе эндотелия содержат:"),
            listOf(LocalizedText("von Willebrand factor & P-selectin", "Villebrand faktori va P-selektin", "Фактор фон Виллебранда и P-селектин"), LocalizedText("Renin", "Renin", "Ренин"), LocalizedText("Surfactant", "Surfaktant", "Сурфактант"), LocalizedText("Collagen II", "II tur kollagen", "Коллаген II")),
            0, LocalizedText("Released during endothelial injury to initiate platelet adhesion.", "Tomir shikastlanganda trombotsit yopishishini boshlaydi.", "Участвуют в адгезии тромбоцитов и лейкоцитов."), isClinicalCorrelation = true),
        QuizQuestion("q_cv_4", HistologyCategory.CARDIOVASCULAR, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Which structure nourishes the outer wall of large elastic/muscular arteries?", "Yirik arteriyalarning tashqi devorini nima oziqlantiradi?", "Что питает наружную стенку крупных артерий?"),
            listOf(LocalizedText("Vasa vasorum", "Vasa vasorum", "Сосуды сосудов (vasa vasorum)"), LocalizedText("Central lacteal", "Markaziy lakteal", "Млечный сосуд"), LocalizedText("Pores of Kohn", "Kon teshiklari", "Поры Кона"), LocalizedText("Canaliculi", "Kanalchalar", "Канальцы")),
            0, LocalizedText("Nutrient microvessels enter the adventitia because lumen diffusion cannot reach deep layers.", "Diffuziya yetmaydigan tashqi qavatni vasa vasorum taʼminlaydi.", "Мелкие сосуды адвентиции питают толстую стенку."), specimenId = "spec_artery"),

        // DIGESTIVE (4)
        QuizQuestion("q_dg_1", HistologyCategory.DIGESTIVE, Difficulty.BEGINNER,
            LocalizedText("Central lacteals inside intestinal villi primarily absorb:", "Ichak vorsinkasidagi markaziy lakteal nimani soʻradi?", "Млечные сосуды ворсинок всасывают прежде всего:"),
            listOf(LocalizedText("Chylomicrons (dietary lipids)", "Xilomikronlar (yogʻlar)", "Хиломикроны (липиды)"), LocalizedText("Glucose only", "Faqat glyukoza", "Только глюкозу"), LocalizedText("Iron", "Temir", "Железо"), LocalizedText("Vitamin B12", "B12 vitamini", "Витамин B12")),
            0, LocalizedText("Blind-ended lymphatics carry absorbed dietary fat to thoracic duct.", "Limfa kapillyarlari yogʻlarni koʻkrak yoʻliga olib chiqadi.", "Лимфатические сосуды переносят жиры в грудной проток."), specimenId = "spec_intestine"),
        QuizQuestion("q_dg_2", HistologyCategory.DIGESTIVE, Difficulty.INTERMEDIATE,
            LocalizedText("Autoimmune destruction of gastric parietal cells produces:", "Oshqozon parietal hujayralarining yemirilishi nimaga olib keladi?", "Аутоиммунное разрушение париетальных клеток желудка ведёт к:"),
            listOf(LocalizedText("Pernicious anemia (B12 deficiency)", "Pernitsioz anemiya (B12 tanqisligi)", "Пернициозной анемии (дефицит B12)"), LocalizedText("Peptic ulcer", "Oshqozon yarasi", "Язвенной болезни"), LocalizedText("Celiac disease", "Seliakiya", "Целиакии"), LocalizedText("Cirrhosis", "Sirroz", "Циррозу")),
            0, LocalizedText("Intrinsic factor from parietal cells is required for ileal B12 absorption.", "Ichki faktor B12 soʻrilishi uchun zarur.", "Внутренний фактор необходим для всасывания B12."), isClinicalCorrelation = true),
        QuizQuestion("q_dg_3", HistologyCategory.DIGESTIVE, Difficulty.ADVANCED,
            LocalizedText("Which three structures form the hepatic portal triad?", "Jigar portal triadasini qaysi uch tuzilma tashkil qiladi?", "Какие три структуры входят в портальную триаду печени?"),
            listOf(LocalizedText("Portal venule, hepatic arteriole, bile ductule", "Portal venula, jigar arteriolasi, oʻt yoʻli", "Воротная венула, печёночная артериола, желчный проток"), LocalizedText("Central vein, sinusoid, lacteal", "Markaziy vena, sinusoid, lakteal", "Центральная вена, синусоид, лактеаль"), LocalizedText("Aorta, duct, lymph node", "Aorta, yoʻl, limfa tuguni", "Аорта, проток, узел"), LocalizedText("Glomerulus, PCT, DCT", "Koptokcha, PCT, DCT", "Клубочек, канальцы")),
            0, LocalizedText("Portal triads sit at classic hexagonal lobule corners.", "Portal triada boʻlakcha burchaklarida joylashgan.", "Портальные триады расположены по углам дольки."), specimenId = "spec_liver"),
        QuizQuestion("q_dg_4", HistologyCategory.DIGESTIVE, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Which salivary gland is purely serous with abundant interstitial adipocytes?", "Qaysi soʻlak bezi faqat seroz va yogʻ hujayralariga boy?", "Какая слюнная железа чисто серозная и богата адипоцитами?"),
            listOf(LocalizedText("Parotid gland", "Quloq oldi bezi", "Околоушная железа"), LocalizedText("Submandibular gland", "Jagʻ osti bezi", "Подчелюстная железа"), LocalizedText("Sublingual gland", "Til osti bezi", "Подъязычная железа"), LocalizedText("Brunner's gland", "Brunner bezi", "Железа Бруннера")),
            0, LocalizedText("Parotid acini secrete watery amylase-rich saliva.", "Quloq oldi bezi suyuq amilazali soʻlak ajratadi.", "Околоушная железа выделяет водянистый секрет.")),

        // RESPIRATORY / URINARY / ENDOCRINE (4)
        QuizQuestion("q_rue_1", HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE, Difficulty.BEGINNER,
            LocalizedText("Which kidney tubule displays a tall eosinophilic brush border?", "Qaysi buyrak naychasi eozinofil choʻtkasimon hoshiyaga ega?", "Какой каналец почки имеет выраженную щёточную каёмку?"),
            listOf(LocalizedText("Proximal convoluted tubule (PCT)", "Proksimal egri naycha", "Проксимальный извитой каналец"), LocalizedText("Distal convoluted tubule", "Distal egri naycha", "Дистальный извитой каналец"), LocalizedText("Collecting duct", "Yigʻuvchi naycha", "Собирательная трубочка"), LocalizedText("Thin loop of Henle", "Genle halqasi", "Тонкий отдел петли Генле")),
            0, LocalizedText("PCT reabsorbs nearly all glucose and amino acids.", "PCT glyukoza va aminokislotalarni qayta soʻradi.", "Проксимальный каналец реабсорбирует глюкозу и аминокислоты."), specimenId = "spec_kidney"),
        QuizQuestion("q_rue_2", HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE, Difficulty.INTERMEDIATE,
            LocalizedText("Deficiency of surfactant from immature type II pneumocytes causes:", "II tur pnevmotsitlar surfaktanti yetishmovchiligi nimani keltirib chiqaradi?", "Дефицит сурфактанта у недоношенных вызывает:"),
            listOf(LocalizedText("Neonatal respiratory distress syndrome", "Yangi tugʻilganlar RDS sindromi", "Респираторный дистресс-синдром"), LocalizedText("Emphysema", "Emfizema", "Эмфизему"), LocalizedText("Asthma", "Astma", "Астму"), LocalizedText("Pneumonia", "Pnevmoniya", "Пневмонию")),
            0, LocalizedText("Surfactant lowers alveolar surface tension preventing collapse.", "Surfaktant alveolalar yopishib qolishining oldini oladi.", "Сурфактант снижает поверхностное натяжение альвеол."), isClinicalCorrelation = true, specimenId = "spec_lung"),
        QuizQuestion("q_rue_3", HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE, Difficulty.ADVANCED,
            LocalizedText("Which structure distinguishes bronchioles from bronchi histologically?", "Bronxiolani bronxdan gistologik jihatdan nima ajratadi?", "Что гистологически отличает бронхиолу от бронха?"),
            listOf(LocalizedText("Absence of cartilage & submucosal glands", "Togʻay va bezlarning yoʻqligi", "Отсутствие хряща и подслизистых желёз"), LocalizedText("Presence of cilia", "Kipriklar borligi", "Наличие ресничек"), LocalizedText("Presence of blood vessels", "Tomirlar borligi", "Наличие сосудов"), LocalizedText("Collagen layer", "Kollagen qatlami", "Слой коллагена")),
            0, LocalizedText("Bronchioles rely on thick smooth muscle walls to remain patent or constrict.", "Bronxiolalar togʻaysiz silliq mushak bilan oʻralgan.", "Бронхиолы не имеют хряща и регулируются гладкой мышцей."), specimenId = "spec_lung"),
        QuizQuestion("q_rue_4", HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Which hormone is secreted by parafollicular C cells of the thyroid gland?", "Qalqonsimon bezning C hujayralari qaysi gormonni ajratadi?", "Какой гормон секретируют парафолликулярные C-клетки щитовидной железы?"),
            listOf(LocalizedText("Calcitonin", "Kalsitonin", "Кальцитонин"), LocalizedText("Thyroxine (T4)", "Tiroksin (T4)", "Тироксин (T4)"), LocalizedText("PTH", "Paratgormon", "Паратгормон"), LocalizedText("Aldosterone", "Aldosteron", "Альдостерон")),
            0, LocalizedText("Calcitonin opposes PTH by reducing bone resorption.", "Kalsitonin qondagi kalsiyni pasaytiradi.", "Кальцитонин снижает уровень кальция в крови.")),

        // REPRODUCTIVE / IMMUNE / SENSORY (4)
        QuizQuestion("q_ris_1", HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY, Difficulty.BEGINNER,
            LocalizedText("Which epidermal layer is present ONLY in thick palmar/plantar skin?", "Qaysi epidermis qavati faqat qalin terida mavjud?", "Какой слой эпидермиса есть ТОЛЬКО в толстой коже?"),
            listOf(LocalizedText("Stratum lucidum", "Yaltiroq qavat", "Блестящий слой"), LocalizedText("Stratum basale", "Bazal qavat", "Базальный слой"), LocalizedText("Stratum spinosum", "Tikanli qavat", "Шиповатый слой"), LocalizedText("Stratum corneum", "Muguz qavat", "Роговой слой")),
            0, LocalizedText("Stratum lucidum appears as a pale translucent band between granulosum and corneum.", "Yaltiroq qavat donador va muguz qavat orasida joylashadi.", "Блестящий слой лежит между зернистым и роговым."), specimenId = "spec_skin"),
        QuizQuestion("q_ris_2", HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY, Difficulty.INTERMEDIATE,
            LocalizedText("Proliferating B lymphoblasts congregate inside which lymph node zone?", "Faol koʻpayuvchi B-limfoblastlar limfa tugunining qaysi qismida joylashadi?", "Где активно делятся B-лимфобласты в лимфоузле?"),
            listOf(LocalizedText("Germinal center of secondary follicle", "Ikkilamchi follikula koʻpayish markazi", "Центр размножения вторичного фолликула"), LocalizedText("Paracortex", "Parakorteks", "Паракортекс"), LocalizedText("Capsule", "Kapsula", "Капсула"), LocalizedText("Subcapsular sinus", "Subkapsulyar sinus", "Субкапсулярный синус")),
            0, LocalizedText("The pale germinal center hosts affinity maturation of B cells.", "Germinal markazda B-limfotsitlar yetiladi.", "В светлом центре размножения созревают B-клетки."), specimenId = "spec_lymph_node"),
        QuizQuestion("q_ris_3", HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY, Difficulty.ADVANCED,
            LocalizedText("Retention of nuclei inside the stratum corneum in psoriasis is termed:", "Psoriazda muguz qavatda yadrolar saqlanib qolishi nima deyiladi?", "Сохранение ядер в роговом слое при псориазе называется:"),
            listOf(LocalizedText("Parakeratosis", "Parakeratoz", "Паракератоз"), LocalizedText("Acantholysis", "Akantoliz", "Акантолиз"), LocalizedText("Metaplasia", "Metaplaziya", "Метаплазия"), LocalizedText("Dysplasia", "Displaziya", "Дисплазия")),
            0, LocalizedText("Rapid keratinocyte turnover skips complete nuclear degradation.", "Tez yangilanishda yadrolar yoʻqolib ulgurmaydi.", "Ускоренное обновление клеток мешает исчезновению ядер."), isClinicalCorrelation = true),
        QuizQuestion("q_ris_4", HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY, Difficulty.UNIVERSITY_EXAM,
            LocalizedText("Which testicular cell forms the blood–testis barrier via tight junctions?", "Gemato-testikulyar toʻsiqni qaysi hujayra hosil qiladi?", "Какие клетки образуют гематотестикулярный барьер?"),
            listOf(LocalizedText("Sertoli cell", "Sertoli hujayrasi", "Клетка Сертоли"), LocalizedText("Leydig cell", "Leydig hujayrasi", "Клетка Лейдига"), LocalizedText("Spermatogonium", "Spermatogoniy", "Сперматогоний"), LocalizedText("Myoid cell", "Mioid hujayra", "Миоидная клетка")),
            0, LocalizedText("Sertoli tight junctions shield developing haploid germ cells from immune attack.", "Sertoli zich birikmalari gaploid hujayralarni himoya qiladi.", "Плотные контакты клеток Сертоли защищают сперматиды."))
    )

    val allQuestions: List<QuizQuestion> = QuizBankPart1.questions + questions
}
