package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.FilterCenterFocus
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.FullscreenExit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Label
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.SpecimenCatalog
import com.example.model.AnnotationPin
import com.example.model.AppLanguage
import com.example.model.MicroscopeObjective
import com.example.model.Specimen
import com.example.ui.components.CodePill
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoAmber
import com.example.ui.theme.HistoAmberContainer
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun MicroscopeScreen(
    language: AppLanguage,
    selectedSpecimenId: String,
    defaultOcular: Boolean = true,
    defaultScaleBar: Boolean = true,
    showSimNotice: Boolean = true,
    isBookmarked: Boolean = false,
    onSelectSpecimen: (String) -> Unit,
    onToggleBookmark: () -> Unit = {},
    onSaveNote: (title: String, body: String) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val specimen = remember(selectedSpecimenId) { SpecimenCatalog.findById(selectedSpecimenId) }

    var selectedObjective by remember { mutableStateOf(MicroscopeObjective.X10) }
    var scale by remember { mutableFloatStateOf(1f) }
    val animatedScale by animateFloatAsState(targetValue = scale, animationSpec = tween(180), label = "scopeZoom")
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    var stageWidthPx by remember { mutableFloatStateOf(0f) }
    var stageHeightPx by remember { mutableFloatStateOf(0f) }

    var showAnnotations by remember { mutableStateOf(true) }
    var showReticle by remember { mutableStateOf(false) }
    var circularOcular by remember(defaultOcular) { mutableStateOf(defaultOcular) }
    var showOpticsPanel by remember { mutableStateOf(false) }
    var isFullscreen by remember { mutableStateOf(false) }
    var activePin by remember { mutableStateOf<AnnotationPin?>(null) }

    // Simulated optical controls
    var coarseFocus by remember { mutableFloatStateOf(0.5f) } // 0.5 = sharp
    var fineFocus by remember { mutableFloatStateOf(0.5f) } // 0.5 = sharp
    var brightness by remember { mutableFloatStateOf(0.55f) } // 0..1
    var illumination by remember { mutableFloatStateOf(0.6f) } // 0..1 warm/cool lamp
    var condenserIris by remember { mutableFloatStateOf(0.75f) } // 0.2..1

    var showNoteDialog by remember { mutableStateOf(false) }
    var noteTitle by remember { mutableStateOf("") }
    var noteBody by remember { mutableStateOf("") }

    val blurDp = remember(coarseFocus, fineFocus) {
        val coarseErr = abs(coarseFocus - 0.5f) * 14f
        val fineErr = abs(fineFocus - 0.5f) * 5f
        (coarseErr + fineErr).coerceIn(0f, 9f)
    }

    fun applyButtonZoom(targetScale: Float) {
        val clampedScale = targetScale.coerceIn(1f, 5f)
        val maxX = (stageWidthPx * (clampedScale - 1f)) / 2f
        val maxY = (stageHeightPx * (clampedScale - 1f)) / 2f
        scale = clampedScale
        offsetX = if (clampedScale <= 1.001f) 0f else offsetX.coerceIn(-maxX, maxX)
        offsetY = if (clampedScale <= 1.001f) 0f else offsetY.coerceIn(-maxY, maxY)
    }

    fun nudgeStage(dxFraction: Float, dyFraction: Float) {
        val activeScale = maxOf(scale, 1.0f)
        if (activeScale <= 1.01f) {
            applyButtonZoom(1.6f)
        }
        val effectiveScale = maxOf(scale, 1.6f)
        val maxX = (stageWidthPx * (effectiveScale - 1f)) / 2f
        val maxY = (stageHeightPx * (effectiveScale - 1f)) / 2f
        val stepX = stageWidthPx * 0.14f
        val stepY = stageHeightPx * 0.14f
        offsetX = (offsetX + dxFraction * stepX).coerceIn(-maxX, maxX)
        offsetY = (offsetY + dyFraction * stepY).coerceIn(-maxY, maxY)
    }

    fun resetOpticsAndView() {
        selectedObjective = MicroscopeObjective.X10
        scale = 1f
        offsetX = 0f
        offsetY = 0f
        coarseFocus = 0.5f
        fineFocus = 0.5f
        brightness = 0.55f
        illumination = 0.6f
        condenserIris = 0.75f
    }

    LaunchedEffect(selectedSpecimenId) {
        scale = 1f
        offsetX = 0f
        offsetY = 0f
        activePin = null
        coarseFocus = 0.5f
        fineFocus = 0.5f
    }

    // Estimated scale bar micrometers across 100dp
    val estBarMicrometers = remember(specimen.fieldWidthMicrometers, animatedScale) {
        val visibleWidth = specimen.fieldWidthMicrometers / animatedScale.coerceAtLeast(1f)
        val rawQuarter = visibleWidth * 0.25f
        when {
            rawQuarter >= 150 -> 200
            rawQuarter >= 75 -> 100
            rawQuarter >= 35 -> 50
            rawQuarter >= 15 -> 20
            rawQuarter >= 7 -> 10
            else -> 5
        }
    }

    if (showNoteDialog) {
        AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = { Text(strings.addNoteLabel, color = HistoNavy) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "${specimen.code} — ${specimen.title.get(language)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = HistoTealDark
                    )
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        placeholder = { Text(strings.noteTitleHint) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("scope_note_title_input")
                    )
                    OutlinedTextField(
                        value = noteBody,
                        onValueChange = { noteBody = it },
                        placeholder = { Text(strings.noteBodyHint) },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("scope_note_body_input")
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (noteBody.isNotBlank()) {
                            onSaveNote(
                                noteTitle.ifBlank { specimen.title.get(language) },
                                noteBody
                            )
                        }
                        noteTitle = ""
                        noteBody = ""
                        showNoteDialog = false
                    },
                    modifier = Modifier.testTag("scope_note_save_btn")
                ) {
                    Text(strings.saveLabel, color = HistoTealDark)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNoteDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (isFullscreen) {
        BackHandler { isFullscreen = false }
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFF0A1420))
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 64.dp),
                contentAlignment = Alignment.Center
            ) {
                val fitByWidth = maxWidth * 0.75f <= maxHeight
                val stageModifier = if (fitByWidth) {
                    Modifier.fillMaxWidth().aspectRatio(4f / 3f)
                } else {
                    Modifier.fillMaxHeight(0.96f).aspectRatio(4f / 3f, matchHeightConstraintsFirst = true)
                }
                MicroscopeStage(
                    specimen = specimen,
                    language = language,
                    scale = animatedScale,
                    rawScale = scale,
                    offsetX = offsetX,
                    offsetY = offsetY,
                    showAnnotations = showAnnotations,
                    showReticle = showReticle,
                    circularOcular = circularOcular,
                    showScaleBar = defaultScaleBar,
                    estBarMicrometers = estBarMicrometers,
                    estBarLabel = strings.scaleBarEstimated,
                    blurDp = blurDp,
                    brightness = brightness,
                    illumination = illumination,
                    condenserIris = condenserIris,
                    activePinId = activePin?.id,
                    onStageSizeChanged = { w, h -> stageWidthPx = w; stageHeightPx = h },
                    onTransform = { newScale, newX, newY ->
                        scale = newScale
                        offsetX = newX
                        offsetY = newY
                    },
                    onPinClick = { pin -> activePin = if (activePin?.id == pin.id) null else pin },
                    modifier = stageModifier
                )
            }

            // Fullscreen Top Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = HistoNavy.copy(alpha = 0.88f)
                ) {
                    Text(
                        text = "${specimen.code} • ${selectedObjective.label} • ${String.format(Locale.US, "%.1f×", scale)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = HistoWarmWhite,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                IconButton(
                    onClick = { isFullscreen = false },
                    modifier = Modifier
                        .background(HistoNavy.copy(alpha = 0.9f), CircleShape)
                        .testTag("scope_exit_fullscreen_btn")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.FullscreenExit,
                        contentDescription = strings.exitFullscreen,
                        tint = HistoWarmWhite
                    )
                }
            }

            // Fullscreen bottom zoom bar + pin card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AnimatedVisibility(visible = activePin != null) {
                    activePin?.let { pin ->
                        AnnotationDetailCard(
                            pin = pin,
                            language = language,
                            closeContentDescription = strings.closeLabel,
                            onDismiss = { activePin = null }
                        )
                    }
                }
                MicroscopeControlStrip(
                    scale = scale,
                    showAnnotations = showAnnotations,
                    showReticle = showReticle,
                    circularOcular = circularOcular,
                    isFullscreen = true,
                    annotationsLabel = strings.annotationsLabel,
                    reticleLabel = strings.reticleLabel,
                    ocularLabel = strings.ocularModeLabel,
                    resetLabel = strings.resetView,
                    zoomInLabel = strings.zoomInLabel,
                    zoomOutLabel = strings.zoomOutLabel,
                    fullscreenLabel = strings.exitFullscreen,
                    onZoomIn = { applyButtonZoom(scale * 1.4f) },
                    onZoomOut = { applyButtonZoom(scale / 1.4f) },
                    onReset = { resetOpticsAndView() },
                    onToggleAnnotations = { showAnnotations = !showAnnotations },
                    onToggleReticle = { showReticle = !showReticle },
                    onToggleOcular = { circularOcular = !circularOcular },
                    onToggleFullscreen = { isFullscreen = false }
                )
            }
        }
        return
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = strings.microscopeTitle,
                    style = MaterialTheme.typography.displaySmall,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.microscopeSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = HistoMutedText
                )
            }
        }

        // Specimen selector strip (all 16 specimens)
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(SpecimenCatalog.specimens, key = { it.id }) { item ->
                    val selected = item.id == specimen.id
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectSpecimen(item.id) },
                        label = {
                            Text(
                                text = "${item.code}  ${item.title.get(language)}",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HistoNavy,
                            selectedLabelColor = HistoWarmWhite
                        ),
                        modifier = Modifier.testTag("scope_chip_${item.id}")
                    )
                }
            }
        }

        // Objective Turret Selector
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = strings.objectiveLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = HistoTealDark
                )
                Spacer(modifier = Modifier.width(4.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(MicroscopeObjective.entries, key = { it.name }) { obj ->
                        val active = selectedObjective == obj
                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    selectedObjective = obj
                                    applyButtonZoom(obj.zoomValue)
                                }
                                .testTag("scope_obj_${obj.name.lowercase()}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) HistoTeal else Color.White,
                            border = BorderStroke(1.dp, if (active) HistoTealDark else HistoSoftGray)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = obj.label,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (active) Color.White else HistoNavy,
                                    maxLines = 1
                                )
                                Text(
                                    text = "NA ${obj.numericAperture}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (active) Color.White.copy(alpha = 0.85f) else HistoMutedText,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }

        // Main Interactive Optical Stage
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 560.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF0E1B2B),
                    border = BorderStroke(1.5.dp, HistoNavy)
                ) {
                    Column {
                        // Stage telemetry bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(HistoTeal)
                                )
                                Text(
                                    text = "${specimen.code} • ${selectedObjective.label} (src ${specimen.baseMagnification})",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HistoWarmWhite
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = HistoTeal.copy(alpha = 0.22f)
                            ) {
                                Text(
                                    text = "${strings.zoomLabel}${String.format(Locale.US, "%.1f×", scale)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HistoTeal,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }

                        // Pinch/Pan/Double-tap Specimen Canvas
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFF070E17))
                        ) {
                            MicroscopeStage(
                                specimen = specimen,
                                language = language,
                                scale = animatedScale,
                                rawScale = scale,
                                offsetX = offsetX,
                                offsetY = offsetY,
                                showAnnotations = showAnnotations,
                                showReticle = showReticle,
                                circularOcular = circularOcular,
                                showScaleBar = defaultScaleBar,
                                estBarMicrometers = estBarMicrometers,
                                estBarLabel = strings.scaleBarEstimated,
                                blurDp = blurDp,
                                brightness = brightness,
                                illumination = illumination,
                                condenserIris = condenserIris,
                                activePinId = activePin?.id,
                                onStageSizeChanged = { w, h -> stageWidthPx = w; stageHeightPx = h },
                                onTransform = { newScale, newX, newY ->
                                    scale = newScale
                                    offsetX = newX
                                    offsetY = newY
                                },
                                onPinClick = { pin -> activePin = if (activePin?.id == pin.id) null else pin },
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        // Primary Controls Dock
                        MicroscopeControlStrip(
                            scale = scale,
                            showAnnotations = showAnnotations,
                            showReticle = showReticle,
                            circularOcular = circularOcular,
                            isFullscreen = false,
                            annotationsLabel = strings.annotationsLabel,
                            reticleLabel = strings.reticleLabel,
                            ocularLabel = strings.ocularModeLabel,
                            resetLabel = strings.resetView,
                            zoomInLabel = strings.zoomInLabel,
                            zoomOutLabel = strings.zoomOutLabel,
                            fullscreenLabel = strings.fullscreen,
                            onZoomIn = { applyButtonZoom(scale * 1.35f) },
                            onZoomOut = { applyButtonZoom(scale / 1.35f) },
                            onReset = { resetOpticsAndView() },
                            onToggleAnnotations = { showAnnotations = !showAnnotations },
                            onToggleReticle = { showReticle = !showReticle },
                            onToggleOcular = { circularOcular = !circularOcular },
                            onToggleFullscreen = { isFullscreen = true },
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Quick action row: Unlabelled / Simulated Controls / Save Slide / Lab Note
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = !showAnnotations,
                        onClick = { showAnnotations = !showAnnotations },
                        label = { Text(if (showAnnotations) strings.unlabelledMode else strings.annotationsLabel) },
                        leadingIcon = { Icon(Icons.Outlined.Label, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        modifier = Modifier.testTag("scope_unlabelled_chip")
                    )
                }
                item {
                    FilterChip(
                        selected = showOpticsPanel,
                        onClick = { showOpticsPanel = !showOpticsPanel },
                        label = { Text(strings.simulatedControlsTitle) },
                        leadingIcon = { Icon(Icons.Outlined.Tune, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        modifier = Modifier.testTag("scope_optics_toggle")
                    )
                }
                item {
                    FilterChip(
                        selected = isBookmarked,
                        onClick = onToggleBookmark,
                        label = { Text(if (isBookmarked) strings.savedSlideLabel else strings.saveSlideLabel) },
                        leadingIcon = {
                            Icon(
                                if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("scope_save_slide_btn")
                    )
                }
                item {
                    OutlinedButton(
                        onClick = { showNoteDialog = true },
                        modifier = Modifier.height(40.dp).testTag("scope_add_note_btn")
                    ) {
                        Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.addNoteLabel, maxLines = 1)
                    }
                }
            }
        }

        // Collapsible Simulated Optical Controls & Stage Pad
        item {
            AnimatedVisibility(visible = showOpticsPanel) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Outlined.Tune, contentDescription = null, tint = HistoTealDark)
                            Text(
                                text = strings.simulatedControlsTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = HistoNavy
                            )
                        }
                        if (showSimNotice) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = HistoAmberContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(Icons.Outlined.Info, contentDescription = null, tint = HistoAmber, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = strings.simulatedDisclosure,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = HistoAmber
                                    )
                                }
                            }
                        }

                        OpticSliderRow(strings.coarseFocusLabel, coarseFocus, onChange = { coarseFocus = it })
                        OpticSliderRow(strings.fineFocusLabel, fineFocus, onChange = { fineFocus = it })
                        OpticSliderRow(strings.brightnessLabel, brightness, onChange = { brightness = it })
                        OpticSliderRow(strings.illuminationLabel, illumination, onChange = { illumination = it })
                        OpticSliderRow(strings.condenserLabel, condenserIris, valueRange = 0.25f..1f, onChange = { condenserIris = it })

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.stageMoveLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoTealDark
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { nudgeStage(1f, 0f) },
                                modifier = Modifier.testTag("scope_stage_left")
                            ) {
                                Icon(Icons.AutoMirrored.Outlined.KeyboardArrowLeft, contentDescription = "Left", tint = HistoNavy)
                            }
                            IconButton(
                                onClick = { nudgeStage(0f, 1f) },
                                modifier = Modifier.testTag("scope_stage_up")
                            ) {
                                Icon(Icons.Outlined.KeyboardArrowUp, contentDescription = "Up", tint = HistoNavy)
                            }
                            IconButton(
                                onClick = { nudgeStage(0f, -1f) },
                                modifier = Modifier.testTag("scope_stage_down")
                            ) {
                                Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = "Down", tint = HistoNavy)
                            }
                            IconButton(
                                onClick = { nudgeStage(-1f, 0f) },
                                modifier = Modifier.testTag("scope_stage_right")
                            ) {
                                Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, contentDescription = "Right", tint = HistoNavy)
                            }
                        }
                    }
                }
            }
        }

        // Active annotation detail card
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                AnimatedVisibility(visible = activePin != null) {
                    activePin?.let { pin ->
                        AnnotationDetailCard(
                            pin = pin,
                            language = language,
                            closeContentDescription = strings.closeLabel,
                            onDismiss = { activePin = null }
                        )
                    }
                }
                if (activePin == null) {
                    Text(
                        text = if (showAnnotations) strings.tapPinHint else strings.zoomHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = HistoMutedText,
                        modifier = Modifier.padding(horizontal = 2.dp)
                    )
                }
            }
        }

        // Specimen Information Panel
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CodePill(code = specimen.code)
                        SampleAttributionPill(
                            text = if (specimen.isRenderedMicrograph) strings.micrographBadge else strings.schematicBadge
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = specimen.title.get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = HistoNavy
                    )
                    Text(
                        text = specimen.latinClassification,
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = HistoTealDark
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = specimen.description.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetaInfoColumn(
                            label = strings.labelStain,
                            value = specimen.stain.get(language),
                            modifier = Modifier.weight(1f)
                        )
                        MetaInfoColumn(
                            label = strings.labelBaseMag,
                            value = specimen.baseMagnification,
                            modifier = Modifier.weight(0.6f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    MetaInfoColumn(
                        label = strings.labelLicense,
                        value = specimen.licenseInfo.get(language)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    MetaInfoColumn(
                        label = strings.labelAttribution,
                        value = specimen.sourceAttribution.get(language)
                    )

                    // Quick jump annotation chips
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = strings.annotationsLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = HistoTealDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        specimen.annotations.forEach { pin ->
                            val selected = activePin?.id == pin.id
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        showAnnotations = true
                                        activePin = pin
                                    },
                                shape = RoundedCornerShape(10.dp),
                                color = if (selected) HistoTealSoft else HistoWarmWhite,
                                border = BorderStroke(1.dp, if (selected) HistoTeal else HistoSoftGray)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(if (selected) HistoTeal else HistoNavy),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${pin.number}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = pin.label.get(language),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = HistoNavy
                                        )
                                        Text(
                                            text = pin.latinTerm,
                                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                            color = HistoMutedText
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun OpticSliderRow(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    onChange: (Float) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodySmall, color = HistoNavy)
            Text(
                text = "${(value * 100).roundToInt()}%",
                style = MaterialTheme.typography.labelSmall,
                color = HistoTealDark
            )
        }
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = valueRange,
            colors = SliderDefaults.colors(thumbColor = HistoNavy, activeTrackColor = HistoTeal)
        )
    }
}

@Composable
private fun MicroscopeStage(
    specimen: Specimen,
    language: AppLanguage,
    scale: Float,
    rawScale: Float,
    offsetX: Float,
    offsetY: Float,
    showAnnotations: Boolean,
    showReticle: Boolean,
    circularOcular: Boolean,
    showScaleBar: Boolean,
    estBarMicrometers: Int,
    estBarLabel: String,
    blurDp: Float,
    brightness: Float,
    illumination: Float,
    condenserIris: Float,
    activePinId: String?,
    onStageSizeChanged: (Float, Float) -> Unit,
    onTransform: (Float, Float, Float) -> Unit,
    onPinClick: (AnnotationPin) -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val currentScale by rememberUpdatedState(rawScale)
    val currentOffsetX by rememberUpdatedState(offsetX)
    val currentOffsetY by rememberUpdatedState(offsetY)
    val currentOnTransform by rememberUpdatedState(onTransform)

    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(2.dp))
            .pointerInput(specimen.id) {
                detectTapGestures(
                    onDoubleTap = {
                        if (currentScale > 1.2f) {
                            currentOnTransform(1f, 0f, 0f)
                        } else {
                            currentOnTransform(2.4f, 0f, 0f)
                        }
                    }
                )
            }
            .pointerInput(specimen.id) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    do {
                        val event = awaitPointerEvent()
                        val pointerCount = event.changes.count { it.pressed }
                        val zoomChange = event.calculateZoom()
                        val panChange = event.calculatePan()
                        val shouldTransform = pointerCount >= 2 || currentScale > 1.01f
                        if (shouldTransform && (zoomChange != 1f || panChange != Offset.Zero)) {
                            val newScale = (currentScale * zoomChange).coerceIn(1f, 5f)
                            val maxOffsetX = (size.width * (newScale - 1f)) / 2f
                            val maxOffsetY = (size.height * (newScale - 1f)) / 2f
                            val nextX = if (newScale <= 1.001f) 0f else (currentOffsetX + panChange.x).coerceIn(-maxOffsetX, maxOffsetX)
                            val nextY = if (newScale <= 1.001f) 0f else (currentOffsetY + panChange.y).coerceIn(-maxOffsetY, maxOffsetY)
                            currentOnTransform(newScale, nextX, nextY)
                            event.changes.forEach { it.consume() }
                        }
                    } while (event.changes.any { it.pressed })
                }
            }
    ) {
        val stageWidthPx = with(density) { maxWidth.toPx() }
        val stageHeightPx = with(density) { maxHeight.toPx() }
        LaunchedEffect(stageWidthPx, stageHeightPx) {
            onStageSizeChanged(stageWidthPx, stageHeightPx)
        }

        val visualModifier = Modifier
            .fillMaxSize()
            .then(if (blurDp > 0.25f) Modifier.blur(blurDp.dp) else Modifier)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = offsetX
                translationY = offsetY
            }

        Box(modifier = visualModifier) {
            SpecimenVisual(
                visualType = specimen.visualType,
                contentDescription = specimen.title.get(language),
                contentScale = ContentScale.FillBounds
            )
        }

        // Simulated lamp tint & brightness/condenser overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Brightness adjustment (0.55 neutral)
            val darkAlpha = ((0.55f - brightness).coerceAtLeast(0f) * 1.15f).coerceIn(0f, 0.7f)
            val brightAlpha = ((brightness - 0.55f).coerceAtLeast(0f) * 0.7f).coerceIn(0f, 0.35f)
            if (darkAlpha > 0f) drawRect(Color.Black.copy(alpha = darkAlpha))
            if (brightAlpha > 0f) drawRect(Color.White.copy(alpha = brightAlpha))

            // Halogen vs daylight LED illumination tint
            val warmAlpha = ((0.5f - illumination).coerceAtLeast(0f) * 0.35f)
            val coolAlpha = ((illumination - 0.5f).coerceAtLeast(0f) * 0.18f)
            if (warmAlpha > 0f) drawRect(Color(0xFFFFD180).copy(alpha = warmAlpha))
            if (coolAlpha > 0f) drawRect(Color(0xFF80D8FF).copy(alpha = coolAlpha))

            // Condenser iris vignette & circular optical ocular field mask
            val center = Offset(size.width / 2f, size.height / 2f)
            val baseRadius = minOf(size.width, size.height) * 0.48f
            val irisRadius = baseRadius * (0.55f + condenserIris * 0.65f)
            drawRect(
                brush = Brush.radialGradient(
                    colorStops = arrayOf(
                        0.0f to Color.Transparent,
                        0.68f to Color.Transparent,
                        1.0f to Color.Black.copy(alpha = (1f - condenserIris) * 0.65f)
                    ),
                    center = center,
                    radius = irisRadius
                )
            )
            if (circularOcular) {
                val outerRadius = baseRadius * 0.98f
                val path = androidx.compose.ui.graphics.Path().apply {
                    addRect(androidx.compose.ui.geometry.Rect(0f, 0f, size.width, size.height))
                    addOval(
                        androidx.compose.ui.geometry.Rect(
                            center.x - outerRadius,
                            center.y - outerRadius,
                            center.x + outerRadius,
                            center.y + outerRadius
                        )
                    )
                    fillType = androidx.compose.ui.graphics.PathFillType.EvenOdd
                }
                drawPath(path, Color(0xFF070E17).copy(alpha = 0.94f))
                drawCircle(
                    color = HistoTeal.copy(alpha = 0.45f),
                    radius = outerRadius,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )
            }
        }

        // Optional eyepiece reticle crosshair
        if (showReticle) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val reticleColor = HistoNavy.copy(alpha = 0.65f)
                drawLine(reticleColor, Offset(cx - 50f, cy), Offset(cx + 50f, cy), strokeWidth = 2f)
                drawLine(reticleColor, Offset(cx, cy - 50f), Offset(cx, cy + 50f), strokeWidth = 2f)
                drawCircle(
                    color = reticleColor,
                    radius = minOf(size.width, size.height) * 0.28f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2f)
                )
            }
        }

        // Interactive annotation pins anchored directly to transformed coordinates
        if (showAnnotations) {
            specimen.annotations.forEach { pin ->
                val relX = (pin.xFraction - 0.5f) * stageWidthPx
                val relY = (pin.yFraction - 0.5f) * stageHeightPx
                val screenX = stageWidthPx * 0.5f + relX * scale + offsetX
                val screenY = stageHeightPx * 0.5f + relY * scale + offsetY
                if (screenX in -40f..(stageWidthPx + 40f) && screenY in -40f..(stageHeightPx + 40f)) {
                    val isActive = pin.id == activePinId
                    val pinSizePx = with(density) { 48.dp.toPx() }
                    Box(
                        modifier = Modifier
                            .offset {
                                IntOffset(
                                    (screenX - pinSizePx / 2f).roundToInt(),
                                    (screenY - pinSizePx / 2f).roundToInt()
                                )
                            }
                            .minimumInteractiveComponentSize()
                            .size(48.dp)
                            .clickable { onPinClick(pin) }
                            .testTag("scope_pin_${pin.id}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (isActive) HistoTeal else HistoNavy,
                            border = BorderStroke(2.dp, Color.White),
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${pin.number}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }

        // Estimated calibrated scale bar overlay
        if (showScaleBar) {
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp),
                shape = RoundedCornerShape(6.dp),
                color = HistoNavy.copy(alpha = 0.80f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .width(56.dp)
                            .height(3.dp)
                            .background(Color.White)
                    )
                    Text(
                        text = "$estBarMicrometers µm ($estBarLabel)",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun MicroscopeControlStrip(
    scale: Float,
    showAnnotations: Boolean,
    showReticle: Boolean,
    circularOcular: Boolean,
    isFullscreen: Boolean,
    annotationsLabel: String,
    reticleLabel: String,
    ocularLabel: String,
    resetLabel: String,
    zoomInLabel: String,
    zoomOutLabel: String,
    fullscreenLabel: String,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onReset: () -> Unit,
    onToggleAnnotations: () -> Unit,
    onToggleReticle: () -> Unit,
    onToggleOcular: () -> Unit,
    onToggleFullscreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFF172B42)
    ) {
        @OptIn(ExperimentalLayoutApi::class)
        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp, vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            itemVerticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onZoomOut,
                enabled = scale > 1.01f,
                modifier = Modifier.testTag("scope_zoom_out")
            ) {
                    Icon(
                        Icons.Outlined.Remove,
                        contentDescription = zoomOutLabel,
                        tint = if (scale > 1.01f) Color.White else Color.White.copy(alpha = 0.35f)
                    )
                }
                IconButton(
                    onClick = onZoomIn,
                    enabled = scale < 4.99f,
                    modifier = Modifier.testTag("scope_zoom_in")
                ) {
                    Icon(
                        Icons.Outlined.Add,
                        contentDescription = zoomInLabel,
                        tint = if (scale < 4.99f) Color.White else Color.White.copy(alpha = 0.35f)
                    )
                }
                IconButton(
                    onClick = onReset,
                    modifier = Modifier.testTag("scope_reset")
                ) {
                    Icon(Icons.Outlined.RestartAlt, contentDescription = resetLabel, tint = Color.White)
                }
            IconButton(
                onClick = onToggleOcular,
                modifier = Modifier.testTag("scope_toggle_ocular")
            ) {
                Icon(
                    Icons.Outlined.Visibility,
                    contentDescription = ocularLabel,
                    tint = if (circularOcular) HistoTeal else Color.White.copy(alpha = 0.6f)
                )
            }
            IconButton(
                onClick = onToggleAnnotations,
                modifier = Modifier.testTag("scope_toggle_annotations")
            ) {
                Icon(
                    Icons.Outlined.Label,
                    contentDescription = annotationsLabel,
                    tint = if (showAnnotations) HistoTeal else Color.White.copy(alpha = 0.6f)
                )
            }
            IconButton(
                onClick = onToggleReticle,
                modifier = Modifier.testTag("scope_toggle_reticle")
            ) {
                Icon(
                    Icons.Outlined.FilterCenterFocus,
                    contentDescription = reticleLabel,
                    tint = if (showReticle) HistoTeal else Color.White.copy(alpha = 0.6f)
                )
            }
            IconButton(
                onClick = onToggleFullscreen,
                modifier = Modifier.testTag("scope_fullscreen_btn")
            ) {
                Icon(
                    if (isFullscreen) Icons.Outlined.FullscreenExit else Icons.Outlined.Fullscreen,
                    contentDescription = fullscreenLabel,
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
private fun AnnotationDetailCard(
    pin: AnnotationPin,
    language: AppLanguage,
    closeContentDescription: String,
    onDismiss: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.5.dp, HistoTeal)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(HistoTeal),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${pin.number}",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = pin.label.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = HistoNavy
                )
                Text(
                    text = pin.latinTerm,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = HistoTealDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = pin.description.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            IconButton(onClick = onDismiss) {
                Icon(Icons.Outlined.Close, contentDescription = closeContentDescription, tint = HistoMutedText)
            }
        }
    }
}

@Composable
private fun MetaInfoColumn(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = HistoTealDark
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = HistoNavy
        )
    }
}
