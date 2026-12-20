package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.FlashOn
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.OfflinePin
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.SpecimenCatalog
import com.example.data.TopicLibraryDataPart2
import com.example.data.curriculum.CompleteChaptersPart2
import com.example.model.AppLanguage
import com.example.model.ComparisonTable
import com.example.model.HistologyCategory
import com.example.model.QuickCheckQuestion
import com.example.model.StudyMode
import com.example.ui.components.CodePill
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SectionDotHeader
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoAmber
import com.example.ui.theme.HistoAmberContainer
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoError
import com.example.ui.theme.HistoErrorContainer
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoSuccess
import com.example.ui.theme.HistoSuccessContainer
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import kotlinx.coroutines.launch

@Composable
fun TopicDetailScreen(
    language: AppLanguage,
    category: HistologyCategory,
    studyMode: StudyMode,
    isCompleted: Boolean,
    isBookmarked: Boolean = false,
    isDownloaded: Boolean = false,
    onSelectStudyMode: (StudyMode) -> Unit,
    onToggleComplete: () -> Unit,
    onToggleBookmark: () -> Unit = {},
    onToggleDownload: () -> Unit = {},
    onSaveNote: (title: String, body: String) -> Unit = { _, _ -> },
    onOpenMicroscope: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val strings = BilingualStrings.of(language)
    val topic = remember(category) { TopicLibraryDataPart2.findByCategory(category) }
    val chapter = remember(category) { CompleteChaptersPart2.get(category) }
    val specimen = remember(topic.primarySpecimenId) { SpecimenCatalog.findById(topic.primarySpecimenId) }

    var selectedCheckOption by remember(category) { mutableStateOf<Int?>(null) }
    val chapterExamSelections = remember(category) { mutableStateMapOf<Int, Int>() }
    var tocFilter by remember(category) { mutableStateOf("") }
    var showNoteDialog by remember { mutableStateOf(false) }
    var noteTitle by remember { mutableStateOf("") }
    var noteBody by remember { mutableStateOf("") }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    if (showNoteDialog) {
        AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = { Text(strings.addNoteLabel, color = HistoNavy) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(category.title.get(language), style = MaterialTheme.typography.bodySmall, color = HistoTealDark)
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        placeholder = { Text(strings.noteTitleHint) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("topic_note_title_input")
                    )
                    OutlinedTextField(
                        value = noteBody,
                        onValueChange = { noteBody = it },
                        placeholder = { Text(strings.noteBodyHint) },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("topic_note_body_input")
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (noteBody.isNotBlank()) {
                            onSaveNote(noteTitle.ifBlank { category.title.get(language) }, noteBody)
                        }
                        noteTitle = ""
                        noteBody = ""
                        showNoteDialog = false
                    },
                    modifier = Modifier.testTag("topic_note_save_btn")
                ) {
                    Text(strings.saveLabel, color = HistoTealDark)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNoteDialog = false }) { Text(strings.cancel) }
            }
        )
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Block + Actions
        item {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CodePill(code = category.code)
                    SampleAttributionPill(
                        text = if (specimen.isRenderedMicrograph) strings.micrographBadge else strings.schematicBadge
                    )
                    Surface(shape = RoundedCornerShape(8.dp), color = HistoSoftGray) {
                        Text(
                            text = "v${chapter.version} • ${chapter.readMinutes} ${strings.readTimeSuffix}",
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoNavy,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = category.title.get(language),
                    style = MaterialTheme.typography.displaySmall,
                    color = HistoNavy
                )
                Text(
                    text = category.latinTitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                    color = HistoTealDark
                )
                Spacer(modifier = Modifier.height(14.dp))

                // Prominent TWO SEPARATE STUDY MODES buttons
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val stackModes = maxWidth < 380.dp
                    if (stackModes) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            StudyModeButton(
                                label = strings.quickReviewBtn,
                                selected = studyMode == StudyMode.QUICK_REVIEW,
                                icon = Icons.Outlined.FlashOn,
                                testTag = "study_mode_quick_btn",
                                onClick = { onSelectStudyMode(StudyMode.QUICK_REVIEW) },
                                modifier = Modifier.fillMaxWidth()
                            )
                            StudyModeButton(
                                label = strings.completeMaterialBtn,
                                selected = studyMode == StudyMode.COMPLETE_MATERIAL,
                                icon = Icons.Outlined.MenuBook,
                                testTag = "study_mode_complete_btn",
                                onClick = { onSelectStudyMode(StudyMode.COMPLETE_MATERIAL) },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StudyModeButton(
                                label = strings.quickReviewBtn,
                                selected = studyMode == StudyMode.QUICK_REVIEW,
                                icon = Icons.Outlined.FlashOn,
                                testTag = "study_mode_quick_btn",
                                onClick = { onSelectStudyMode(StudyMode.QUICK_REVIEW) },
                                modifier = Modifier.weight(1f)
                            )
                            StudyModeButton(
                                label = strings.completeMaterialBtn,
                                selected = studyMode == StudyMode.COMPLETE_MATERIAL,
                                icon = Icons.Outlined.MenuBook,
                                testTag = "study_mode_complete_btn",
                                onClick = { onSelectStudyMode(StudyMode.COMPLETE_MATERIAL) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Action Row: Open Microscope & Mark Complete
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val stackVertically = maxWidth < 400.dp
                    if (stackVertically) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onOpenMicroscope(specimen.id) },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("topic_open_microscope_btn"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                            ) {
                                Icon(Icons.Outlined.Biotech, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.openInMicroscope, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onToggleComplete,
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("topic_mark_complete_btn"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.2.dp, if (isCompleted) HistoSuccess else HistoBorder),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isCompleted) HistoSuccessContainer else Color.White,
                                    contentColor = if (isCompleted) HistoSuccess else HistoNavy
                                )
                            ) {
                                Icon(
                                    if (isCompleted) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isCompleted) strings.completedBadge else strings.markComplete, maxLines = 1)
                            }
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { onOpenMicroscope(specimen.id) },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("topic_open_microscope_btn"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                            ) {
                                Icon(Icons.Outlined.Biotech, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.openInMicroscope, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onToggleComplete,
                                modifier = Modifier.height(48.dp).testTag("topic_mark_complete_btn"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.2.dp, if (isCompleted) HistoSuccess else HistoBorder),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isCompleted) HistoSuccessContainer else Color.White,
                                    contentColor = if (isCompleted) HistoSuccess else HistoNavy
                                )
                            ) {
                                Icon(
                                    if (isCompleted) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isCompleted) strings.completedBadge else strings.markComplete, maxLines = 1)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Utility Chips: Bookmark, Offline Download, Lab Note
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = isBookmarked,
                        onClick = onToggleBookmark,
                        label = { Text(if (isBookmarked) strings.bookmarkedLabel else strings.bookmarkLabel) },
                        leadingIcon = {
                            Icon(
                                if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("topic_bookmark_btn")
                    )
                    FilterChip(
                        selected = isDownloaded,
                        onClick = onToggleDownload,
                        label = { Text(if (isDownloaded) strings.downloadedOffline else strings.downloadOffline) },
                        leadingIcon = {
                            Icon(
                                if (isDownloaded) Icons.Outlined.OfflinePin else Icons.Outlined.Download,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("topic_download_btn")
                    )
                    FilterChip(
                        selected = false,
                        onClick = { showNoteDialog = true },
                        label = { Text(strings.addNoteLabel) },
                        leadingIcon = {
                            Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        modifier = Modifier.testTag("topic_add_note_btn")
                    )
                }
            }
        }

        // Specimen Preview Card
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                            .clickable { onOpenMicroscope(specimen.id) }
                    ) {
                        SpecimenVisual(
                            visualType = specimen.visualType,
                            contentDescription = specimen.title.get(language),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(specimen.title.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy)
                        Text(
                            text = "${specimen.stain.get(language)} • ${specimen.baseMagnification}",
                            style = MaterialTheme.typography.bodySmall,
                            color = HistoTealDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = specimen.sourceAttribution.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = HistoMutedText
                        )
                    }
                }
            }
        }

        if (studyMode == StudyMode.QUICK_REVIEW) {
            // ===== QUICK REVIEW MODE =====
            item {
                TopicCardSection(title = strings.introHeading) {
                    Text(topic.introduction.get(language), style = MaterialTheme.typography.bodyLarge)
                }
            }
            item {
                TopicCardSection(title = strings.hierarchyTitle) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        HierarchyRow(strings.hierarchyTissue, topic.hierarchy.tissue.get(language))
                        HorizontalDivider(color = HistoSoftGray)
                        HierarchyRow(strings.hierarchyCell, topic.hierarchy.cell.get(language))
                        HorizontalDivider(color = HistoSoftGray)
                        HierarchyRow(strings.hierarchyMatrix, topic.hierarchy.matrix.get(language))
                        HorizontalDivider(color = HistoSoftGray)
                        HierarchyRow(strings.hierarchyStructure, topic.hierarchy.structure.get(language))
                        HorizontalDivider(color = HistoSoftGray)
                        HierarchyRow(strings.hierarchyOrgan, topic.hierarchy.organ.get(language))
                    }
                }
            }
            item { BulletCardSection(strings.classificationHeading, topic.classification.map { it.get(language) }) }
            item { BulletCardSection(strings.characteristicsHeading, topic.characteristics.map { it.get(language) }) }
            item { BulletCardSection(strings.cellsHeading, topic.mainCellTypes.map { it.get(language) }) }
            item { BulletCardSection(strings.structuresHeading, topic.importantStructures.map { it.get(language) }) }
            item { BulletCardSection(strings.functionsHeading, topic.functions.map { it.get(language) }) }
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = HistoTealSoft.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, HistoTeal.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Lightbulb, contentDescription = null, tint = HistoTealDark, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(strings.tipsHeading, style = MaterialTheme.typography.titleMedium, color = HistoNavy)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        topic.identificationTips.forEach { tip ->
                            Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                Text("• ", color = HistoTealDark, fontWeight = FontWeight.Bold)
                                Text(tip.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                            }
                        }
                    }
                }
            }
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = HistoAmberContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, HistoAmber.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(strings.examFactsHeading, style = MaterialTheme.typography.titleMedium, color = HistoNavy)
                        Spacer(modifier = Modifier.height(8.dp))
                        topic.examFacts.forEach { fact ->
                            Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                Text("★ ", color = HistoAmber)
                                Text(fact.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                            }
                        }
                    }
                }
            }
            item {
                InlineQuestionCard(
                    title = strings.quickCheckTitle,
                    question = topic.quickCheck,
                    language = language,
                    selectedOption = selectedCheckOption,
                    optionTagPrefix = "topic_qc_option_",
                    onSelectOption = { selectedCheckOption = it },
                    onReset = { selectedCheckOption = null }
                )
            }
        } else {
            // ===== COMPLETE STUDY MATERIAL MODE =====
            item {
                val tocEntries = remember(chapter, language, tocFilter) {
                    val q = tocFilter.trim().lowercase()
                    chapter.sections.mapIndexed { idx, s -> idx to s }.filter { (_, s) ->
                        q.isBlank() || s.heading.get(language).lowercase().contains(q)
                    }
                }
                TopicCardSection(title = strings.tocTitle) {
                    OutlinedTextField(
                        value = tocFilter,
                        onValueChange = { tocFilter = it },
                        placeholder = { Text(strings.searchHint) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("toc_search_input"),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        tocEntries.forEach { (idx, section) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        // Items: 0 header, 1 preview, 2 toc, 3 embryology, 4.. sections
                                        coroutineScope.launch { listState.animateScrollToItem(4 + idx) }
                                    }
                                    .padding(horizontal = 8.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${idx + 1}. ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = HistoTealDark
                                )
                                Text(
                                    text = section.heading.get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = HistoNavy
                                )
                            }
                        }
                    }
                }
            }

            item {
                TopicCardSection(title = strings.embryologyHeading) {
                    Text(chapter.embryology.get(language), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                }
            }

            chapter.sections.forEach { section ->
                item(key = "sec_${section.id}") {
                    TopicCardSection(title = section.heading.get(language)) {
                        Text(section.body.get(language), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                        if (section.bullets.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                section.bullets.forEach { b ->
                                    Row(verticalAlignment = Alignment.Top) {
                                        Box(
                                            modifier = Modifier.padding(top = 8.dp).size(5.dp).clip(CircleShape).background(HistoTeal)
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(b.get(language), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                ComparisonTableCard(
                    title = strings.comparisonHeading,
                    table = chapter.comparisonTable,
                    language = language
                )
            }

            item { BulletCardSection(strings.clinicalHeading, chapter.clinicalCorrelations.map { it.get(language) }) }
            item { BulletCardSection(strings.pathologyHeading, chapter.pathologyNotes.map { it.get(language) }) }
            item { BulletCardSection(strings.labObsHeading, chapter.labObservations.map { it.get(language) }) }

            chapter.examQuestions.forEachIndexed { qIdx, q ->
                item(key = "chap_q_$qIdx") {
                    InlineQuestionCard(
                        title = "${strings.chapterExamTitle} #${qIdx + 1}",
                        question = q,
                        language = language,
                        selectedOption = chapterExamSelections[qIdx],
                        optionTagPrefix = "chapter_q_${qIdx}_opt_",
                        onSelectOption = { chapterExamSelections[qIdx] = it },
                        onReset = { chapterExamSelections.remove(qIdx) }
                    )
                }
            }

            item {
                TopicCardSection(title = strings.referencesHeading) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        chapter.references.forEachIndexed { idx, ref ->
                            Text(
                                text = "[${idx + 1}] $ref",
                                style = MaterialTheme.typography.bodySmall,
                                color = HistoMutedText
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun StudyModeButton(
    label: String,
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(50.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) HistoTeal else Color.White,
        border = BorderStroke(1.5.dp, if (selected) HistoTealDark else HistoBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else HistoNavy,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) Color.White else HistoNavy,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun ComparisonTableCard(
    title: String,
    table: ComparisonTable,
    language: AppLanguage
) {
    TopicCardSection(title = title) {
        Text(
            text = table.title.get(language),
            style = MaterialTheme.typography.titleSmall,
            color = HistoTealDark
        )
        Spacer(modifier = Modifier.height(10.dp))
        Column(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
            Row(
                modifier = Modifier
                    .background(HistoNavy, RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                    .padding(vertical = 8.dp, horizontal = 10.dp)
            ) {
                table.headers.forEach { header ->
                    Text(
                        text = header.get(language),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.width(120.dp).padding(end = 8.dp)
                    )
                }
            }
            table.rows.forEachIndexed { idx, row ->
                Row(
                    modifier = Modifier
                        .background(if (idx % 2 == 0) HistoWarmWhite else Color.White)
                        .padding(vertical = 8.dp, horizontal = 10.dp)
                ) {
                    Text(row.feature.get(language), style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = HistoNavy, modifier = Modifier.width(120.dp).padding(end = 8.dp))
                    Text(row.colA.get(language), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.width(120.dp).padding(end = 8.dp))
                    Text(row.colB.get(language), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.width(120.dp).padding(end = 8.dp))
                    row.colC?.let {
                        Text(it.get(language), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.width(120.dp).padding(end = 8.dp))
                    }
                }
                HorizontalDivider(color = HistoSoftGray)
            }
        }
    }
}

@Composable
private fun InlineQuestionCard(
    title: String,
    question: QuickCheckQuestion,
    language: AppLanguage,
    selectedOption: Int?,
    optionTagPrefix: String,
    onSelectOption: (Int) -> Unit,
    onReset: () -> Unit
) {
    val strings = BilingualStrings.of(language)
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, HistoBorder)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            SectionDotHeader(title = title)
            Spacer(modifier = Modifier.height(10.dp))
            Text(question.prompt.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy)
            Spacer(modifier = Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { idx, option ->
                    val answered = selectedOption != null
                    val isSelected = selectedOption == idx
                    val isCorrect = idx == question.correctIndex
                    val bg = when {
                        answered && isCorrect -> HistoSuccessContainer
                        answered && isSelected && !isCorrect -> HistoErrorContainer
                        else -> HistoWarmWhite
                    }
                    val borderColor = when {
                        answered && isCorrect -> HistoSuccess
                        answered && isSelected && !isCorrect -> HistoError
                        else -> HistoBorder
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !answered) { onSelectOption(idx) }
                            .testTag("$optionTagPrefix$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        border = BorderStroke(1.dp, borderColor)
                    ) {
                        Text(
                            text = option.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = HistoNavy,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        )
                    }
                }
            }
            if (selectedOption != null) {
                val correct = selectedOption == question.correctIndex
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (correct) HistoSuccessContainer else HistoErrorContainer
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (correct) strings.correctLabel else strings.incorrectLabel,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (correct) HistoSuccess else HistoError
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(question.explanation.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(onClick = onReset, shape = RoundedCornerShape(10.dp)) {
                    Text(strings.tryAgain)
                }
            }
        }
    }
}

@Composable
private fun TopicCardSection(title: String, content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, HistoSoftGray)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            SectionDotHeader(title = title)
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun BulletCardSection(title: String, items: List<String>) {
    TopicCardSection(title = title) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items.forEach { line ->
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(HistoTeal)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = line,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun HierarchyRow(label: String, value: String) {
    Column {
        Text(text = label.uppercase(), style = MaterialTheme.typography.labelSmall, color = HistoTealDark)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
    }
}
