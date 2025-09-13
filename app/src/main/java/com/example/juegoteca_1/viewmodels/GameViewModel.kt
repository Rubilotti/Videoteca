package com.example.juegoteca_1.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.juegoteca_1.data.Console
import com.example.juegoteca_1.data.DataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.juegoteca_1.data.FilterType
import com.example.juegoteca_1.data.FilterOption
import com.example.juegoteca_1.data.Game
import com.example.juegoteca_1.data.GameFilters
import kotlinx.coroutines.flow.*

class GameViewModel : ViewModel() {
    private val _consoles = MutableStateFlow(DataSource.consoles)
    val consoles: StateFlow<List<Console>> = _consoles.asStateFlow()

    private val _selectedConsole = MutableStateFlow<Console?>(null)
    val selectedConsole: StateFlow<Console?> = _selectedConsole.asStateFlow()

    private val _games = MutableStateFlow(DataSource.segaSaturnGames)
    val games: StateFlow<List<Game>> = _games.asStateFlow()

    private val _selectedGame = MutableStateFlow<Game?>(null)
    val selectedGame: StateFlow<Game?> = _selectedGame.asStateFlow()

    private val _isGridView = MutableStateFlow(false)
    val isGridView: StateFlow<Boolean> = _isGridView.asStateFlow()
    private val _filters = MutableStateFlow(GameFilters())
    val filters: StateFlow<GameFilters> = _filters.asStateFlow()

    private val _availableFilters = MutableStateFlow<List<FilterOption>>(emptyList())
    val availableFilters: StateFlow<List<FilterOption>> = _availableFilters.asStateFlow()

    private val _isFilterSheetVisible = MutableStateFlow(false)
    val isFilterSheetVisible: StateFlow<Boolean> = _isFilterSheetVisible.asStateFlow()

    init {
        loadAvailableFilters()
    }

    private fun loadAvailableFilters() {
        viewModelScope.launch {
            // Generar opciones de filtro basadas en los juegos disponibles
            val allGames = _games.value

            val genreOptions = allGames
                .flatMap { it.genres }
                .distinct()
                .map { FilterOption(FilterType.Genre, it, it) }

            val gameModeOptions = allGames
                .flatMap { it.gameModes }
                .distinct()
                .map { FilterOption(FilterType.GameMode, it, it) }

            val playerCountOptions = allGames
                .map { it.maxPlayers }
                .distinct()
                .sorted()
                .map { FilterOption(FilterType.PlayerCount, "$it jugador(es)", it.toString()) }

            val regionOptions = allGames
                .flatMap { it.releases.map { release -> release.region } }
                .distinct()
                .map { FilterOption(FilterType.Region, it, it) }

            _availableFilters.value = genreOptions + gameModeOptions + playerCountOptions + regionOptions
        }
    }

    fun toggleFilterSheet() {
        _isFilterSheetVisible.value = !_isFilterSheetVisible.value
    }

    fun updateFilter(option: FilterOption, isSelected: Boolean) {
        viewModelScope.launch {
            _availableFilters.value = _availableFilters.value.map {
                if (it.value == option.value && it.type == option.type) {
                    it.copy(isSelected = isSelected)
                } else it
            }

            applyFilters()
        }
    }

    fun applyFilters() {
        viewModelScope.launch {
            val selectedFilters = _availableFilters.value.filter { it.isSelected }

            val genres = selectedFilters
                .filter { it.type is FilterType.Genre }
                .map { it.value }
                .toSet()

            val gameModes = selectedFilters
                .filter { it.type is FilterType.GameMode }
                .map { it.value }
                .toSet()

            val playerCounts = selectedFilters
                .filter { it.type is FilterType.PlayerCount }
                .map { it.value.toInt() }
                .toSet()

            val regions = selectedFilters
                .filter { it.type is FilterType.Region }
                .map { it.value }
                .toSet()

            _filters.value = GameFilters(genres, gameModes, playerCounts, regions)

            // Aplicar filtros a la lista de juegos
            val filteredGames = DataSource.segaSaturnGames.filter { game ->
                val matchesGenre = genres.isEmpty() || game.genres.any { it in genres }
                val matchesGameMode = gameModes.isEmpty() || game.gameModes.any { it in gameModes }
                val matchesPlayerCount = playerCounts.isEmpty() || game.maxPlayers in playerCounts
                val matchesRegion = regions.isEmpty() || game.releases.any { it.region in regions }

                matchesGenre && matchesGameMode && matchesPlayerCount && matchesRegion
            }

            _games.value = filteredGames
        }
    }

    fun clearFilters() {
        viewModelScope.launch {
            _availableFilters.value = _availableFilters.value.map { it.copy(isSelected = false) }
            _filters.value = GameFilters()
            _games.value = DataSource.segaSaturnGames
        }
    }

    fun selectConsole(console: Console) {
        _selectedConsole.value = console
    }

    fun selectGame(game: Game) {
        _selectedGame.value = game
    }

    fun toggleFavorite(game: Game) {
        viewModelScope.launch {
            _games.value = _games.value.map {
                if (it.name == game.name) {
                    it.copy(isFavorite = !it.isFavorite)
                } else {
                    it
                }
            }
        }
    }

    fun toggleViewMode() {
        _isGridView.value = !_isGridView.value
    }
}