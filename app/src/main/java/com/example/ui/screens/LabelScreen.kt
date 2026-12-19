package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.data.SpecimenCatalog
import com.example.model.AppLanguage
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
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LabelScreen(
    language: AppLanguage,
    completedLabelIds: Set<String>,
    onExerciseCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val exercises = ExerciseCatalog.labelExercises
    var selectedIdx by remember { mutableIntStateOf(0) }
    val exercise = exercises[selectedIdx.coerceIn(0, exercises.lastIndex)]
    val specimen = remember(exercise.specimenId) { SpecimenCatalog.findById(exercise.specimenId) }

    val assigned = remember(exercise.id) { mutableStateMapOf<String, String>() }
    var activePinId by remember(exercise.id) { mutableStateOf(exercise.targets.firstOrNull()?.pinId) }
    var submitted by remember(exercise.id) { mutableStateOf(false) }

    val optionPool = remember(exercise.id) {
        (exercise.targets.map { it.correctOption } + exercise.distractorOptions).shuffled(kotlin.random.Random(exercise.id.hashCode()))
    }

    val score = if (submitted) {
        exercise.targets.count { assigned[it.pinId] == it.correctOption.en }
    } else 0

    val density = LocalDensity.current

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = strings.labelTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.labelSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = HistoMutedText
                )
                Spacer(modifier = Modifier.height(10.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(exercises.size) { idx ->
                        val ex = exercises[idx]
                        val spec = SpecimenCatalog.findById(ex.specimenId)
                        val done = completedLabelIds.contains(ex.id)
                        FilterChip(
                            selected = idx == selectedIdx,
                            onClick = { selectedIdx = idx },
                            label = {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("${spec.code}  ${spec.category.title.get(language)}", maxLines = 1)
                                    if (done) {
                                        Icon(
                                            Icons.Outlined.CheckCircle,
                                            contentDescription = null,
                                            tint = if (idx == selectedIdx) HistoTeal else HistoSuccess,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HistoNavy,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("label_spec_chip_$idx")
                        )
                    }
                }
            }
        }

        // Specimen canvas with clickable numbered pins
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    ) {
                        val widthPx = with(density) { maxWidth.toPx() }
                        val heightPx = with(density) { maxHeight.toPx() }
                        val pinBoxPx = with(density) { 48.dp.toPx() }

                        SpecimenVisual(
                            visualType = specimen.visualType,
                            contentDescription = specimen.title.get(language),
                            contentScale = ContentScale.FillBounds
                        )

                        exercise.targets.forEach { target ->
                            val pin = specimen.annotations.find { it.id == target.pinId } ?: return@forEach
                            val chosenEn = assigned[target.pinId]
                            val isActive = activePinId == target.pinId
                            val isRight = chosenEn == target.correctOption.en

                            val pinBg = when {
                                submitted && isRight -> HistoSuccess
                                submitted && !isRight -> HistoError
                                isActive -> HistoTeal
                                chosenEn != null -> HistoNavy
                                else -> HistoNavy.copy(alpha = 0.85f)
                            }

                            Box(
                                modifier = Modifier
                                    .offset {
                                        IntOffset(
                                            (pin.xFraction * widthPx - pinBoxPx / 2f).roundToInt(),
                                            (pin.yFraction * heightPx - pinBoxPx / 2f).roundToInt()
                                        )
                                    }
                                    .minimumInteractiveComponentSize()
                                    .size(48.dp)
                                    .clickable { activePinId = target.pinId }
                                    .testTag("label_pin_${target.number}"),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = pinBg,
                                    border = BorderStroke(if (isActive) 3.dp else 2.dp, Color.White),
                                    shadowElevation = 4.dp,
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${target.number}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Text(
                        text = exercise.instruction.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = HistoMutedText,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        // Assignment picker for active marker (pre-submit)
        if (!submitted) {
            val activeTarget = exercise.targets.find { it.pinId == activePinId } ?: exercise.targets.first()
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, HistoTeal)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(HistoTeal),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${activeTarget.number}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "${strings.chooseStructureFor} #${activeTarget.number}",
                                style = MaterialTheme.typography.titleMedium,
                                color = HistoNavy
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            optionPool.forEachIndexed { optIdx, opt ->
                                val chosenHere = assigned[activeTarget.pinId] == opt.en
                                Surface(
                                    modifier = Modifier
                                        .clickable {
                                            assigned[activeTarget.pinId] = opt.en
                                            // Advance to next unassigned marker automatically for smooth UX
                                            val nextUnassigned = exercise.targets.firstOrNull { assigned[it.pinId] == null }
                                            if (nextUnassigned != null) activePinId = nextUnassigned.pinId
                                        }
                                        .testTag("label_option_$optIdx"),
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (chosenHere) HistoNavy else HistoWarmWhite,
                                    border = BorderStroke(1.dp, if (chosenHere) HistoNavy else HistoBorder)
                                ) {
                                    Text(
                                        text = opt.get(language),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (chosenHere) Color.White else HistoNavy,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Grading summary card
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (score == exercise.targets.size) HistoSuccessContainer else HistoTealSoft,
                    border = BorderStroke(1.dp, if (score == exercise.targets.size) HistoSuccess else HistoTeal)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = strings.labelScoreTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = HistoNavy
                            )
                            Text(
                                text = "$score / ${exercise.targets.size} ${strings.correctMatch.lowercase()}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = HistoTealDark
                            )
                        }
                        Text(
                            text = "${(score * 100) / exercise.targets.size}%",
                            style = MaterialTheme.typography.headlineLarge,
                            color = if (score == exercise.targets.size) HistoSuccess else HistoNavy
                        )
                    }
                }
            }
        }

        // Summary list of all markers
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                exercise.targets.forEach { target ->
                    val chosenEn = assigned[target.pinId]
                    val chosenText = optionPool.find { it.en == chosenEn }?.get(language)
                        ?: strings.unassigned
                    val isRight = chosenEn == target.correctOption.en
                    val isActive = !submitted && activePinId == target.pinId

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !submitted) { activePinId = target.pinId },
                        shape = RoundedCornerShape(12.dp),
                        color = when {
                            submitted && isRight -> HistoSuccessContainer
                            submitted && !isRight -> HistoErrorContainer
                            isActive -> HistoTealSoft
                            else -> Color.White
                        },
                        border = BorderStroke(
                            1.dp,
                            when {
                                submitted && isRight -> HistoSuccess
                                submitted && !isRight -> HistoError
                                isActive -> HistoTeal
                                else -> HistoSoftGray
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            submitted && isRight -> HistoSuccess
                                            submitted && !isRight -> HistoError
                                            else -> HistoNavy
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${target.number}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = chosenText,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = HistoNavy
                                )
                                if (submitted) {
                                    Text(
                                        text = if (isRight) {
                                            "${strings.correctMatch} • ${target.latinTerm}"
                                        } else {
                                            "${strings.wrongMatch} ${target.correctOption.get(language)} (${target.latinTerm})"
                                        },
                                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                        color = if (isRight) HistoSuccess else HistoError
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Submit / Reset Buttons
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (submitted) {
                    OutlinedButton(
                        onClick = {
                            assigned.clear()
                            submitted = false
                            activePinId = exercise.targets.firstOrNull()?.pinId
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("label_reset_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(strings.resetLabels)
                    }
                } else {
                    Button(
                        onClick = {
                            submitted = true
                            val finalScore = exercise.targets.count { assigned[it.pinId] == it.correctOption.en }
                            if (finalScore >= (exercise.targets.size - 1).coerceAtLeast(1)) {
                                onExerciseCompleted(exercise.id)
                            }
                        },
                        enabled = assigned.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("label_submit_btn"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                    ) {
                        Text(strings.submitLabels)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
