package com.example.model

enum class AppLanguage(val code: String, val label: String, val nativeName: String) {
    EN("en", "EN", "English"),
    UZ("uz", "UZ", "Oʻzbekcha"),
    RU("ru", "RU", "Русский")
}

data class LocalizedText(
    val en: String,
    val uz: String,
    val ru: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> en
        AppLanguage.UZ -> uz
        AppLanguage.RU -> ru
    }
}

enum class Difficulty(val label: LocalizedText) {
    BEGINNER(LocalizedText("Beginner", "Boshlangʻich", "Начальный")),
    INTERMEDIATE(LocalizedText("Intermediate", "Oʻrta", "Средний")),
    ADVANCED(LocalizedText("Advanced", "Yuqori", "Продвинутый")),
    UNIVERSITY_EXAM(
        LocalizedText(
            "University Exam",
            "Universitet imtihoni",
            "Университетский экзамен"
        )
    )
}

enum class HistologyCategory(
    val id: String,
    val code: String,
    val title: LocalizedText,
    val latinTitle: String,
    val shortSummary: LocalizedText
) {
    GENERAL_HISTOLOGY(
        id = "general_histology",
        code = "CAT-00",
        title = LocalizedText(
            "General Histology & Techniques",
            "Umumiy gistologiya va texnikalar",
            "Общая гистология и методы"
        ),
        latinTitle = "Technica histologica",
        shortSummary = LocalizedText(
            "Microscopy, fixation, processing, H&E, special stains, IHC, and artifacts.",
            "Mikroskopiya, fiksatsiya, ishlov berish, G&E, maxsus boʻyoqlar, IGX va artefaktlar.",
            "Микроскопия, фиксация, проводка, окраска Г&Э, спецметоды, ИГХ и артефакты."
        )
    ),
    EPITHELIAL(
        id = "epithelial",
        code = "CAT-01",
        title = LocalizedText("Epithelial Tissue", "Epitelial toʻqima", "Эпителиальная ткань"),
        latinTitle = "Textus epithelialis",
        shortSummary = LocalizedText(
            "Polarized sheets, glandular epithelia, cell junctions, and apical specializations.",
            "Qutblangan qatlamlar, bezli epiteliy, hujayra birikmalari va apikal tuzilmalar.",
            "Поляризованные пласты, железистый эпителий, контакты и апикальные структуры."
        )
    ),
    CONNECTIVE(
        id = "connective",
        code = "CAT-02",
        title = LocalizedText("Connective Tissue", "Biriktiruvchi toʻqima", "Соединительная ткань"),
        latinTitle = "Textus connectivus",
        shortSummary = LocalizedText(
            "Loose, dense, elastic, reticular, and adipose tissues with ECM cells and fibers.",
            "Gʻovak, zich, elastik, retikulyar va yogʻ toʻqimalari, hujayralar va matritsa.",
            "Рыхлая, плотная, эластическая, ретикулярная и жировая ткани, клетки и матрикс."
        )
    ),
    CARTILAGE_BONE(
        id = "cartilage_bone",
        code = "CAT-03",
        title = LocalizedText("Cartilage & Bone", "Togʻay va suyak", "Хрящевая и костная ткань"),
        latinTitle = "Textus cartilagineus et osseus",
        shortSummary = LocalizedText(
            "Hyaline, elastic, fibrocartilage, ossification, osteons, and remodeling.",
            "Gialin, elastik, tolali togʻay, ossifikatsiya, osteonlar va qayta qurilish.",
            "Гиалиновый, эластический, волокнистый хрящ, остеогенез, остеоны и ремоделирование."
        )
    ),
    BLOOD(
        id = "blood",
        code = "CAT-04",
        title = LocalizedText("Blood & Hematopoiesis", "Qon va gemopoez", "Кровь и гемопоэз"),
        latinTitle = "Sanguis et haematopoiesis",
        shortSummary = LocalizedText(
            "Erythrocytes, leukocyte differential, platelets, bone marrow, and hematopoiesis.",
            "Eritrotsitlar, leykotsitlar formulasi, trombotsitlar, suyak iligi va gemopoez.",
            "Эритроциты, лейкоциты, тромбоциты, костный мозг и кроветворение."
        )
    ),
    MUSCLE(
        id = "muscle",
        code = "CAT-05",
        title = LocalizedText("Muscle Tissue", "Muskul toʻqimasi", "Мышечная ткань"),
        latinTitle = "Textus muscularis",
        shortSummary = LocalizedText(
            "Skeletal, cardiac, and smooth fibers, sarcomeres, discs, and regeneration.",
            "Skelet, yurak va silliq tolalar, sarkomerlar, kiritma disklar va regeneratsiya.",
            "Скелетные, сердечные и гладкие волокна, саркомеры, вставочные диски и регенерация."
        )
    ),
    NERVOUS(
        id = "nervous",
        code = "CAT-06",
        title = LocalizedText("Nervous Tissue", "Nerv toʻqimasi", "Нервная ткань"),
        latinTitle = "Textus nervosus",
        shortSummary = LocalizedText(
            "Neurons, neuroglia, myelin, synapses, nerves, ganglia, cord, cerebellum, cerebrum.",
            "Neyronlar, neyrogliya, miyelin, sinapslar, nervlar, gangliylar, orqa va bosh miya.",
            "Нейроны, глия, миелин, синапсы, нервы, ганглии, спинной мозг, мозжечок и кора."
        )
    ),
    CARDIOVASCULAR(
        id = "cardiovascular",
        code = "CAT-07",
        title = LocalizedText("Cardiovascular System", "Yurak-qon tomir tizimi", "Сердечно-сосудистая система"),
        latinTitle = "Systema cardiovasculare",
        shortSummary = LocalizedText(
            "Arteries, arterioles, capillaries, venules, veins, heart wall, and valves.",
            "Arteriyalar, arteriolalar, kapillyarlar, venulalar, venalar, yurak devori va klapanlar.",
            "Артерии, артериолы, капилляры, венулы, вены, стенка сердца и клапаны."
        )
    ),
    DIGESTIVE(
        id = "digestive",
        code = "CAT-08",
        title = LocalizedText("Digestive System", "Hazm qilish tizimi", "Пищеварительная система"),
        latinTitle = "Systema digestorium",
        shortSummary = LocalizedText(
            "Oral cavity to large intestine, liver, gallbladder, and exocrine pancreas.",
            "Ogʻiz boʻshligʻidan yoʻgʻon ichakkacha, jigar, oʻt pufagi va oshqozon osti bezi.",
            "От полости рта до толстой кишки, печень, желчный пузырь и поджелудочная железа."
        )
    ),
    RESPIRATORY_URINARY_ENDOCRINE(
        id = "organ_systems_a",
        code = "CAT-09",
        title = LocalizedText(
            "Respiratory, Urinary & Endocrine",
            "Nafas, siydik va endokrin",
            "Дыхательная, мочевая и эндокринная"
        ),
        latinTitle = "Systema respiratorium, urinarium et endocrinium",
        shortSummary = LocalizedText(
            "Alveoli, airways, nephrons, renal corpuscles, thyroid, adrenal, and pituitary.",
            "Alveolalar, havo yoʻllari, nefronlar, qalqonsimon, buyrak usti va gipofiz bezlari.",
            "Альвеолы, дыхательные пути, нефрон, щитовидная, надпочечники и гипофиз."
        )
    ),
    REPRODUCTIVE_IMMUNE_SENSORY(
        id = "organ_systems_b",
        code = "CAT-10",
        title = LocalizedText(
            "Immune, Skin, Reproductive & Sensory",
            "Immun, teri, jinsiy va sezgi",
            "Иммунная, кожа, репродукция и органы чувств"
        ),
        latinTitle = "Systema lymphoideum, integumentum et sensuum",
        shortSummary = LocalizedText(
            "Lymph nodes, spleen, skin appendages, gonads, cornea/retina, and cochlea.",
            "Limfa tugunlari, taloq, teri va uning hosilalari, jinsiy bezlar, koʻz va quloq.",
            "Лимфоузлы, селезёнка, кожа, гонады, роговица/сетчатка и улитка."
        )
    )
}

enum class SpecimenVisualType {
    MICROGRAPH_EPITHELIUM,
    MICROGRAPH_CARTILAGE,
    MICROGRAPH_CARDIAC,
    MICROGRAPH_BLOOD,
    SCHEMATIC_CONNECTIVE,
    SCHEMATIC_NERVOUS,
    SCHEMATIC_ARTERY,
    SCHEMATIC_INTESTINE,
    SCHEMATIC_HISTOTECH,
    SCHEMATIC_SKIN,
    SCHEMATIC_BONE_OSTEON,
    SCHEMATIC_SKELETAL_MUSCLE,
    SCHEMATIC_LIVER,
    SCHEMATIC_KIDNEY,
    SCHEMATIC_LUNG,
    SCHEMATIC_LYMPH_NODE
}

data class AnnotationPin(
    val id: String,
    val number: Int,
    val xFraction: Float,
    val yFraction: Float,
    val label: LocalizedText,
    val latinTerm: String,
    val description: LocalizedText
)

data class Specimen(
    val id: String,
    val code: String,
    val category: HistologyCategory,
    val visualType: SpecimenVisualType,
    val isRenderedMicrograph: Boolean,
    val title: LocalizedText,
    val latinClassification: String,
    val stain: LocalizedText,
    val baseMagnification: String,
    val fieldWidthMicrometers: Float = 280f, // estimated field width at 40x objective for scale bar
    val isCalibrationEstimated: Boolean = true,
    val licenseInfo: LocalizedText = LocalizedText(
        "HistoLab Original Educational Asset (CC-BY-NC internal sample)",
        "HistoLab oʻquv materiali (ichki namuna)",
        "Оригинальный учебный материал HistoLab (внутренний образец)"
    ),
    val sourceAttribution: LocalizedText,
    val description: LocalizedText,
    val difficulty: Difficulty,
    val annotations: List<AnnotationPin>
)

data class HierarchyBreakdown(
    val tissue: LocalizedText,
    val cell: LocalizedText,
    val matrix: LocalizedText,
    val structure: LocalizedText,
    val organ: LocalizedText
)

data class QuickCheckQuestion(
    val prompt: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText
)

data class ComparisonRow(
    val feature: LocalizedText,
    val colA: LocalizedText,
    val colB: LocalizedText,
    val colC: LocalizedText? = null
)

data class ComparisonTable(
    val title: LocalizedText,
    val headers: List<LocalizedText>,
    val rows: List<ComparisonRow>
)

data class StudySection(
    val id: String,
    val heading: LocalizedText,
    val body: LocalizedText,
    val bullets: List<LocalizedText> = emptyList()
)

data class CompleteChapterMaterial(
    val version: String,
    val readMinutes: Int,
    val embryology: LocalizedText,
    val sections: List<StudySection>,
    val comparisonTable: ComparisonTable,
    val clinicalCorrelations: List<LocalizedText>,
    val pathologyNotes: List<LocalizedText>,
    val labObservations: List<LocalizedText>,
    val examQuestions: List<QuickCheckQuestion>,
    val references: List<String>
)

data class TopicDetail(
    val category: HistologyCategory,
    val primarySpecimenId: String,
    val introduction: LocalizedText,
    val classification: List<LocalizedText>,
    val characteristics: List<LocalizedText>,
    val mainCellTypes: List<LocalizedText>,
    val importantStructures: List<LocalizedText>,
    val functions: List<LocalizedText>,
    val identificationTips: List<LocalizedText>,
    val examFacts: List<LocalizedText>,
    val hierarchy: HierarchyBreakdown,
    val quickCheck: QuickCheckQuestion
)

data class QuizQuestion(
    val id: String,
    val category: HistologyCategory,
    val difficulty: Difficulty,
    val prompt: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText,
    val isClinicalCorrelation: Boolean = false,
    val specimenId: String? = null
)

data class IdentifyExercise(
    val id: String,
    val specimenId: String,
    val difficulty: Difficulty,
    val prompt: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText,
    val hint: LocalizedText
)

data class LabelTarget(
    val pinId: String,
    val number: Int,
    val correctOption: LocalizedText,
    val latinTerm: String
)

data class LabelExercise(
    val id: String,
    val specimenId: String,
    val title: LocalizedText,
    val instruction: LocalizedText,
    val targets: List<LabelTarget>,
    val distractorOptions: List<LocalizedText> = emptyList()
)

data class MatchPairItem(
    val id: String,
    val structure: LocalizedText,
    val functionDesc: LocalizedText,
    val latinTerm: String
)

data class CompareExercise(
    val id: String,
    val specimenAId: String,
    val specimenBId: String,
    val difficulty: Difficulty,
    val prompt: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText
)

data class ScavengerClue(
    val id: String,
    val specimenId: String,
    val targetPinId: String,
    val clue: LocalizedText,
    val explanation: LocalizedText
)

data class GlossaryEntry(
    val id: String,
    val term: LocalizedText,
    val latinTerm: String,
    val category: HistologyCategory,
    val definition: LocalizedText
)

data class FlashcardItem(
    val id: String,
    val category: HistologyCategory,
    val front: LocalizedText,
    val latinTerm: String,
    val back: LocalizedText
)

data class QuizResultRecord(
    val categoryId: String,
    val correct: Int,
    val total: Int,
    val timestampMs: Long,
    val examMode: String = "quiz"
)

data class RecentStudyItem(
    val id: String,
    val type: String, // "topic", "specimen", "quiz", "label", "identify", "game"
    val timestampMs: Long
)

data class ProgressState(
    val completedTopicIds: Set<String> = emptySet(),
    val completedIdentifyIds: Set<String> = emptySet(),
    val completedLabelIds: Set<String> = emptySet(),
    val completedGameIds: Set<String> = emptySet(),
    val quizHistory: List<QuizResultRecord> = emptyList(),
    val totalQuestionsAnswered: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val totalXp: Int = 0,
    val bestTimedExamScore: Int = 0,
    val recentItems: List<RecentStudyItem> = emptyList()
) {
    val level: Int get() = 1 + (totalXp / 150)
    val xpInCurrentLevel: Int get() = totalXp % 150
}

enum class AppDestination {
    HOME,
    LEARN,
    TOPIC_DETAIL,
    MICROSCOPE,
    PRACTICE,
    PROGRESS,
    RESOURCES,
    SETTINGS
}

enum class StudyMode {
    QUICK_REVIEW,
    COMPLETE_MATERIAL
}

enum class PracticeTab(val title: LocalizedText) {
    IDENTIFY(LocalizedText("Identify", "Aniqlash", "Определение")),
    LABEL(LocalizedText("Label", "Belgilash", "Маркировка")),
    QUIZ(LocalizedText("Exam & Quiz", "Test va imtihon", "Тест и экзамен")),
    FIND_FEATURE(LocalizedText("Find Feature", "Tuzilmani topish", "Найти структуру")),
    IDENTIFY_CELL(LocalizedText("Identify Cell", "Hujayrani topish", "Определить клетку")),
    MATCH(LocalizedText("Match", "Moslashtirish", "Соответствия")),
    COMPARE(LocalizedText("Compare", "Solishtirish", "Сравнение")),
    SCAVENGER(LocalizedText("Scavenger Hunt", "Mikro-qidiruv", "Поиск по признакам")),
    TIMED_EXAM(LocalizedText("Timed Exam", "Vaqtli imtihon", "Экзамен на время")),
    MISTAKES(LocalizedText("Mistakes", "Xatolar tahlili", "Разбор ошибок"))
}

enum class ResourceTab(val title: LocalizedText) {
    GLOSSARY(LocalizedText("Glossary", "Lugʻat", "Глоссарий")),
    FLASHCARDS(LocalizedText("Flashcards", "Kartochkalar", "Флеш-карты")),
    IMAGE_LIBRARY(LocalizedText("Image Atlas", "Tasvirlar atlasi", "Атлас препаратов")),
    NOTEBOOK(LocalizedText("Lab Notebook", "Lab daftar", "Лаб. тетрадь")),
    SAVED(LocalizedText("Saved & Offline", "Saqlangan / Oflayn", "Сохранённые / Офлайн"))
}

enum class MicroscopeObjective(val label: String, val zoomValue: Float, val numericAperture: String) {
    X4("4×", 1.0f, "0.10"),
    X10("10×", 1.6f, "0.25"),
    X20("20×", 2.4f, "0.40"),
    X40("40×", 3.6f, "0.65"),
    X100("100× Oil", 4.8f, "1.25")
}
