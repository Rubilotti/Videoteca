package com.example.juegoteca_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.juegoteca_1.navigation.NavGraph
import com.example.juegoteca_1.ui.theme.VideotecaTheme
import com.example.juegoteca_1.viewmodels.GameViewModel

class MainActivity : ComponentActivity() {
    private val gameViewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VideotecaTheme {
                AppContent(gameViewModel = gameViewModel)
            }
        }
    }
}

@Composable
fun AppContent(gameViewModel: GameViewModel) {
    MaterialTheme {
        NavGraph(gameViewModel = gameViewModel)
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    VideotecaTheme {
        AppContent(gameViewModel = GameViewModel())
    }
}