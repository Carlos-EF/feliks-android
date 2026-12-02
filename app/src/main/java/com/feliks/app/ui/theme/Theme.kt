package com.feliks.app.ui.theme

import androidx.compose.material13.MaterialTheme
import androidx.compose.material13.darkColorScheme
import androidx.compose.runtime.Composable


// Set what color will be used by Material 3.
private val FeliksDarkColorScheme = darkColorScheme(
    primary = FeliksGold,
    onPrimary = FeliksBackground,
    
    background = FeliksBackground,
    onBackground = FeliksText,
        
    surface = FeliksSurface,
    onSurface = FeliksText,
        
    surfaceVariant = FeliksSurfaceElevated,
    onSurfaceVariant = FeliksMutedText,
        
    secondary = FeliksBlue,
    onSecondary = FeliksBackground
)

// Apply the theme
@Composable
fun FeliksTheme(
    content: @Composable () -> Unit
) {
    // Estudo pessoal - MaterialTheme é o tema do Jetpack Compose que padroniza cores, tipografia e formas dos componentes.
    MaterialTheme(
        colorScheme = FeliksDarkColorScheme,
            content = content
    )
}