package com.example.model

enum class AppLanguage(val code: String, val label: String) {
    EN("en", "EN"),
    UZ("uz", "UZ")
}

data class LocalizedText(
    val en: String,
    val uz: String
) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.UZ) uz else en
}

enum class Difficulty(val label: LocalizedText) {
    BEGINNER(LocalizedText("Beginner", "Boshlangʻich")),
    INTERMEDIATE(LocalizedText("Intermediate", "Oʻrta")),
    ADVANCED(LocalizedText("Advanced", "Yuqori"))
}

enum class HistologyCategory(
    val id: String,
    val code: String,
    val title: LocalizedText,
    val latinTitle: String,
    val shortSummary: LocalizedText
) {
    EPITHELIAL(
        id = "epithelial",
        code = "CAT-01",
        title = LocalizedText("Epithelial Tissue", "Epitelial toʻqima"),
        latinTitle = "Textus epithelialis",
        shortSummary = LocalizedText(
            "Polarized cell sheets lining cavities and forming glands.",
            "Boʻshliqlarni qoplovchi va bezlarni hosil qiluvchi qutblangan hujayra qatlamlari."
        )
    ),
    CONNECTIVE(
        id = "connective",
        code = "CAT-02",
        title = LocalizedText("Connective Tissue", "Biriktiruvchi toʻqima"),
        latinTitle = "Textus connectivus",
        shortSummary = LocalizedText(
            "Structural matrix rich in collagen, elastic fibers, and fibroblasts.",
            "Kollagen, elastik tolalar va fibroblastlarga boy tayanch matritsa."
        )
    ),
    CARTILAGE_BONE(
        id = "cartilage_bone",
        code = "CAT-03",
        title = LocalizedText("Cartilage & Bone", "Togʻay va suyak"),
        latinTitle = "Textus cartilagineus et osseus",
        shortSummary = LocalizedText(
            "Specialized load-bearing skeletal tissues with firm matrices.",
            "Mustahkam matritsaga ega ixtisoslashgan tayanch skelet toʻqimalari."
        )
    ),
    BLOOD(
        id = "blood",
        code = "CAT-04",
        title = LocalizedText("Blood", "Qon"),
        latinTitle = "Sanguis",
        shortSummary = LocalizedText(
            "Fluid connective tissue carrying erythrocytes, leukocytes, and platelets.",
            "Eritrotsitlar, leykotsitlar va trombotsitlarni tashuvchi suyuq biriktiruvchi toʻqima."
        )
    ),
    MUSCLE(
        id = "muscle",
        code = "CAT-05",
        title = LocalizedText("Muscle Tissue", "Muskul toʻqimasi"),
        latinTitle = "Textus muscularis",
        shortSummary = LocalizedText(
            "Contractile fibers specialized for locomotion, heartbeat, and propulsion.",
            "Harakat, yurak qisqarishi va ichki aʼzolar peristaltikasiga moslashgan tolalar."
        )
    ),
    NERVOUS(
        id = "nervous",
        code = "CAT-06",
        title = LocalizedText("Nervous Tissue", "Nerv toʻqimasi"),
        latinTitle = "Textus nervosus",
        shortSummary = LocalizedText(
            "Excitable neurons and supporting neuroglia for signal transmission.",
            "Signal uzatish uchun qoʻzgʻaluvchan neyronlar va tayanch neyrogliya hujayralari."
        )
    ),
    CARDIOVASCULAR(
        id = "cardiovascular",
        code = "CAT-07",
        title = LocalizedText("Cardiovascular System", "Yurak-qon tomir tizimi"),
        latinTitle = "Systema cardiovasculare",
        shortSummary = LocalizedText(
            "Layered vascular walls governing circulation and pressure regulation.",
            "Qon aylanishi va bosimni boshqaruvchi qatlamli tomir devorlari."
        )
    ),
    DIGESTIVE(
        id = "digestive",
        code = "CAT-08",
        title = LocalizedText("Digestive System", "Hazm qilish tizimi"),
        latinTitle = "Systema digestorium",
        shortSummary = LocalizedText(
            "Villi, crypts, and four mucosal-to-serosal wall layers.",
            "Vorsinkalar, kriptalar va shilliq qavatdan serozagacha boʻlgan toʻrt devor qatlami."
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
    SCHEMATIC_INTESTINE
}

data class AnnotationPin(
    val id: String,
    val number: Int,
    val xFraction: Float, // 0f..1f horizontal position inside specimen frame
    val yFraction: Float, // 0f..1f vertical position inside specimen frame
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
    val explanation: LocalizedText
)

data class IdentifyExercise(
    val id: String,
    val specimenId: String,
    val difficulty: Difficulty,
    val prompt: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText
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

data class QuizResultRecord(
    val categoryId: String,
    val correct: Int,
    val total: Int,
    val timestampMs: Long
)

data class RecentStudyItem(
    val id: String,
    val type: String, // "topic", "specimen", "quiz", "label", "identify"
    val timestampMs: Long
)

data class ProgressState(
    val completedTopicIds: Set<String> = emptySet(),
    val completedIdentifyIds: Set<String> = emptySet(),
    val completedLabelIds: Set<String> = emptySet(),
    val quizHistory: List<QuizResultRecord> = emptyList(),
    val totalQuestionsAnswered: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val recentItems: List<RecentStudyItem> = emptyList()
)

enum class AppDestination {
    HOME,
    LEARN,
    TOPIC_DETAIL,
    MICROSCOPE,
    PRACTICE,
    PROGRESS
}

enum class PracticeTab(val title: LocalizedText) {
    IDENTIFY(LocalizedText("Identify", "Aniqlash")),
    LABEL(LocalizedText("Label", "Belgilash")),
    QUIZ(LocalizedText("Quiz", "Test"))
}
