package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.data.SpecimenCatalog
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.model.PracticeTab
import com.example.model.ProgressState
import com.example.ui.components.SectionDotHeader
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoError
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoSuccess
import com.example.ui.theme.HistoSuccessContainer
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProgressScreen(
    language: AppLanguage,
    progress: ProgressState,
    onOpenTopic: (HistologyCategory) -> Unit,
    onOpenSpecimen: (String) -> Unit,
    onOpenPractice: (PracticeTab) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    var showResetDialog by remember { mutableStateOf(false) }

    val totalTopics = HistologyCategory.entries.size
    val totalDrills = ExerciseCatalog.identifyExercises.size + ExerciseCatalog.labelExercises.size
    val doneDrills = progress.completedIdentifyIds.size + progress.completedLabelIds.size
    val accuracy = if (progress.totalQuestionsAnswered > 0) {
        (progress.totalCorrectAnswers * 100) / progress.totalQuestionsAnswered
    } else 0

    val overallFraction = remember(progress) {
        val topicPart = progress.completedTopicIds.size.toFloat() / totalTopics.toFloat()
        val drillPart = doneDrills.toFloat() / totalDrills.coerceAtLeast(1).toFloat()
        val quizPart = if (progress.totalQuestionsAnswered > 0) accuracy / 100f else 0f
        (topicPart * 0.4f + drillPart * 0.35f + quizPart * 0.25f).coerceIn(0f, 1f)
    }

    val dateFormatter = remember(language) {
        val locale = if (language == AppLanguage.UZ) Locale.forLanguageTag("uz-Latn-UZ") else Locale.US
        SimpleDateFormat("dd MMM, HH:mm", locale)
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(strings.resetConfirmTitle, style = MaterialTheme.typography.titleLarge) },
            text = { Text(strings.resetConfirmBody, style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = HistoError),
                    modifier = Modifier.testTag("confirm_reset_progress_btn")
                ) {
                    Text(strings.confirmReset)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column {
                Text(
                    text = strings.progressTitle,
                    style = MaterialTheme.typography.displaySmall,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.progressSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = HistoMutedText
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Outlined.LockOpen, contentDescription = null, tint = HistoTealDark, modifier = Modifier.size(14.dp))
                    Text(strings.localStorageNote, style = MaterialTheme.typography.labelSmall, color = HistoTealDark)
                }
            }
        }

        // Overall mastery hero card
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = HistoNavy
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column {
                            Text(
                                text = strings.overallProgress.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = HistoTeal
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${(overallFraction * 100).toInt()}%",
                                style = MaterialTheme.typography.displayLarge,
                                color = HistoWarmWhite
                            )
                        }
                        Surface(shape = RoundedCornerShape(10.dp), color = HistoTeal.copy(alpha = 0.2f)) {
                            Text(
                                text = "${progress.totalCorrectAnswers}/${progress.totalQuestionsAnswered} ✓",
                                style = MaterialTheme.typography.labelSmall,
                                color = HistoTeal,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    LinearProgressIndicator(
                        progress = { overallFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = HistoTeal,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatMiniTile(
                            value = "${progress.completedTopicIds.size}/$totalTopics",
                            label = strings.topicsCompleted,
                            modifier = Modifier.weight(1f)
                        )
                        StatMiniTile(
                            value = "$accuracy%",
                            label = strings.quizAccuracy,
                            modifier = Modifier.weight(1f)
                        )
                        StatMiniTile(
                            value = "$doneDrills/$totalDrills",
                            label = strings.activitiesDone,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Topic Completion List
        item {
            SectionDotHeader(title = strings.topicProgressSection)
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    HistologyCategory.entries.forEach { cat ->
                        val done = progress.completedTopicIds.contains(cat.id)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenTopic(cat) }
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (done) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                contentDescription = null,
                                tint = if (done) HistoSuccess else HistoBorder,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = cat.title.get(language),
                                style = MaterialTheme.typography.bodyLarge,
                                color = HistoNavy,
                                modifier = Modifier.weight(1f)
                            )
                            if (done) {
                                Surface(shape = RoundedCornerShape(6.dp), color = HistoSuccessContainer) {
                                    Text(
                                        strings.completedBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = HistoSuccess,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quiz History
        item {
            SectionDotHeader(title = strings.quizHistorySection)
            Spacer(modifier = Modifier.height(10.dp))
            if (progress.quizHistory.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Text(
                        text = strings.noHistoryYet,
                        style = MaterialTheme.typography.bodyMedium,
                        color = HistoMutedText,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    progress.quizHistory.take(6).forEach { rec ->
                        val catTitle = HistologyCategory.entries.find { it.id == rec.categoryId }?.title?.get(language)
                            ?: strings.allCategories
                        val pct = if (rec.total > 0) (rec.correct * 100) / rec.total else 0
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(catTitle, style = MaterialTheme.typography.titleSmall, color = HistoNavy)
                                    Text(
                                        text = dateFormatter.format(Date(rec.timestampMs)),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = HistoMutedText
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Surface(shape = RoundedCornerShape(8.dp), color = HistoTealSoft) {
                                    Text(
                                        text = "${rec.correct}/${rec.total} ($pct%)",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = HistoTealDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Recently Studied
        item {
            SectionDotHeader(title = strings.recentStudySection)
            Spacer(modifier = Modifier.height(10.dp))
            if (progress.recentItems.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Text(
                        text = strings.noRecentYet,
                        style = MaterialTheme.typography.bodyMedium,
                        color = HistoMutedText,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    progress.recentItems.take(6).forEach { recent ->
                        val title = when (recent.type) {
                            "topic" -> HistologyCategory.entries.find { it.id == recent.id }?.title?.get(language) ?: recent.id
                            "specimen" -> SpecimenCatalog.findById(recent.id).title.get(language)
                            "identify" -> strings.identifyTitle
                            "label" -> strings.labelTitle
                            else -> strings.quizTitle
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    when (recent.type) {
                                        "topic" -> HistologyCategory.entries.find { it.id == recent.id }?.let(onOpenTopic)
                                        "specimen" -> onOpenSpecimen(recent.id)
                                        "identify" -> onOpenPractice(PracticeTab.IDENTIFY)
                                        "label" -> onOpenPractice(PracticeTab.LABEL)
                                        else -> onOpenPractice(PracticeTab.QUIZ)
                                    }
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(HistoTeal)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = HistoNavy,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = dateFormatter.format(Date(recent.timestampMs)),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HistoMutedText
                                )
                            }
                        }
                    }
                }
            }
        }

        // Reset Button
        item {
            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("reset_progress_btn"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, HistoError.copy(alpha = 0.5f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = HistoError)
            ) {
                Icon(Icons.Outlined.DeleteOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.resetProgress)
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun StatMiniTile(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.1f)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = HistoWarmWhite
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = HistoWarmWhite.copy(alpha = 0.72f),
                maxLines = 2
            )
        }
    }
}
