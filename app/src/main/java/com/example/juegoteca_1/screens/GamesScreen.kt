package com.example.juegoteca_1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.juegoteca_1.components.AnimatedFilterButton
import com.example.juegoteca_1.components.FilterBottomSheet
import com.example.juegoteca_1.components.StarRating
import com.example.juegoteca_1.data.Game
import com.example.juegoteca_1.viewmodels.GameViewModel
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.juegoteca_1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen(
    viewModel: GameViewModel,
    onGameSelected: (Game) -> Unit,
    onBack: () -> Unit
) {
    val games by viewModel.games.collectAsState()
    val isGridView by viewModel.isGridView.collectAsState()
    val selectedConsole by viewModel.selectedConsole.collectAsState()
    val filters by viewModel.filters.collectAsState()
    val isFilterSheetVisible by viewModel.isFilterSheetVisible.collectAsState()

    // Mostrar el Bottom Sheet si está visible
    if (isFilterSheetVisible) {
        FilterBottomSheet(
            viewModel = viewModel,
            onDismiss = { viewModel.toggleFilterSheet() }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(selectedConsole?.name ?: "Juegos")
                        if (!filters.isEmpty()) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Badge {
                                Text("F")
                            }
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás")
                    }
                },
                actions = {
                    // Solo mostramos filtro si no hay filtros activos o para modificar filtros
                    if (filters.isEmpty()) {
                        IconButton(onClick = { viewModel.toggleFilterSheet() }) {
                            Image(
                                painter = painterResource(id = R.drawable.filter),
                                contentDescription = "Abrir filtros",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    } else {
                        // Con filtros activos, mostramos los dos iconos
                        Row {
                            // Icono para abrir la hoja de filtros y modificar
                            IconButton(onClick = { viewModel.toggleFilterSheet() }) {
                                Image(
                                    painter = painterResource(id = R.drawable.filter),
                                    contentDescription = "Modificar filtros",
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            // Icono para limpiar filtros
                            IconButton(onClick = { viewModel.clearFilters() }) {
                                Image(
                                    painter = painterResource(id = R.drawable.filteron),
                                    contentDescription = "Limpiar filtros",
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }

                    // Botón de cambio de vista
                    IconButton(onClick = { viewModel.toggleViewMode() }) {
                        Icon(
                            if (isGridView) Icons.AutoMirrored.Filled.List else Icons.Default.DateRange,
                            "Cambiar vista"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            // FAB para filtros rápidos
            if (!filters.isEmpty()) {
                ExtendedFloatingActionButton(
                    onClick = { viewModel.toggleFilterSheet() },
                    icon = { Icon(Icons.Default.Call, "Filtros activos") },
                    text = { Text("Filtros activos") }
                )
            }
        }
    ) { innerPadding ->
        if (games.isEmpty()) {
            // Mostrar estado vacío si no hay juegos que coincidan con los filtros
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        Icons.Default.Search,
                        "Sin resultados",
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "No se encontraron juegos",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Intenta ajustar los filtros",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { viewModel.clearFilters() }
                    ) {
                        Text("Limpiar filtros")
                    }
                }
            }
        } else {
            // Mostrar juegos
            if (isGridView) {
                GameGrid(
                    games = games,
                    onGameSelected = onGameSelected,
                    modifier = Modifier.padding(innerPadding)
                )
            } else {
                GameList(
                    games = games,
                    onGameSelected = onGameSelected,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
@Composable
fun GameList(games: List<Game>, onGameSelected: (Game) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(games) { game ->
            GameListItem(game = game, onClick = { onGameSelected(game) })
        }
    }
}

@Composable
fun GameGrid(games: List<Game>, onGameSelected: (Game) -> Unit, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(games) { game ->
            GameGridItem(game = game, onClick = { onGameSelected(game) })
        }
    }
}

@Composable
fun GameListItem(game: Game, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    )  {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val context = LocalContext.current
            val imageFileName = game.releases.firstOrNull()?.images?.firstOrNull()
            val imageResId = context.resources.getIdentifier(
                imageFileName, "drawable", context.packageName
            )

            AsyncImage(
                model = imageResId,
                contentDescription = game.name,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = game.name,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = game.developer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                StarRating(rating = game.mobyScore / 2)
                Text(
                    text = "${game.mobyScore}/10",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            if (game.isFavorite) {
                Icon(
                    Icons.Default.Favorite,
                    "Favorito",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            game.genres.take(2).forEach { genre ->
                SuggestionChip(
                    onClick = {},
                    label = { Text(genre, style = MaterialTheme.typography.labelSmall) }
                )
            }

            if (game.genres.size > 2) {
                Text(
                    text = "+${game.genres.size - 2}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun GameGridItem(game: Game, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .padding(8.dp)
            .height(200.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val context = LocalContext.current
            val imageFileName = game.releases.firstOrNull()?.images?.firstOrNull()
            val imageResId = context.resources.getIdentifier(
                imageFileName, "drawable", context.packageName
            )
            AsyncImage(
                model = imageResId,
                contentDescription = game.name,
                modifier = Modifier.weight(1f).fillMaxWidth()
            )

            Text(
                text = game.name,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 2
            )

            StarRating(rating = game.mobyScore / 2, size = 12.dp)
        }
    }
}