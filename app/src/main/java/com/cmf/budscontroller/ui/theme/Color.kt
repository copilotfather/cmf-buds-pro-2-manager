package com.cmf.budscontroller.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Optional device accent palettes. The app shell uses the restrained system blue by default.
enum class VibeColorTheme(
    val title: String,
    val accent: Color,
    val accentMuted: Color,
    val accentSubtle: Color
) {
    CMF_ORANGE("Signal Red", Color(0xFFE5242A), Color(0xFFC51F25), Color(0x33E5242A)),
    CMF_BLUE("Electric Cyan", Color(0xFF00E5FF), Color(0xFF00B0FF), Color(0x3500E5FF)),
    CMF_MINT("Neon Green", Color(0xFF00E676), Color(0xFF00C853), Color(0x3500E676)),
    CMF_MONO("Pure Platinum", Color(0xFFFFFFFF), Color(0xFFAAAAAA), Color(0x30FFFFFF))
}

// Quiet monochrome surfaces with restrained Nothing red accents.
val CmfBlack = Color(0xFF000000)
val CmfSurface = Color(0xFF111111)
val CmfSurfaceSubtle = Color(0xFF1B1B1B)
val CmfSurfaceHigh = Color(0xFF292929)
val CmfBorder = Color(0xFF303030)
val CmfBorderSubtle = Color(0xFF242424)

// High-Contrast Crisp Typography
val CmfTextPrimary = Color(0xFFF5F5F7)
val CmfTextSecondary = Color(0xFF98989D)
val CmfTextDisabled = Color(0xFF636366)

// Status & Accents (Vivid & punchy)
val CmfGreen = Color(0xFF30D158)
val CmfOrange = Color(0xFFE5242A)
val CmfOrangeSubtle = Color(0x33E5242A)
val CmfRed = Color(0xFFE5242A)

// Matte fills and restrained graphite outlines for reusable cards.
val CmfGlassCardBrush = Brush.verticalGradient(
    listOf(
        Color(0xFF141414),
        Color(0xFF141414)
    )
)

val CmfGlassBorderBrush = Brush.verticalGradient(
    listOf(
        Color(0xFF303030),
        Color(0xFF303030),
        Color(0xFF303030)
    )
)

val CmfGlassPillBrush = Brush.verticalGradient(
    listOf(
        Color(0xFF222222),
        Color(0xFF222222)
    )
)
