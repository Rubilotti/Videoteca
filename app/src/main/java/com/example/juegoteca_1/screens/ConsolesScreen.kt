package com.example.juegoteca_1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.juegoteca_1.data.Console
import com.example.juegoteca_1.viewmodels.GameViewModel

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource // Add this import
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsolesScreen(
    viewModel: GameViewModel,
    onConsoleSelected: (Console) -> Unit
) {
    val consoles by viewModel.consoles.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Consolas de Videojuegos") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(consoles) { console ->
                ConsoleItem(
                    console = console,
                    onClick = { onConsoleSelected(console) }
                )
            }
        }
    }
}

@Composable
fun ConsoleItem(console: Console, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        val context = LocalContext.current
        val imageResId = context.resources.getIdentifier(
            console.image, "drawable", context.packageName
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = imageResId, // Pass the resource ID
                contentDescription = console.name,
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = console.name,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "${console.manufacturer} • ${console.releaseYear}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}