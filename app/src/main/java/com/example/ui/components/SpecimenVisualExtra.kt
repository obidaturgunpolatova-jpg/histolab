package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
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

internal fun DrawScope.drawHistotechSchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFFBF3F6))
    // Well-fixed parenchyma quadrant (top-left)
    for (row in 0..4) {
        for (col in 0..4) {
            val cx = w * (0.08f + col * 0.085f)
            val cy = h * (0.12f + row * 0.085f)
            drawCircle(StainEosinMedium.copy(alpha = 0.55f), radius = w * 0.032f, center = Offset(cx, cy))
            drawCircle(StainHematoxylin, radius = w * 0.014f, center = Offset(cx, cy))
        }
    }
    // Air bubble artifact (0.72, 0.28)
    val bx = w * 0.72f
    val by = h * 0.28f
    drawCircle(Color.White, radius = w * 0.13f, center = Offset(bx, by))
    drawCircle(Color(0xFF262B33), radius = w * 0.13f, center = Offset(bx, by), style = Stroke(width = w * 0.018f))
    drawCircle(Color(0xFF8C97A4), radius = w * 0.10f, center = Offset(bx, by), style = Stroke(width = w * 0.008f))
    // Tissue fold artifact (0.34, 0.70)
    val fold = Path().apply {
        moveTo(w * 0.08f, h * 0.56f)
        quadraticTo(w * 0.34f, h * 0.72f, w * 0.56f, h * 0.86f)
    }
    drawPath(fold, color = StainHematoxylin.copy(alpha = 0.78f), style = Stroke(width = w * 0.068f, cap = StrokeCap.Round))
    drawPath(fold, color = Color(0xFF341852).copy(alpha = 0.7f), style = Stroke(width = w * 0.022f, cap = StrokeCap.Round))
    // Shrinkage cleft (0.74, 0.68)
    val cleft = Path().apply {
        moveTo(w * 0.60f, h * 0.64f)
        quadraticTo(w * 0.74f, h * 0.56f, w * 0.88f, h * 0.72f)
        quadraticTo(w * 0.74f, h * 0.82f, w * 0.60f, h * 0.64f)
        close()
    }
    drawPath(cleft, color = Color.White)
    drawPath(cleft, color = StainEosinDeep.copy(alpha = 0.7f), style = Stroke(width = w * 0.010f))
}

internal fun DrawScope.drawBoneOsteonSchematic() {
    val w = size.width
    val h = size.height
    val c = Offset(w * 0.50f, h * 0.50f)
    val maxR = minOf(w, h) * 0.43f
    drawRect(color = Color(0xFFEDE6DA))
    // Interstitial lamellae hints
    for (i in 0..7) {
        val a = (2 * PI * i / 8).toFloat()
        drawCircle(Color(0xFFDAD0C0), radius = maxR * 0.3f, center = Offset(c.x + cos(a) * maxR * 1.1f, c.y + sin(a) * maxR * 1.1f))
    }
    // Cement line & concentric lamellae
    drawCircle(Color(0xFFF6F1E8), radius = maxR, center = c)
    drawCircle(Color(0xFF6B533E), radius = maxR, center = c, style = Stroke(width = w * 0.012f))
    val rings = listOf(0.84f, 0.68f, 0.52f, 0.36f)
    rings.forEachIndexed { idx, frac ->
        val r = maxR * frac
        drawCircle(Color(0xFFB5A48B).copy(alpha = 0.65f), radius = r, center = c, style = Stroke(width = w * 0.008f))
        val count = 6 + (3 - idx) * 2
        for (i in 0 until count) {
            val theta = (2 * PI * i / count + idx * 0.35).toFloat()
            val px = c.x + cos(theta) * r
            val py = c.y + sin(theta) * r
            // Canaliculi radial lines
            drawLine(
                color = Color(0xFF7D6650).copy(alpha = 0.45f),
                start = Offset(c.x + cos(theta) * (r - maxR * 0.14f), c.y + sin(theta) * (r - maxR * 0.14f)),
                end = Offset(c.x + cos(theta) * (r + maxR * 0.12f), c.y + sin(theta) * (r + maxR * 0.12f)),
                strokeWidth = 2f
            )
            // Osteocyte lacuna
            drawOval(
                color = Color(0xFF423125),
                topLeft = Offset(px - w * 0.022f, py - w * 0.012f),
                size = Size(w * 0.044f, w * 0.024f)
            )
        }
    }
    // Central Haversian canal
    drawCircle(Color(0xFFFDF8F5), radius = maxR * 0.20f, center = c)
    drawCircle(StainHematoxylin.copy(alpha = 0.7f), radius = maxR * 0.20f, center = c, style = Stroke(width = w * 0.010f))
    drawCircle(StainEosinDeep.copy(alpha = 0.75f), radius = maxR * 0.08f, center = Offset(c.x - maxR * 0.04f, c.y + maxR * 0.03f))
}

internal fun DrawScope.drawSkeletalMuscleSchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFFAF5F6))
    val bandCenters = listOf(0.22f, 0.46f, 0.72f)
    bandCenters.forEachIndexed { idx, cyFrac ->
        val top = h * (cyFrac - 0.095f)
        val fiberH = h * 0.19f
        drawRect(StainEosinMedium, topLeft = Offset(0f, top), size = Size(w, fiberH))
        // Alternating A/I sarcomere striations
        val stripeCount = 26
        val sw = w / stripeCount
        for (i in 0 until stripeCount) {
            drawRect(
                color = if (i % 2 == 0) StainEosinDeep.copy(alpha = 0.65f) else StainEosinLight.copy(alpha = 0.85f),
                topLeft = Offset(i * sw, top),
                size = Size(sw * 0.6f, fiberH)
            )
            if (i % 2 == 1) {
                drawLine(
                    color = StainHematoxylin.copy(alpha = 0.35f),
                    start = Offset(i * sw + sw * 0.3f, top),
                    end = Offset(i * sw + sw * 0.3f, top + fiberH),
                    strokeWidth = 2f
                )
            }
        }
        // Endomysium sleeve line
        drawLine(StainTealFiber.copy(alpha = 0.55f), Offset(0f, top), Offset(w, top), strokeWidth = 3.5f)
        drawLine(StainTealFiber.copy(alpha = 0.55f), Offset(0f, top + fiberH), Offset(w, top + fiberH), strokeWidth = 3.5f)
        // Peripheral subsarcolemmal nuclei
        val nucleiX = if (idx == 0) listOf(0.28f, 0.76f) else if (idx == 1) listOf(0.16f, 0.60f) else listOf(0.36f, 0.82f)
        nucleiX.forEachIndexed { ni, nx ->
            val ny = if (ni % 2 == 0) top + h * 0.015f else top + fiberH - h * 0.032f
            drawOval(StainHematoxylin, topLeft = Offset(w * nx - w * 0.045f, ny), size = Size(w * 0.09f, h * 0.022f))
        }
    }
}

internal fun DrawScope.drawLiverSchematic() {
    val w = size.width
    val h = size.height
    val c = Offset(w * 0.50f, h * 0.50f)
    val r = minOf(w, h) * 0.42f
    drawRect(color = Color(0xFFF6EAEE))
    val hexPath = Path()
    for (i in 0 until 6) {
        val theta = (PI / 3 * i - PI / 6).toFloat()
        val px = c.x + cos(theta) * r
        val py = c.y + sin(theta) * r
        if (i == 0) hexPath.moveTo(px, py) else hexPath.lineTo(px, py)
    }
    hexPath.close()
    drawPath(hexPath, color = Color(0xFFF4D1DC))
    drawPath(hexPath, color = StainEosinDeep.copy(alpha = 0.45f), style = Stroke(width = w * 0.012f))
    // Radiating hepatocyte plates & sinusoids
    for (i in 0 until 18) {
        val theta = (2 * PI * i / 18).toFloat()
        val p1 = Offset(c.x + cos(theta) * r * 0.16f, c.y + sin(theta) * r * 0.16f)
        val p2 = Offset(c.x + cos(theta) * r * 0.88f, c.y + sin(theta) * r * 0.88f)
        drawLine(Color(0xFFFFFFFF).copy(alpha = 0.7f), p1, p2, strokeWidth = w * 0.018f)
        drawLine(StainEosinDeep.copy(alpha = 0.65f), p1, p2, strokeWidth = w * 0.008f)
        // Hepatocyte nuclei
        val mid = Offset(c.x + cos(theta) * r * 0.52f, c.y + sin(theta) * r * 0.52f)
        drawCircle(StainHematoxylin.copy(alpha = 0.85f), radius = w * 0.013f, center = mid)
    }
    // Central vein
    drawCircle(Color.White, radius = r * 0.14f, center = c)
    drawCircle(StainHematoxylin.copy(alpha = 0.8f), radius = r * 0.14f, center = c, style = Stroke(width = w * 0.008f))
    // Portal triad at top-right corner (0.78, 0.24)
    val tx = w * 0.78f
    val ty = h * 0.24f
    drawCircle(StainBlueMatrix, radius = w * 0.085f, center = Offset(tx, ty))
    drawCircle(Color.White, radius = w * 0.036f, center = Offset(tx - w * 0.02f, ty)) // portal vein
    drawCircle(StainEosinDeep, radius = w * 0.036f, center = Offset(tx - w * 0.02f, ty), style = Stroke(width = 3f))
    drawCircle(Color.White, radius = w * 0.018f, center = Offset(tx + w * 0.032f, ty - w * 0.015f)) // artery
    drawCircle(StainHematoxylin, radius = w * 0.018f, center = Offset(tx + w * 0.032f, ty - w * 0.015f), style = Stroke(width = 3.5f))
    drawCircle(StainTealFiber, radius = w * 0.020f, center = Offset(tx + w * 0.025f, ty + w * 0.032f)) // bile duct
}

internal fun DrawScope.drawKidneySchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFFBF2F5))
    // Renal corpuscle on left (0.42, 0.48)
    val gc = Offset(w * 0.40f, h * 0.48f)
    val outerR = minOf(w, h) * 0.28f
    drawCircle(Color.White, radius = outerR, center = gc)
    drawCircle(StainHematoxylinSoft, radius = outerR, center = gc, style = Stroke(width = w * 0.014f))
    // Glomerular capillary loops
    val offsets = listOf(-0.30f to -0.18f, 0.16f to -0.26f, 0.26f to 0.14f, -0.14f to 0.28f, 0.0f to 0.0f)
    offsets.forEach { (ox, oy) ->
        val lc = Offset(gc.x + ox * outerR, gc.y + oy * outerR)
        drawCircle(StainEosinMedium, radius = outerR * 0.34f, center = lc)
        drawCircle(StainHematoxylin.copy(alpha = 0.85f), radius = outerR * 0.09f, center = Offset(lc.x + 8f, lc.y - 6f))
    }
    // Proximal convoluted tubule (top-right: brush-bordered eosinophilic)
    val pct = Offset(w * 0.78f, h * 0.36f)
    drawCircle(StainEosinDeep.copy(alpha = 0.72f), radius = w * 0.13f, center = pct)
    drawCircle(StainEosinLight.copy(alpha = 0.9f), radius = w * 0.055f, center = pct)
    for (i in 0 until 8) {
        val a = (2 * PI * i / 8).toFloat()
        drawCircle(StainHematoxylin, radius = w * 0.015f, center = Offset(pct.x + cos(a) * w * 0.092f, pct.y + sin(a) * w * 0.092f))
    }
    // Distal convoluted tubule (bottom-right: pale wide lumen)
    val dct = Offset(w * 0.76f, h * 0.74f)
    drawCircle(StainEosinLight, radius = w * 0.12f, center = dct)
    drawCircle(Color.White, radius = w * 0.072f, center = dct)
    drawCircle(StainEosinDeep.copy(alpha = 0.6f), radius = w * 0.12f, center = dct, style = Stroke(width = 3f))
    for (i in 0 until 9) {
        val a = (2 * PI * i / 9).toFloat()
        drawCircle(StainHematoxylin, radius = w * 0.013f, center = Offset(dct.x + cos(a) * w * 0.095f, dct.y + sin(a) * w * 0.095f))
    }
}

internal fun DrawScope.drawLungSchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFFAF6F8))
    // Alveolar air sacs across right half
    val alveoli = listOf(
        Triple(0.68f, 0.24f, 0.14f),
        Triple(0.84f, 0.42f, 0.13f),
        Triple(0.70f, 0.56f, 0.15f),
        Triple(0.84f, 0.74f, 0.12f),
        Triple(0.62f, 0.80f, 0.12f),
        Triple(0.18f, 0.18f, 0.12f),
        Triple(0.16f, 0.82f, 0.12f)
    )
    alveoli.forEach { (ax, ay, ar) ->
        drawCircle(Color.White, radius = w * ar, center = Offset(w * ax, h * ay))
        drawCircle(StainEosinDeep.copy(alpha = 0.7f), radius = w * ar, center = Offset(w * ax, h * ay), style = Stroke(width = w * 0.010f))
        // Type II pneumocyte cuboidal bump
        drawCircle(StainTealFiber, radius = w * 0.022f, center = Offset(w * (ax - ar * 0.55f), h * (ay + ar * 0.35f)))
    }
    // Star-shaped bronchiole on left (0.34, 0.48)
    val bc = Offset(w * 0.34f, h * 0.48f)
    val br = minOf(w, h) * 0.24f
    // Smooth muscle ring
    drawCircle(StainEosinMedium.copy(alpha = 0.85f), radius = br * 1.15f, center = bc)
    drawCircle(StainEosinDeep, radius = br * 1.15f, center = bc, style = Stroke(width = w * 0.012f))
    val star = Path()
    val pts = 20
    for (i in 0..pts) {
        val t = (2 * PI * i / pts).toFloat()
        val rr = if (i % 2 == 0) br * 0.82f else br * 0.52f
        val px = bc.x + cos(t) * rr
        val py = bc.y + sin(t) * rr
        if (i == 0) star.moveTo(px, py) else star.lineTo(px, py)
    }
    star.close()
    drawPath(star, color = Color.White)
    drawPath(star, color = StainHematoxylin, style = Stroke(width = w * 0.016f))
}

internal fun DrawScope.drawSkinSchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFFCF7F5))
    // Stratum corneum (0.08..0.28)
    drawRect(Color(0xFFE7C7B2), topLeft = Offset(0f, h * 0.08f), size = Size(w, h * 0.20f))
    for (i in 0..4) {
        drawLine(Color(0xFFC49E84), Offset(0f, h * (0.11f + i * 0.036f)), Offset(w, h * (0.11f + i * 0.036f)), strokeWidth = 2.5f)
    }
    // Stratum granulosum (0.28..0.38)
    drawRect(StainHematoxylinSoft.copy(alpha = 0.65f), topLeft = Offset(0f, h * 0.28f), size = Size(w, h * 0.10f))
    // Stratum spinosum & basale with dermal papillae wave
    val epPath = Path().apply {
        moveTo(0f, h * 0.38f)
        lineTo(w, h * 0.38f)
        lineTo(w, h * 0.60f)
        for (i in 5 downTo 0) {
            val sx = w * (i / 5f)
            val cx = sx - w * 0.10f
            val peakY = if (i % 2 == 0) h * 0.46f else h * 0.62f
            quadraticTo(cx, peakY, sx - w * 0.20f, h * 0.56f)
        }
        close()
    }
    drawPath(epPath, color = StainEosinMedium)
    drawPath(epPath, color = StainHematoxylin, style = Stroke(width = 4f))
    // Dermis (loose -> dense CT)
    drawRect(StainEosinLight.copy(alpha = 0.7f), topLeft = Offset(0f, h * 0.58f), size = Size(w, h * 0.42f))
    // Coiled eccrine sweat gland (0.72, 0.78)
    listOf(0.68f to 0.75f, 0.76f to 0.76f, 0.70f to 0.84f, 0.78f to 0.84f).forEach { (gx, gy) ->
        drawCircle(StainHematoxylinSoft, radius = w * 0.038f, center = Offset(w * gx, h * gy))
        drawCircle(Color.White, radius = w * 0.015f, center = Offset(w * gx, h * gy))
    }
    // Sweat duct rising
    drawLine(StainHematoxylin.copy(alpha = 0.55f), Offset(w * 0.74f, h * 0.72f), Offset(w * 0.74f, h * 0.22f), strokeWidth = 5f)
}

internal fun DrawScope.drawLymphNodeSchematic() {
    val w = size.width
    val h = size.height
    drawRect(color = Color(0xFFE7DFEF))
    // Capsule
    drawRoundRect(
        color = StainEosinMedium,
        topLeft = Offset(w * 0.04f, h * 0.06f),
        size = Size(w * 0.92f, h * 0.88f),
        cornerRadius = CornerRadius(w * 0.16f, w * 0.16f)
    )
    // Subcapsular sinus (white rim)
    drawRoundRect(
        color = Color(0xFFFDFBFE),
        topLeft = Offset(w * 0.08f, h * 0.15f),
        size = Size(w * 0.84f, h * 0.74f),
        cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
    )
    // Cortical lymphocyte background
    drawRoundRect(
        color = StainHematoxylinSoft.copy(alpha = 0.78f),
        topLeft = Offset(w * 0.10f, h * 0.26f),
        size = Size(w * 0.80f, h * 0.60f),
        cornerRadius = CornerRadius(w * 0.10f, w * 0.10f)
    )
    // Secondary lymphoid follicles with pale germinal centers
    listOf(0.34f to 0.48f, 0.68f to 0.46f).forEach { (fx, fy) ->
        drawCircle(StainHematoxylin, radius = w * 0.145f, center = Offset(w * fx, h * fy))
        drawCircle(Color(0xFFEDE7F4), radius = w * 0.095f, center = Offset(w * fx, h * fy))
    }
    // Paracortex high endothelial venules (HEVs)
    listOf(0.50f to 0.72f, 0.72f to 0.72f).forEach { (vx, vy) ->
        drawCircle(Color.White, radius = w * 0.032f, center = Offset(w * vx, h * vy))
        drawCircle(StainTealFiber, radius = w * 0.032f, center = Offset(w * vx, h * vy), style = Stroke(width = 6f))
    }
}
