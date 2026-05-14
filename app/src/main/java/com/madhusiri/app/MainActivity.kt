package com.madhusiri.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.madhusiri.app.ui.navigation.NavGraph
import com.madhusiri.app.ui.theme.MadhuSiriTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MadhuSiriTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
