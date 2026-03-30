package com.example.spisoksdetalyami

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.spisoksdetalyami.ui.AppNavigation
import com.example.spisoksdetalyami.ui.theme.SpisokSDetalyamiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpisokSDetalyamiTheme {
                AppNavigation()
            }
        }
    }
}