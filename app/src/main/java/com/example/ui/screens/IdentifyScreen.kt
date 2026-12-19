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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.ExerciseCatalog
import com.example.data.SpecimenCatalog
import com.example.model.AppLanguage
import com.example.model.Difficulty
import com.example.ui.components.DifficultyBadge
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
import com.example.ui.theme.HistoWarmWhite

@Composable
fun IdentifyScreen(
    language: AppLanguage,
    completedIdentifyIds: Set<String>,
    onExerciseCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    var difficultyFilter by remember { mutableStateOf<Difficulty?>(null) }
    val exercises = remember(difficultyFilter) {
        ExerciseCatalog.identifyExercises.filter {
            difficultyFilter == null || it.difficulty == difficultyFilter
        }
    }
    var currentIndex by remember(difficultyFilter) { mutableIntStateOf(0) }
    val exercise = exercises[currentIndex.coerceIn(0, exercises.lastIndex)]
    val specimen = remember(exercise.specimenId) { SpecimenCatalog.findById(exercise.specimenId) }

    var selectedOption by remember(exercise.id) { mutableStateOf<Int?>(null) }
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == exercise.correctIndex

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = strings.identifyTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.identifySubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = HistoMutedText
                )
                Spacer(modifier = Modifier.height(10.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = difficultyFilter == null,
                            onClick = { difficultyFilter = null },
                            label = { Text(strings.allLevels) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HistoNavy,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                    items(Difficulty.entries) { diff ->
                        FilterChip(
                            selected = difficultyFilter == diff,
                            onClick = { difficultyFilter = diff },
                            label = { Text(diff.label.get(language)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HistoNavy,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("identify_diff_${diff.name.lowercase()}")
                        )
                    }
                }
            }
        }

        // Blind specimen card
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
                    ) {
                        SpecimenVisual(
                            visualType = specimen.visualType,
                            contentDescription = strings.unknownSpecimenLabel,
                            contentScale = ContentScale.Crop
                        )
                        Surface(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(10.dp),
                            shape = RoundedCornerShape(8.dp),
                            color = HistoNavy.copy(alpha = 0.9f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                if (!isAnswered) {
                                    Icon(
                                        imageVector = Icons.Outlined.VisibilityOff,
                                        contentDescription = null,
                                        tint = HistoTeal,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "${strings.unknownSpecimenLabel}  ${currentIndex + 1}/${exercises.size}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White
                                    )
                                } else {
                                    Text(
                                        text = specimen.code,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = HistoTeal
                                    )
                                }
                            }
                        }
                        if (completedIdentifyIds.contains(exercise.id)) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = strings.completedBadge,
                                tint = HistoSuccess,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(10.dp)
                                    .size(22.dp)
                                    .background(Color.White, RoundedCornerShape(12.dp))
                            )
                        }
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DifficultyBadge(difficulty = exercise.difficulty, language = language)
                            Text(
                                text = specimen.stain.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = HistoMutedText
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isAnswered) specimen.title.get(language) else strings.revealHint,
                            style = if (isAnswered) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = if (isAnswered) HistoNavy else HistoTealDark
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = exercise.prompt.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Answer options
        item {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text(
                    text = strings.selectClassificationPrompt,
                    style = MaterialTheme.typography.titleSmall,
                    color = HistoNavy
                )
                exercise.options.forEachIndexed { idx, opt ->
                    val isOptSelected = selectedOption == idx
                    val isOptCorrect = idx == exercise.correctIndex
                    val bg = when {
                        isAnswered && isOptCorrect -> HistoSuccessContainer
                        isAnswered && isOptSelected && !isOptCorrect -> HistoErrorContainer
                        else -> Color.White
                    }
                    val border = when {
                        isAnswered && isOptCorrect -> HistoSuccess
                        isAnswered && isOptSelected && !isOptCorrect -> HistoError
                        else -> HistoBorder
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isAnswered) {
                                selectedOption = idx
                                if (idx == exercise.correctIndex) {
                                    onExerciseCompleted(exercise.id)
                                }
                            }
                            .testTag("identify_opt_$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        border = BorderStroke(1.2.dp, border)
                    ) {
                        Text(
                            text = opt.get(language),
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = if (isOptSelected) FontWeight.SemiBold else FontWeight.Normal),
                            color = HistoNavy,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                        )
                    }
                }
            }
        }

        // Feedback & explanation
        if (isAnswered) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isCorrect) HistoSuccessContainer else HistoErrorContainer,
                    border = BorderStroke(1.dp, if (isCorrect) HistoSuccess else HistoError)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (isCorrect) strings.correctLabel else strings.incorrectLabel,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isCorrect) HistoSuccess else HistoError
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.explanationLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoNavy
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = exercise.explanation.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = HistoNavy
                        )
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { selectedOption = null },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(strings.tryAgain)
                    }
                    Button(
                        onClick = {
                            currentIndex = (currentIndex + 1) % exercises.size
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("identify_next_btn"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                    ) {
                        Text(strings.nextSpecimen, maxLines = 1)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
