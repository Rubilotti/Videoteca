package com.example.juegoteca_1.screens

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.juegoteca_1.R
import com.example.juegoteca_1.components.StarRating
import com.example.juegoteca_1.data.Game
import com.example.juegoteca_1.viewmodels.GameViewModel
import kotlinx.coroutines.launch
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.runtime.remember
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit
) {
    val selectedGame by viewModel.selectedGame.collectAsState()
    val game = selectedGame ?: return

    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = { 2 })
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    // ✅ Estados del BottomSheet
    val sheetState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(
            initialValue = SheetValue.PartiallyExpanded,
            skipHiddenState = true
        )
    )

    // ✅ Definir manualmente los tamaños según el estado del sheet
    val sheetExpandedImageSize = 160.dp
    val sheetExpandedDiscSize = 120.dp
    val sheetCollapsedImageSize = 400.dp
    val sheetCollapsedDiscSize = 360.dp

    val sheetExpandedHeight = screenHeight * 0.70f
    val sheetCollapsedHeight = screenHeight * 0.45f

    // Animaciones de tamaño según estado
    val imageSize by animateDpAsState(
        targetValue = if (sheetState.bottomSheetState.currentValue == SheetValue.Expanded) sheetExpandedImageSize else sheetCollapsedImageSize,
        label = "imageSize"
    )

    val discSize by animateDpAsState(
        targetValue = if (sheetState.bottomSheetState.currentValue == SheetValue.Expanded) sheetExpandedDiscSize else sheetCollapsedDiscSize,
        label = "discSize"
    )

    val currentSheetPeekHeight = if (sheetState.bottomSheetState.currentValue == SheetValue.Expanded) {
        sheetExpandedHeight
    } else {
        sheetCollapsedHeight
    }

    BottomSheetScaffold(
        scaffoldState = sheetState,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(game.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Atrás")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleFavorite(game) }) {
                        Icon(
                            if (game.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            "Favorito"
                        )
                    }
                }
            )
        },
        sheetPeekHeight = currentSheetPeekHeight,
        sheetContent = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Handle visual
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                )
                Spacer(modifier = Modifier.height(8.dp))

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 350.dp)
                ) { page ->
                    when (page) {
                        0 -> GameDetailsContent(
                            game = game,
                            onShowImages = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(1)
                                }
                            }
                        )
                        1 -> GameImagesContent(game = game)
                    }
                }
            }
        },
        sheetDragHandle = null
    ) { padding ->
        val context = LocalContext.current
        val boxArtImageName = game.releases.firstOrNull()?.images?.getOrNull(0)
        val boxArtResId = context.resources.getIdentifier(
            boxArtImageName, "drawable", context.packageName
        )

        val cdImageId = context.resources.getIdentifier(
            "${game.releases.firstOrNull()?.catalogNumber?.lowercase()}_cd",
            "drawable",
            context.packageName
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
                .height(350.dp),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = if (boxArtResId != 0) boxArtResId else R.drawable.placeholder_image,
                    contentDescription = "Game cover",
                    modifier = Modifier
                        .size(imageSize)
                        .clip(MaterialTheme.shapes.medium),
                    contentScale = ContentScale.Fit,
                    error = painterResource(id = R.drawable.placeholder_image)
                )

                Image(
                    painter = if (cdImageId != 0) painterResource(id = cdImageId) else painterResource(id = R.drawable.placeholder_image),
                    contentDescription = "Game disc",
                    modifier = Modifier
                        .size(discSize)
                        .clip(MaterialTheme.shapes.medium),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}
@Composable
fun GameDetailsContent(game: Game, onShowImages: () -> Unit) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = game.name,
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = game.developer,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        StarRating(rating = game.mobyScore / 2)
        Text(
            text = "Puntuación: ${game.mobyScore}/10",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailSection(title = "Información del Juego") {
            DetailItem("Géneros", game.genres.joinToString(", "))
            DetailItem("Modos de Juego", game.gameModes.joinToString(", "))
            DetailItem("Máx. Jugadores", game.maxPlayers.toString())
            DetailItem("Idiomas", game.languages.joinToString(", "))
            DetailItem("Visuales", game.visuals.joinToString(", "))
            DetailItem("Estilo de Arte", game.artStyle.joinToString(", "))
            DetailItem("Gameplay", game.gameplay.joinToString(", "))
            DetailItem("Interfaz", game.interfaceType.joinToString(", "))
            DetailItem("Misceláneo", game.miscellaneous.joinToString(", "))
            DetailItem("Clasificación Sega", game.segaClassification)
            DetailItem("Número de Jugadores", game.playerNumber)
            DetailItem("Retrocompatible", if (game.isRetrocompatible) "Sí" else "No")
            DetailItem("Tienda Digital", game.digitalStore)
            DetailItem("Trophies", if (game.hasTrophies) "Sí" else "No")
            DetailItem("Características", game.features)
        }

        Spacer(modifier = Modifier.height(16.dp))

        DetailSection(title = "Lanzamientos") {
            game.releases.forEach { release ->
                DetailItem("Región", release.region)
                DetailItem("Fecha", release.releaseDate)
                DetailItem("Publicador", release.publisher)
                DetailItem("Catálogo", release.catalogNumber)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Imagenes ->",
            modifier = Modifier.clickable { onShowImages() },
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.Underline,
                fontWeight = FontWeight.Bold
            )
        )
    }
}

@Composable
fun GameImagesContent(game: Game) {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }
    var selectedImage by remember { mutableStateOf("") }
    val images = game.releases.firstOrNull()?.images?.drop(1) ?: emptyList()

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cerrar")
                }
            },
            text = {
                AsyncImage(
                    model = context.resources.getIdentifier(
                        selectedImage, "drawable", context.packageName
                    ),
                    contentDescription = "Imagen grande",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
            }
        )
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(100.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(images) { imageName ->
            val imageResId = context.resources.getIdentifier(imageName, "drawable", context.packageName)
            AsyncImage(
                model = if (imageResId != 0) imageResId else R.drawable.placeholder_image,
                contentDescription = "Miniatura de juego",
                modifier = Modifier
                    .size(100.dp)
                    .clip(MaterialTheme.shapes.small)
                    .clickable {
                        selectedImage = imageName
                        showDialog = true
                    },
                contentScale = ContentScale.Crop,
                error = painterResource(id = R.drawable.placeholder_image)
            )
        }
    }
}

@Composable
fun DetailSection(title: String, content: @Composable () -> Unit) {
    Card {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            content()
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}