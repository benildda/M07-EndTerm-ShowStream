package com.mv.showstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mv.showstream.navigation.Navegacion
import com.mv.showstream.ui.theme.ShowStreamTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShowStreamTheme {
                Navegacion()
            }
        }
    }
}