package com.example.juegoteca_1.data

sealed class FilterType {
    data object Genre : FilterType()
    data object GameMode : FilterType()
    data object PlayerCount : FilterType()
    data object Region : FilterType()
}

data class FilterOption(
    val type: FilterType,
    val label: String,
    val value: String,
    var isSelected: Boolean = false
)

data class GameFilters(
    val genres: Set<String> = emptySet(),
    val gameModes: Set<String> = emptySet(),
    val playerCounts: Set<Int> = emptySet(),
    val regions: Set<String> = emptySet()
) {
    fun isEmpty(): Boolean {
        return genres.isEmpty() && gameModes.isEmpty() &&
                playerCounts.isEmpty() && regions.isEmpty()
    }
}