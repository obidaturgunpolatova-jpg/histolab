package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FilterCenterFocus
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.FullscreenExit
import androidx.compose.material.icons.outlined.Label
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.SpecimenCatalog
import com.example.model.AnnotationPin
import com.example.model.AppLanguage
import com.example.model.Specimen
import com.example.ui.components.CodePill
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun MicroscopeScreen(
    language: AppLanguage,
    selectedSpecimenId: String,
    onSelectSpecimen: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val specimen = remember(selectedSpecimenId) { SpecimenCatalog.findById(selectedSpecimenId) }

    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    var stageWidthPx by remember { mutableFloatStateOf(0f) }
    var stageHeightPx by remember { mutableFloatStateOf(0f) }
    var showAnnotations by remember { mutableStateOf(true) }
    var showReticle by remember { mutableStateOf(false) }
    var isFullscreen by remember { mutableStateOf(false) }
    var activePin by remember { mutableStateOf<AnnotationPin?>(null) }

    fun applyButtonZoom(targetScale: Float) {
        val clampedScale = targetScale.coerceIn(1f, 5f)
        val maxX = (stageWidthPx * (clampedScale - 1f)) / 2f
        val maxY = (stageHeightPx * (clampedScale - 1f)) / 2f
        scale = clampedScale
        offsetX = if (clampedScale <= 1.001f) 0f else offsetX.coerceIn(-maxX, maxX)
        offsetY = if (clampedScale <= 1.001f) 0f else offsetY.coerceIn(-maxY, maxY)
    }

    // Reset viewport when switching specimens
    LaunchedEffect(selectedSpecimenId) {
        scale = 1f
        offsetX = 0f
        offsetY = 0f
        activePin = null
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
                    scale = scale,
                    offsetX = offsetX,
                    offsetY = offsetY,
                    showAnnotations = showAnnotations,
                    showReticle = showReticle,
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
                        text = "${specimen.code} • ${String.format(Locale.US, "%.1f×", scale)} (${specimen.baseMagnification})",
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
                    isFullscreen = true,
                    annotationsLabel = strings.annotationsLabel,
                    reticleLabel = strings.reticleLabel,
                    resetLabel = strings.resetView,
                    zoomInLabel = strings.zoomInLabel,
                    zoomOutLabel = strings.zoomOutLabel,
                    fullscreenLabel = strings.exitFullscreen,
                    onZoomIn = { applyButtonZoom(scale * 1.4f) },
                    onZoomOut = { applyButtonZoom(scale / 1.4f) },
                    onReset = { scale = 1f; offsetX = 0f; offsetY = 0f },
                    onToggleAnnotations = { showAnnotations = !showAnnotations },
                    onToggleReticle = { showReticle = !showReticle },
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
        contentPadding = PaddingValues(vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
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

        // Specimen selector strip (all 8 specimens)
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
                                text = "${item.code}  ${item.category.title.get(language)}",
                                maxLines = 1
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
                                text = "${specimen.code} • ${specimen.baseMagnification}",
                                style = MaterialTheme.typography.labelSmall,
                                color = HistoWarmWhite
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = HistoTeal.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${strings.zoomLabel} ${String.format(Locale.US, "%.1f×", scale)}",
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
                            .background(Color.White)
                    ) {
                        MicroscopeStage(
                            specimen = specimen,
                            language = language,
                            scale = scale,
                            offsetX = offsetX,
                            offsetY = offsetY,
                            showAnnotations = showAnnotations,
                            showReticle = showReticle,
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

                    // Controls Dock
                    MicroscopeControlStrip(
                        scale = scale,
                        showAnnotations = showAnnotations,
                        showReticle = showReticle,
                        isFullscreen = false,
                        annotationsLabel = strings.annotationsLabel,
                        reticleLabel = strings.reticleLabel,
                        resetLabel = strings.resetView,
                        zoomInLabel = strings.zoomInLabel,
                        zoomOutLabel = strings.zoomOutLabel,
                        fullscreenLabel = strings.fullscreen,
                        onZoomIn = { applyButtonZoom(scale * 1.35f) },
                        onZoomOut = { applyButtonZoom(scale / 1.35f) },
                        onReset = { scale = 1f; offsetX = 0f; offsetY = 0f },
                        onToggleAnnotations = { showAnnotations = !showAnnotations },
                        onToggleReticle = { showReticle = !showReticle },
                        onToggleFullscreen = { isFullscreen = true },
                        modifier = Modifier.padding(10.dp)
                    )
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
                            label = strings.labelMagnification,
                            value = specimen.baseMagnification,
                            modifier = Modifier.weight(0.6f)
                        )
                    }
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
private fun MicroscopeStage(
    specimen: Specimen,
    language: AppLanguage,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    showAnnotations: Boolean,
    showReticle: Boolean,
    activePinId: String?,
    onStageSizeChanged: (Float, Float) -> Unit,
    onTransform: (Float, Float, Float) -> Unit,
    onPinClick: (AnnotationPin) -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val currentScale by rememberUpdatedState(scale)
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

        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offsetX
                    translationY = offsetY
                }
        ) {
            SpecimenVisual(
                visualType = specimen.visualType,
                contentDescription = specimen.title.get(language),
                contentScale = ContentScale.FillBounds
            )
        }

        // Optional eyepiece reticle crosshair
        if (showReticle) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val reticleColor = HistoNavy.copy(alpha = 0.55f)
                drawLine(reticleColor, Offset(cx - 50f, cy), Offset(cx + 50f, cy), strokeWidth = 2f)
                drawLine(reticleColor, Offset(cx, cy - 50f), Offset(cx, cy + 50f), strokeWidth = 2f)
                drawCircle(
                    color = reticleColor,
                    radius = minOf(size.width, size.height) * 0.28f,
                    center = Offset(cx, cy),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f)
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
    }
}

@Composable
private fun MicroscopeControlStrip(
    scale: Float,
    showAnnotations: Boolean,
    showReticle: Boolean,
    isFullscreen: Boolean,
    annotationsLabel: String,
    reticleLabel: String,
    resetLabel: String,
    zoomInLabel: String,
    zoomOutLabel: String,
    fullscreenLabel: String,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onReset: () -> Unit,
    onToggleAnnotations: () -> Unit,
    onToggleReticle: () -> Unit,
    onToggleFullscreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFF172B42)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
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
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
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
