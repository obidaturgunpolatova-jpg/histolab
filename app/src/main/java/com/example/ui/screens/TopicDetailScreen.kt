package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.ui.components.CodePill
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SectionDotHeader
import com.example.ui.components.SpecimenVisual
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

@Composable
fun TopicDetailScreen(
    language: AppLanguage,
    category: HistologyCategory,
    isCompleted: Boolean,
    onToggleComplete: () -> Unit,
    onOpenMicroscope: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val strings = BilingualStrings.of(language)
    val topic = remember(category) { TopicLibraryDataPart2.findByCategory(category) }
    val specimen = remember(topic.primarySpecimenId) { SpecimenCatalog.findById(topic.primarySpecimenId) }

    var selectedCheckOption by remember(category) { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Header Block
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

                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val stackVertically = maxWidth < 400.dp
                    if (stackVertically) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onOpenMicroscope(specimen.id) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("topic_open_microscope_btn"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Biotech,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.openInMicroscope, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onToggleComplete,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("topic_mark_complete_btn"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(
                                    1.2.dp,
                                    if (isCompleted) HistoSuccess else HistoBorder
                                ),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isCompleted) HistoSuccessContainer else Color.White,
                                    contentColor = if (isCompleted) HistoSuccess else HistoNavy
                                )
                            ) {
                                Icon(
                                    imageVector = if (isCompleted) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isCompleted) strings.completedBadge else strings.markComplete,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    maxLines = 1
                                )
                            }
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { onOpenMicroscope(specimen.id) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("topic_open_microscope_btn"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Biotech,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.openInMicroscope, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onToggleComplete,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("topic_mark_complete_btn"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(
                                    1.2.dp,
                                    if (isCompleted) HistoSuccess else HistoBorder
                                ),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isCompleted) HistoSuccessContainer else Color.White,
                                    contentColor = if (isCompleted) HistoSuccess else HistoNavy
                                )
                            ) {
                                Icon(
                                    imageVector = if (isCompleted) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isCompleted) strings.completedBadge else strings.markComplete,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    maxLines = 1
                                )
                            }
                        }
                    }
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
                        Text(
                            text = specimen.title.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = HistoNavy
                        )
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

        // Introduction
        item {
            TopicCardSection(title = strings.sectionIntro) {
                Text(
                    text = topic.introduction.get(language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Explicit Tissue / Cell / Matrix / Structure / Organ Hierarchy
        item {
            TopicCardSection(title = strings.sectionHierarchy) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    HierarchyRow(strings.labelTissue, topic.hierarchy.tissue.get(language))
                    HorizontalDivider(color = HistoSoftGray)
                    HierarchyRow(strings.labelCell, topic.hierarchy.cell.get(language))
                    HorizontalDivider(color = HistoSoftGray)
                    HierarchyRow(strings.labelMatrix, topic.hierarchy.matrix.get(language))
                    HorizontalDivider(color = HistoSoftGray)
                    HierarchyRow(strings.labelStructure, topic.hierarchy.structure.get(language))
                    HorizontalDivider(color = HistoSoftGray)
                    HierarchyRow(strings.labelOrgan, topic.hierarchy.organ.get(language))
                }
            }
        }

        // Classification
        item {
            BulletCardSection(
                title = strings.sectionClassification,
                items = topic.classification.map { it.get(language) }
            )
        }

        // Characteristics
        item {
            BulletCardSection(
                title = strings.sectionCharacteristics,
                items = topic.characteristics.map { it.get(language) }
            )
        }

        // Main Cell Types & Important Structures
        item {
            BulletCardSection(
                title = strings.sectionCellTypes,
                items = topic.mainCellTypes.map { it.get(language) }
            )
        }

        item {
            BulletCardSection(
                title = strings.sectionStructures,
                items = topic.importantStructures.map { it.get(language) }
            )
        }

        item {
            BulletCardSection(
                title = strings.sectionFunctions,
                items = topic.functions.map { it.get(language) }
            )
        }

        // Identification Tips
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = HistoTealSoft.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, HistoTeal.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = HistoTealDark,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.sectionIdentificationTips,
                            style = MaterialTheme.typography.titleMedium,
                            color = HistoNavy
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    topic.identificationTips.forEach { tip ->
                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                            Text("• ", color = HistoTealDark, fontWeight = FontWeight.Bold)
                            Text(
                                text = tip.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = HistoNavy
                            )
                        }
                    }
                }
            }
        }

        // Quick Knowledge Check
        item {
            val check = topic.quickCheck
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    SectionDotHeader(title = strings.sectionQuickCheck)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = check.prompt.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = HistoNavy
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        check.options.forEachIndexed { idx, option ->
                            val answered = selectedCheckOption != null
                            val isSelected = selectedCheckOption == idx
                            val isCorrect = idx == check.correctIndex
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
                                    .clickable(enabled = !answered) { selectedCheckOption = idx }
                                    .testTag("topic_qc_option_$idx"),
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

                    if (selectedCheckOption != null) {
                        val correct = selectedCheckOption == check.correctIndex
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
                                Text(
                                    text = check.explanation.get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = HistoNavy
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { selectedCheckOption = null },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(strings.tryAgain)
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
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
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = HistoTealDark
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = HistoNavy
        )
    }
}
