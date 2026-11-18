package com.plataforma.incidencias

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.plataforma.incidencias.navigation.AppNavigation
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The app is always light (D03), so the system bars always use dark icons, even when the
        // device is in dark mode.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(LightScrim, DarkScrim),
        )
        setContent {
            PlataformaIncidenciasTheme {
                AppNavigation()
            }
        }
    }

    private companion object {
        // Same scrims that enableEdgeToEdge() uses by default for the navigation bar.
        val LightScrim = Color.argb(0xe6, 0xFF, 0xFF, 0xFF)
        val DarkScrim = Color.argb(0x80, 0x1b, 0x1b, 0x1b)
    }
}
