package com.example.inventarisbarang.ui.theme

import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Definisi warna dan gradien untuk tema Ultra Modern.
 */

object AppGradients {
    val Primary = Brush.linearGradient(
        colors = listOf(Color(0xFF3F51B5), Color(0xFF00BCD4))
    )
    val Glass = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.8f),
            Color.White.copy(alpha = 0.4f)
        )
    )
    val Surface = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF8F9FA),
            Color(0xFFE9ECEF)
        )
    )
}

/**
 * Definisi warna untuk tema aplikasi.
 *
 * Material3 menggunakan sistem "color roles" dimana setiap warna
 * memiliki peran tertentu (primary, secondary, surface, error, dll).
 *
 * Warna utama menggunakan ungu (Purple) sesuai mockup.
 */

// Warna untuk Light Theme (tema terang) - Indigo & Cyan Modern
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF3F51B5),             // Indigo
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE8EAF6),
    onPrimaryContainer = Color(0xFF1A237E),
    secondary = Color(0xFF00BCD4),           // Cyan
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE0F7FA),
    onSecondaryContainer = Color(0xFF006064),
    surface = Color(0xFFF8F9FA),             // Very Light Grey
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFFFFFFF),       // White for cards
    onSurfaceVariant = Color(0xFF49454E),
    outline = Color(0xFFDEE2E6)
)

// Warna untuk Dark Theme (tema gelap) - Deep Blue & Cyan
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFC5CAE9),
    onPrimary = Color(0xFF1A237E),
    primaryContainer = Color(0xFF303F9F),
    onPrimaryContainer = Color(0xFFE8EAF6),
    secondary = Color(0xFF80DEEA),
    onSecondary = Color(0xFF006064),
    secondaryContainer = Color(0xFF00838F),
    onSecondaryContainer = Color(0xFFE0F7FA),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = Color(0xFF1E1E1E),
    onSurfaceVariant = Color(0xFFCAC4CF),
    outline = Color(0xFF49454E)
)

/**
 * Tema utama aplikasi Inventaris Barang.
 *
 * Menggunakan Dynamic Color (Material You) pada Android 12+ (API 31+),
 * yang secara otomatis menyesuaikan warna app dengan wallpaper user.
 *
 * Pada Android 11 ke bawah, menggunakan warna statis yang sudah didefinisikan di atas.
 *
 * @param darkTheme Apakah menggunakan tema gelap (mengikuti setting sistem)
 * @param dynamicColor Apakah menggunakan Dynamic Color (default: true)
 * @param content Konten Composable yang dibungkus tema ini
 */
@Composable
fun InventarisBarangTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Dynamic Color hanya tersedia di Android 12+ (API 31+)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

/**
 * Composable untuk merender latar belakang "Mesh Gradient" yang dinamis.
 * Memberikan efek kedalaman visual dengan lingkaran gradien yang terbiaskan (blurred).
 */
@Composable
fun MeshBackground(content: @Composable () -> Unit) {
    val isDark = isSystemInDarkTheme()
    val bgColor = if (isDark) Color(0xFF0F172A) else Color(0xFFF8F9FA)
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        // Lingkaran Gradien 1 (Indigo)
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF3F51B5).copy(alpha = 0.15f), Color.Transparent),
                    center = Offset(size.width * 0.2f, size.height * 0.2f),
                    radius = size.width * 0.8f
                ),
                center = Offset(size.width * 0.2f, size.height * 0.2f),
                radius = size.width * 0.8f
            )
        }
        
        // Lingkaran Gradien 2 (Cyan)
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .blur(100.dp)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF00BCD4).copy(alpha = 0.12f), Color.Transparent),
                    center = Offset(size.width * 0.8f, size.height * 0.8f),
                    radius = size.width * 0.9f
                ),
                center = Offset(size.width * 0.8f, size.height * 0.8f),
                radius = size.width * 0.9f
            )
        }
        
        // Konten Utama di atas Background
        content()
    }
}
