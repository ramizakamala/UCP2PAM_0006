package com.example.ternakku.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val TealUtama = Color(0xFF0F766E)
val TealMuda = Color(0xFFD3F2EC)
val TealGelap = Color(0xFF00332E)
val HijauAbu = Color(0xFF4E635F)
val Latar = Color(0xFFF6F9F8)
val Permukaan = Color(0xFFFFFFFF)
val PermukaanVarian = Color(0xFFE6EFED)
val TeksVarian = Color(0xFF42534F)
val Garis = Color(0xFFA9BDB8)
val MerahError = Color(0xFFB3261E)
val MerahMudaError = Color(0xFFF9DEDC)
val CoklatTerjual = Color(0xFF8A5A2B)
val KremTerjual = Color(0xFFF6E7D2)

private val SkemaTerang = lightColorScheme(
    primary = TealUtama,
    onPrimary = Color.White,
    primaryContainer = TealMuda,
    onPrimaryContainer = TealGelap,
    secondary = HijauAbu,
    onSecondary = Color.White,
    secondaryContainer = PermukaanVarian,
    onSecondaryContainer = TealGelap,
    tertiary = CoklatTerjual,
    onTertiary = Color.White,
    tertiaryContainer = KremTerjual,
    onTertiaryContainer = Color(0xFF2E1C05),
    background = Latar,
    onBackground = Color(0xFF121C1A),
    surface = Permukaan,
    onSurface = Color(0xFF121C1A),
    surfaceVariant = PermukaanVarian,
    onSurfaceVariant = TeksVarian,
    outline = Garis,
    outlineVariant = Color(0xFFCFDDDA),
    error = MerahError,
    onError = Color.White,
    errorContainer = MerahMudaError,
    onErrorContainer = Color(0xFF410E0B)
)

@Composable
fun TernakKUTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = TealUtama.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = SkemaTerang,
        typography = MaterialTheme.typography,
        content = content
    )
}
