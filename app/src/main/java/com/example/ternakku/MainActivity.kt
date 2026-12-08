package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ternakku.ui.theme.TernakKUTheme
import com.example.ternakku.uicontroller.route.TernakkuApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TernakKUTheme {
                TernakkuApp()
            }
        }
    }
}
