package com.feliks.app

// Fundamental Android resources
import android.os.Bundle

// Responsible class that represent a Android screen
import androidx.activity.ComponentActivity

// Enables building with Jetpack Compose
import androidx.activity.compose.setContent

// APP UI
import com.feliks.app.ui.screens.home.HomeScreen
import com.feliks.app.ui.theme.FeliksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // starts using APP theme
        setContent{
            FeliksTheme{
                // Show Homescreen
                HomeScreen()
            }
        }
    } 
}