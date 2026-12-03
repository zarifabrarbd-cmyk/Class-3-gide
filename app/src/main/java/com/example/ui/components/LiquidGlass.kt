package com.example.ui.components

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Full-bleed ambient luminous backdrop that lets translucent Liquid Glass surfaces
 * refract soft color depth across every screen.
 */
@Composable
fun LiquidGlassBackdrop(
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val baseBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF090F1E),
                Color(0xFF0E172D),
                Color(0xFF090D1A)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFEEF4FF),
                Color(0xFFFDF8F0),
                Color(0xFFEAF6F3)
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(baseBrush)
    ) {
        val blurMod = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Modifier.fillMaxSize().blur(48.dp)
        } else {
            Modifier.fillMaxSize()
        }

        Canvas(modifier = blurMod) {
            val w = size.width
            val h = size.height

            // Top-left cobalt orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        if (isDark) Color(0x552563EB) else Color(0x4D60A5FA),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.14f, h * 0.12f),
                    radius = w * 0.68f
                ),
                radius = w * 0.68f,
                center = Offset(w * 0.14f, h * 0.12f)
            )

            // Mid-right warm amber orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        if (isDark) Color(0x44D97706) else Color(0x4AFBBF24),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.90f, h * 0.34f),
                    radius = w * 0.58f
                ),
                radius = w * 0.58f,
                center = Offset(w * 0.90f, h * 0.34f)
            )

            // Bottom-left emerald orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        if (isDark) Color(0x44059669) else Color(0x4234D399),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.18f, h * 0.78f),
                    radius = w * 0.62f
                ),
                radius = w * 0.62f,
                center = Offset(w * 0.18f, h * 0.78f)
            )

            // Bottom-right violet/rose orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        if (isDark) Color(0x447C3AED) else Color(0x3AA78BFA),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.85f, h * 0.88f),
                    radius = w * 0.54f
                ),
                radius = w * 0.54f,
                center = Offset(w * 0.85f, h * 0.88f)
            )
        }
    }
}

/**
 * Translucent frosted glass container with top-left specular rim highlight and subtle tinting.
 */
@Composable
fun LiquidGlassSurface(
    isDark: Boolean,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    tintColor: Color? = null,
    elevated: Boolean = false,
    onClick: (() -> Unit)? = null,
    borderWidth: Dp = 1.25.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val fillColors = if (isDark) {
        val baseTop = if (elevated) Color(0xCC222D4A) else Color(0xA81B253E)
        val baseBottom = if (elevated) Color(0xB3151E34) else Color(0x8A12192C)
        listOf(
            tintColor?.copy(alpha = 0.22f)?.let { blendGlass(baseTop, it) } ?: baseTop,
            tintColor?.copy(alpha = 0.12f)?.let { blendGlass(baseBottom, it) } ?: baseBottom
        )
    } else {
        val baseTop = if (elevated) Color(0xE0FFFFFF) else Color(0xC8FFFFFF)
        val baseBottom = if (elevated) Color(0xB8FFFFFF) else Color(0x94FFFFFF)
        listOf(
            tintColor?.copy(alpha = 0.16f)?.let { blendGlass(baseTop, it) } ?: baseTop,
            tintColor?.copy(alpha = 0.08f)?.let { blendGlass(baseBottom, it) } ?: baseBottom
        )
    }

    val specularBorder = Brush.linearGradient(
        colors = if (isDark) {
            listOf(
                Color.White.copy(alpha = 0.36f),
                tintColor?.copy(alpha = 0.28f) ?: Color.White.copy(alpha = 0.14f),
                Color.White.copy(alpha = 0.08f)
            )
        } else {
            listOf(
                Color.White.copy(alpha = 0.95f),
                tintColor?.copy(alpha = 0.32f) ?: Color.White.copy(alpha = 0.55f),
                Color.White.copy(alpha = 0.35f)
            )
        }
    )

    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        modifier = modifier.clip(shape),
        shape = shape,
        color = Color.Transparent,
        shadowElevation = if (elevated) 10.dp else 3.dp,
        border = BorderStroke(borderWidth, specularBorder)
    ) {
        Box(
            modifier = Modifier
                .background(Brush.verticalGradient(fillColors))
                .then(
                    if (onClick != null) {
                        Modifier.clickable(
                            interactionSource = interactionSource,
                            indication = ripple(),
                            onClick = onClick
                        )
                    } else {
                        Modifier
                    }
                ),
            content = content
        )
    }
}

private fun blendGlass(base: Color, tint: Color): Color {
    val alpha = tint.alpha
    return Color(
        red = base.red * (1f - alpha) + tint.red * alpha,
        green = base.green * (1f - alpha) + tint.green * alpha,
        blue = base.blue * (1f - alpha) + tint.blue * alpha,
        alpha = base.alpha
    )
}
