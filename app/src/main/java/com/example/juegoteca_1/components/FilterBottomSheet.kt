package com.example.juegoteca_1.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.juegoteca_1.viewmodels.GameViewModel
import com.example.juegoteca_1.data.FilterType
import com.example.juegoteca_1.data.FilterOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    viewModel: GameViewModel,
    onDismiss: () -> Unit
) {
    val availableFilters by viewModel.availableFilters.collectAsState()
    val filters by viewModel.filters.collectAsState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Filtros",
                    style = MaterialTheme.typography.headlineSmall
                )

                Row {
                    if (!filters.isEmpty()) {
                        TextButton(
                            onClick = { viewModel.clearFilters() }
                        ) {
                            Text("Limpiar")
                        }
                    }

                    Button(
                        onClick = onDismiss
                    ) {
                        Text("Aplicar")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Contenido de filtros
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Filtro por Géneros
                item {
                    FilterSection(
                        title = "Géneros",
                        options = availableFilters.filter { it.type is FilterType.Genre },
                        onOptionSelected = { option, selected ->
                            viewModel.updateFilter(option, selected)
                        }
                    )
                }

                // Filtro por Modos de Juego
                item {
                    FilterSection(
                        title = "Modos de Juego",
                        options = availableFilters.filter { it.type is FilterType.GameMode },
                        onOptionSelected = { option, selected ->
                            viewModel.updateFilter(option, selected)
                        }
                    )
                }

                // Filtro por Cantidad de Jugadores
                item {
                    FilterSection(
                        title = "Jugadores",
                        options = availableFilters.filter { it.type is FilterType.PlayerCount },
                        onOptionSelected = { option, selected ->
                            viewModel.updateFilter(option, selected)
                        }
                    )
                }

                // Filtro por Regiones
                item {
                    FilterSection(
                        title = "Regiones",
                        options = availableFilters.filter { it.type is FilterType.Region },
                        onOptionSelected = { option, selected ->
                            viewModel.updateFilter(option, selected)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FilterSection(
    title: String,
    options: List<FilterOption>,
    onOptionSelected: (FilterOption, Boolean) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { option ->
                FilterChip(
                    option = option,
                    onSelected = { selected ->
                        onOptionSelected(option, selected)
                    }
                )
            }
        }
    }
}


@Composable
fun FilterChip(
    option: FilterOption,
    onSelected: (Boolean) -> Unit
) {
    val isSelected = option.isSelected

    FilterChip(
        selected = isSelected,
        onClick = { onSelected(!isSelected) },
        label = {
            Text(
                text = option.label,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        leadingIcon = if (isSelected) {
            {
                Icon(
                    Icons.Default.Check,
                    contentDescription = "Seleccionado",
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        } else {
            null
        }
    )
}