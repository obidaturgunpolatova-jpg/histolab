package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R
import com.example.model.SpecimenVisualType
import com.example.ui.theme.StainBlueMatrix
import com.example.ui.theme.StainEosinDeep
import com.example.ui.theme.StainEosinLight
import com.example.ui.theme.StainEosinMedium
import com.example.ui.theme.StainGoldElastic
import com.example.ui.theme.StainHematoxylin
import com.example.ui.theme.StainHematoxylinSoft
import com.example.ui.theme.StainTealFiber
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SpecimenVisual(
    visualType: SpecimenVisualType,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    when (visualType) {
        SpecimenVisualType.MICROGRAPH_EPITHELIUM -> {
            Image(
                painter = painterResource(id = R.drawable.img_epithelium_micrograph),
                contentDescription = contentDescription,
                modifier = modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
        SpecimenVisualType.MICROGRAPH_CARTILAGE -> {
            Image(
                painter = painterResource(id = R.drawable.img_cartilage_micrograph),
                contentDescription = contentDescription,
                modifier = modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
        SpecimenVisualType.MICROGRAPH_CARDIAC -> {
            Image(
                painter = painterResource(id = R.drawable.img_cardiac_muscle_micrograph),
                contentDescription = contentDescription,
                modifier = modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
        SpecimenVisualType.MICROGRAPH_BLOOD -> {
            Image(
                painter = painterResource(id = R.drawable.img_blood_smear_micrograph),
                contentDescription = contentDescription,
                modifier = modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
        SpecimenVisualType.SCHEMATIC_CONNECTIVE -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFAF6F8))) {
                drawConnectiveTissueSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_NERVOUS -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFF6F4F9))) {
                drawNervousTissueSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_ARTERY -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFBF9FA))) {
                drawArterySchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_INTESTINE -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFCFBFA))) {
                drawIntestineSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_HISTOTECH -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFAF6FA))) {
                drawHistotechSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_BONE_OSTEON -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFF6F2EC))) {
                drawBoneOsteonSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_SKELETAL_MUSCLE -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFDF5F7))) {
                drawSkeletalMuscleSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_LIVER -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFBF4F6))) {
                drawLiverSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_KIDNEY -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFAF5F8))) {
                drawKidneySchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_LUNG -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFCFAFB))) {
                drawLungSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_SKIN -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFFCF7F5))) {
                drawSkinSchematic()
            }
        }
        SpecimenVisualType.SCHEMATIC_LYMPH_NODE -> {
            Canvas(modifier = modifier.fillMaxSize().background(Color(0xFFF4F1F8))) {
                drawLymphNodeSchematic()
            }
        }
    }
}

private fun DrawScope.drawConnectiveTissueSchematic() {
    val w = size.width
    val h = size.height

    // Pale hydrated ground substance wash
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFFCF8), Color(0xFFF0EAF1), Color(0xFFE7EFF1)),
            center = Offset(w * 0.4f, h * 0.5f),
            radius = w * 0.85f
        )
    )

    // Thick wavy collagen bundles
    val collagenPaths = listOf(
        Triple(0.0f to 0.22f, 0.5f to 0.42f, 1.0f to 0.18f),
        Triple(-0.04f to 0.60f, 0.45f to 0.30f, 1.04f to 0.52f),
        Triple(0.02f to 0.86f, 0.52f to 0.72f, 1.0f to 0.88f),
        Triple(0.18f to -0.05f, 0.35f to 0.52f, 0.56f to 1.05f)
    )
    collagenPaths.forEachIndexed { idx, (s, c, e) ->
        val path = Path().apply {
            moveTo(w * s.first, h * s.second)
            quadraticTo(w * c.first, h * c.second, w * e.first, h * e.second)
        }
        drawPath(
            path = path,
            color = if (idx % 2 == 0) StainEosinLight else StainEosinMedium.copy(alpha = 0.65f),
            style = Stroke(width = w * (if (idx == 0 || idx == 1) 0.058f else 0.042f), cap = StrokeCap.Round)
        )
        drawPath(
            path = path,
            color = StainEosinDeep.copy(alpha = 0.28f),
            style = Stroke(width = w * 0.008f, cap = StrokeCap.Round)
        )
    }

    // Thin branching elastic fibers
    val elasticPairs = listOf(
        listOf(Offset(w * 0.05f, h * 0.08f), Offset(w * 0.42f, h * 0.26f), Offset(w * 0.68f, h * 0.28f), Offset(w * 0.96f, h * 0.06f)),
        listOf(Offset(w * 0.68f, h * 0.28f), Offset(w * 0.84f, h * 0.55f), Offset(w * 0.95f, h * 0.82f)),
        listOf(Offset(w * 0.08f, h * 0.50f), Offset(w * 0.36f, h * 0.64f), Offset(w * 0.72f, h * 0.46f)),
        listOf(Offset(w * 0.14f, h * 0.94f), Offset(w * 0.40f, h * 0.78f), Offset(w * 0.64f, h * 0.95f))
    )
    elasticPairs.forEach { pts ->
        val p = Path().apply {
            moveTo(pts.first().x, pts.first().y)
            for (i in 1 until pts.size) {
                val prev = pts[i - 1]
                val cur = pts[i]
                quadraticTo(prev.x + (cur.x - prev.x) * 0.5f, prev.y + 18f, cur.x, cur.y)
            }
        }
        drawPath(
            path = p,
            color = StainHematoxylin.copy(alpha = 0.72f),
            style = Stroke(width = w * 0.007f, cap = StrokeCap.Round)
        )
    }

    // Fibroblasts (spindle cells with elongated dark nuclei)
    val fibroblasts = listOf(
        Triple(0.48f, 0.56f, -18f),
        Triple(0.24f, 0.22f, 22f),
        Triple(0.76f, 0.16f, -10f),
        Triple(0.32f, 0.84f, 12f)
    )
    fibroblasts.forEach { (fx, fy, _) ->
        val cx = w * fx
        val cy = h * fy
        val body = Path().apply {
            moveTo(cx - w * 0.085f, cy + h * 0.01f)
            quadraticTo(cx, cy - h * 0.048f, cx + w * 0.085f, cy - h * 0.008f)
            quadraticTo(cx, cy + h * 0.048f, cx - w * 0.085f, cy + h * 0.01f)
            close()
        }
        drawPath(body, color = StainEosinDeep.copy(alpha = 0.45f))
        drawOval(
            color = StainHematoxylin,
            topLeft = Offset(cx - w * 0.036f, cy - h * 0.016f),
            size = Size(w * 0.072f, h * 0.032f)
        )
    }

    // Mast cell (granule-rich rounded cell at 0.72, 0.70)
    val mx = w * 0.72f
    val my = h * 0.70f
    drawCircle(color = Color(0xFFD8C2E6), radius = w * 0.068f, center = Offset(mx, my))
    drawCircle(color = StainHematoxylin.copy(alpha = 0.55f), radius = w * 0.068f, center = Offset(mx, my), style = Stroke(width = w * 0.006f))
    drawCircle(color = StainHematoxylin.copy(alpha = 0.85f), radius = w * 0.025f, center = Offset(mx, my))
    for (i in 0 until 18) {
        val angle = i * (2 * PI / 18)
        val rad = w * (0.032f + (i % 3) * 0.011f)
        drawCircle(
            color = Color(0xFF422368),
            radius = w * 0.008f,
            center = Offset(mx + (cos(angle) * rad).toFloat(), my + (sin(angle) * rad).toFloat())
        )
    }

    // Small lymphocyte / macrophage
    drawCircle(color = StainBlueMatrix, radius = w * 0.045f, center = Offset(w * 0.14f, h * 0.36f))
    drawCircle(color = StainHematoxylin, radius = w * 0.028f, center = Offset(w * 0.14f, h * 0.36f))
}

private fun DrawScope.drawNervousTissueSchematic() {
    val w = size.width
    val h = size.height

    // Subtle neuropil background texture
    drawRect(
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFFF6EEF4), Color(0xFFEFEAF4), Color(0xFFEBF2F2))
        )
    )
    // Delicate glial fibers in neuropil
    for (i in 0..10) {
        drawLine(
            color = StainHematoxylinSoft.copy(alpha = 0.14f),
            start = Offset(0f, h * (i / 10f)),
            end = Offset(w, h * ((i + 2) % 11 / 10f)),
            strokeWidth = 2f
        )
    }

    // Scattered neuroglial nuclei
    val glia = listOf(0.84f to 0.22f, 0.72f to 0.18f, 0.18f to 0.80f, 0.44f to 0.84f, 0.86f to 0.82f, 0.56f to 0.24f)
    glia.forEach { (gx, gy) ->
        drawCircle(color = StainHematoxylinSoft.copy(alpha = 0.35f), radius = w * 0.025f, center = Offset(w * gx, h * gy))
        drawCircle(color = StainHematoxylin.copy(alpha = 0.78f), radius = w * 0.015f, center = Offset(w * gx, h * gy))
    }

    // Myelinated axon projecting from soma (0.36, 0.44) toward bottom-right
    val axonStart = Offset(w * 0.44f, h * 0.50f)
    val axonEnd = Offset(w * 0.94f, h * 0.78f)
    drawLine(
        color = StainHematoxylinSoft,
        start = axonStart,
        end = axonEnd,
        strokeWidth = w * 0.018f,
        cap = StrokeCap.Round
    )

    // Myelin sheath segments with clear Node of Ranvier at (0.74, 0.64)
    val seg1Start = Offset(w * 0.50f, h * 0.53f)
    val seg1End = Offset(w * 0.70f, h * 0.635f)
    val seg2Start = Offset(w * 0.77f, h * 0.675f)
    val seg2End = Offset(w * 0.92f, h * 0.76f)
    listOf(seg1Start to seg1End, seg2Start to seg2End).forEach { (a, b) ->
        drawLine(
            color = Color(0xFFD6EEF0),
            start = a,
            end = b,
            strokeWidth = w * 0.064f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = StainTealFiber.copy(alpha = 0.85f),
            start = a,
            end = b,
            strokeWidth = w * 0.068f,
            cap = StrokeCap.Round,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 0f))
        )
        drawLine(
            color = Color(0xFFEAF7F6),
            start = a,
            end = b,
            strokeWidth = w * 0.052f,
            cap = StrokeCap.Round
        )
        // Inner axon core
        drawLine(
            color = StainHematoxylin,
            start = a,
            end = b,
            strokeWidth = w * 0.013f,
            cap = StrokeCap.Round
        )
    }

    // Stellate soma + branching dendrites
    val somaCx = w * 0.36f
    val somaCy = h * 0.44f
    val dendriteTargets = listOf(
        Offset(w * 0.14f, h * 0.18f),
        Offset(w * 0.07f, h * 0.42f),
        Offset(w * 0.16f, h * 0.70f),
        Offset(w * 0.38f, h * 0.12f),
        Offset(w * 0.56f, h * 0.28f)
    )
    dendriteTargets.forEach { target ->
        val branch = Path().apply {
            moveTo(somaCx, somaCy)
            quadraticTo(
                (somaCx + target.x) * 0.5f + 12f,
                (somaCy + target.y) * 0.5f - 14f,
                target.x,
                target.y
            )
        }
        drawPath(branch, color = Color(0xFFCBB1DE), style = Stroke(width = w * 0.032f, cap = StrokeCap.Round))
        // Sub-branches
        val dx = target.x - somaCx
        val dy = target.y - somaCy
        drawLine(
            color = Color(0xFFCBB1DE),
            start = Offset(target.x - dx * 0.35f, target.y - dy * 0.35f),
            end = Offset(target.x + dy * 0.18f, target.y - dx * 0.14f),
            strokeWidth = w * 0.014f,
            cap = StrokeCap.Round
        )
    }

    // Soma cell body
    drawCircle(color = Color(0xFFD6BFE6), radius = w * 0.155f, center = Offset(somaCx, somaCy))
    drawCircle(color = StainHematoxylin.copy(alpha = 0.6f), radius = w * 0.155f, center = Offset(somaCx, somaCy), style = Stroke(width = w * 0.008f))

    // Basophilic Nissl bodies (rER clumps) around nucleus
    val nisslSpots = listOf(
        0.28f to 0.56f, 0.26f to 0.40f, 0.45f to 0.42f, 0.34f to 0.60f,
        0.39f to 0.29f, 0.30f to 0.31f, 0.43f to 0.55f
    )
    nisslSpots.forEachIndexed { idx, (nx, ny) ->
        drawOval(
            color = StainHematoxylin.copy(alpha = 0.85f),
            topLeft = Offset(w * nx - w * 0.025f, h * ny - h * 0.016f),
            size = Size(w * (0.048f + (idx % 2) * 0.012f), h * 0.030f)
        )
    }

    // Pale 'owl-eye' euchromatic nucleus + prominent nucleolus
    drawCircle(color = Color(0xFFF6F2FA), radius = w * 0.068f, center = Offset(somaCx, somaCy))
    drawCircle(color = StainHematoxylin, radius = w * 0.068f, center = Offset(somaCx, somaCy), style = Stroke(width = w * 0.008f))
    drawCircle(color = Color(0xFF331B52), radius = w * 0.025f, center = Offset(somaCx, somaCy))
}

private fun DrawScope.drawArterySchematic() {
    val w = size.width
    val h = size.height
    val center = Offset(w * 0.50f, h * 0.50f)
    val baseR = minOf(w, h) * 0.44f

    // Surrounding loose connective tissue bed
    drawRect(color = Color(0xFFF8F4F5))

    // Tunica adventitia (outer fibrous collagen sheath)
    drawCircle(color = StainEosinLight, radius = baseR, center = center)
    drawCircle(color = StainEosinDeep.copy(alpha = 0.35f), radius = baseR, center = center, style = Stroke(width = 3f))
    // Vasa vasorum circles inside adventitia
    listOf(0.87f to 0.36f, 0.14f to 0.56f, 0.62f to 0.86f).forEach { (vx, vy) ->
        drawCircle(color = Color.White, radius = baseR * 0.06f, center = Offset(w * vx, h * vy))
        drawCircle(color = StainEosinDeep, radius = baseR * 0.06f, center = Offset(w * vx, h * vy), style = Stroke(width = 2.5f))
    }

    // Tunica media (thick smooth muscle band)
    val mediaR = baseR * 0.78f
    drawCircle(color = StainEosinMedium, radius = mediaR, center = center)
    // Concentric smooth muscle rings + flattened nuclei
    for (ring in 1..4) {
        val r = baseR * (0.42f + ring * 0.08f)
        drawCircle(color = StainEosinDeep.copy(alpha = 0.35f), radius = r, center = center, style = Stroke(width = 2.5f))
        val count = 8 + ring * 3
        for (i in 0 until count) {
            val ang = (2 * PI * i / count).toFloat()
            val px = center.x + cos(ang) * r
            val py = center.y + sin(ang) * r
            drawCircle(color = StainHematoxylin.copy(alpha = 0.78f), radius = baseR * 0.018f, center = Offset(px, py))
        }
    }

    // Wavy internal elastic lamina (IEL)
    val ielPath = Path()
    val steps = 72
    val innerR = baseR * 0.35f
    for (i in 0..steps) {
        val theta = (2 * PI * i / steps).toFloat()
        val wave = sin(theta * 18f) * (baseR * 0.022f)
        val r = innerR + wave
        val px = center.x + cos(theta) * r
        val py = center.y + sin(theta) * r
        if (i == 0) ielPath.moveTo(px, py) else ielPath.lineTo(px, py)
    }
    ielPath.close()
    drawPath(ielPath, color = Color(0xFFFFF8FA))
    drawPath(ielPath, color = StainHematoxylin, style = Stroke(width = baseR * 0.032f))

    // Tunica intima endothelial nuclei lining lumen
    val lumenR = baseR * 0.29f
    drawCircle(color = Color(0xFFFDFBFC), radius = lumenR, center = center)
    for (i in 0 until 12) {
        val theta = (2 * PI * i / 12).toFloat()
        val px = center.x + cos(theta) * (lumenR + baseR * 0.016f)
        val py = center.y + sin(theta) * (lumenR + baseR * 0.016f)
        drawCircle(color = StainHematoxylin, radius = baseR * 0.019f, center = Offset(px, py))
    }

    // Subtle RBC silhouettes inside lumen
    val rbcOffsets = listOf(-0.08f to -0.05f, 0.06f to -0.06f, 0.02f to 0.08f, -0.09f to 0.07f)
    rbcOffsets.forEach { (ox, oy) ->
        drawCircle(color = Color(0xFFE7A2AE).copy(alpha = 0.7f), radius = baseR * 0.035f, center = Offset(center.x + baseR * ox, center.y + baseR * oy))
    }
}

private fun DrawScope.drawIntestineSchematic() {
    val w = size.width
    val h = size.height

    // Bright upper lumen
    drawRect(color = Color(0xFFFCFCFA))

    // Submucosa band at bottom (y: 0.80 -> 1.0)
    drawRect(color = StainEosinLight.copy(alpha = 0.7f), topLeft = Offset(0f, h * 0.80f), size = Size(w, h * 0.20f))
    // Submucosal vessels
    drawCircle(color = Color.White, radius = w * 0.032f, center = Offset(w * 0.24f, h * 0.90f))
    drawCircle(color = StainEosinDeep, radius = w * 0.032f, center = Offset(w * 0.24f, h * 0.90f), style = Stroke(width = 3f))
    drawCircle(color = Color.White, radius = w * 0.028f, center = Offset(w * 0.76f, h * 0.90f))
    drawCircle(color = StainEosinDeep, radius = w * 0.028f, center = Offset(w * 0.76f, h * 0.90f), style = Stroke(width = 3f))

    // Muscularis mucosae smooth muscle band (y: 0.74 -> 0.80)
    drawRect(color = StainEosinDeep.copy(alpha = 0.78f), topLeft = Offset(0f, h * 0.74f), size = Size(w, h * 0.06f))
    for (i in 0..10) {
        drawOval(
            color = StainHematoxylin.copy(alpha = 0.7f),
            topLeft = Offset(w * (0.04f + i * 0.09f), h * 0.76f),
            size = Size(w * 0.042f, h * 0.018f)
        )
    }

    // Lamina propria matrix between crypts and villi (y: 0.50 -> 0.74)
    drawRect(color = Color(0xFFF6DADF), topLeft = Offset(0f, h * 0.50f), size = Size(w, h * 0.24f))

    // Finger-like mucosal villi (3 tall arches)
    val villiCenters = listOf(0.18f, 0.35f, 0.76f)
    villiCenters.forEachIndexed { idx, cxFrac ->
        val vx = w * cxFrac
        val vWidth = w * (if (idx == 1) 0.22f else 0.19f)
        val topY = h * (if (idx == 1) 0.10f else 0.16f)
        val villusPath = Path().apply {
            moveTo(vx - vWidth * 0.5f, h * 0.56f)
            lineTo(vx - vWidth * 0.44f, topY + vWidth * 0.4f)
            quadraticTo(vx, topY - vWidth * 0.25f, vx + vWidth * 0.44f, topY + vWidth * 0.4f)
            lineTo(vx + vWidth * 0.5f, h * 0.56f)
            close()
        }
        // Epithelial border
        drawPath(villusPath, color = StainEosinMedium)
        // Lamina propria inner core
        val corePath = Path().apply {
            moveTo(vx - vWidth * 0.30f, h * 0.56f)
            lineTo(vx - vWidth * 0.26f, topY + vWidth * 0.52f)
            quadraticTo(vx, topY + vWidth * 0.05f, vx + vWidth * 0.26f, topY + vWidth * 0.52f)
            lineTo(vx + vWidth * 0.30f, h * 0.56f)
            close()
        }
        drawPath(corePath, color = Color(0xFFF9E5E9))
        // Goblet cells along villus edge
        listOf(0.28f, 0.40f).forEach { gy ->
            drawCircle(color = Color.White, radius = w * 0.017f, center = Offset(vx - vWidth * 0.36f, h * gy))
            drawCircle(color = StainHematoxylinSoft.copy(alpha = 0.45f), radius = w * 0.017f, center = Offset(vx - vWidth * 0.36f, h * gy), style = Stroke(width = 1.5f))
            drawCircle(color = Color.White, radius = w * 0.017f, center = Offset(vx + vWidth * 0.36f, h * (gy + 0.04f)))
            drawCircle(color = StainHematoxylinSoft.copy(alpha = 0.45f), radius = w * 0.017f, center = Offset(vx + vWidth * 0.36f, h * (gy + 0.04f)), style = Stroke(width = 1.5f))
        }
        // Central lacteal (lymphatic capillary) in center villus
        if (idx == 1) {
            drawRoundRect(
                color = Color(0xFFD5EFEA),
                topLeft = Offset(vx - w * 0.022f, h * 0.24f),
                size = Size(w * 0.044f, h * 0.32f),
                cornerRadius = CornerRadius(24f, 24f)
            )
            drawRoundRect(
                color = StainTealFiber,
                topLeft = Offset(vx - w * 0.022f, h * 0.24f),
                size = Size(w * 0.044f, h * 0.32f),
                cornerRadius = CornerRadius(24f, 24f),
                style = Stroke(width = 3f)
            )
        }
    }

    // Crypts of Lieberkühn (tubular invaginations y: 0.50 -> 0.72)
    listOf(0.50f, 0.64f, 0.89f).forEach { kx ->
        val x = w * kx
        drawRoundRect(
            color = StainEosinDeep.copy(alpha = 0.65f),
            topLeft = Offset(x - w * 0.052f, h * 0.50f),
            size = Size(w * 0.104f, h * 0.215f),
            cornerRadius = CornerRadius(28f, 28f)
        )
        drawRoundRect(
            color = Color(0xFFFCFCFA),
            topLeft = Offset(x - w * 0.020f, h * 0.49f),
            size = Size(w * 0.040f, h * 0.19f),
            cornerRadius = CornerRadius(14f, 14f)
        )
        // Paneth cells at crypt base
        drawCircle(color = StainGoldElastic, radius = w * 0.012f, center = Offset(x - w * 0.015f, h * 0.69f))
        drawCircle(color = StainGoldElastic, radius = w * 0.012f, center = Offset(x + w * 0.015f, h * 0.69f))
    }

    // Lymphocyte dots scattered in lamina propria
    listOf(0.10f to 0.62f, 0.28f to 0.64f, 0.42f to 0.60f, 0.57f to 0.65f, 0.74f to 0.63f).forEach { (lx, ly) ->
        drawCircle(color = StainHematoxylin.copy(alpha = 0.7f), radius = w * 0.011f, center = Offset(w * lx, h * ly))
    }
}
