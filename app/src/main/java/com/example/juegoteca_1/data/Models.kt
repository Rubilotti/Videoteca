package com.example.juegoteca_1.data

data class Console(
    val id: Int,
    val name: String,
    val manufacturer: String,
    val releaseYear: Int,
    val image: String
)

data class Game(
    val id: Int,
    val name: String,
    val developer: String,
    val mobyScore: Double,
    val collectedBy: String = "",
    val genres: List<String> = emptyList(),
    val gameModes: List<String> = emptyList(),
    val maxPlayers: Int = 1,
    val size: Int = 0,
    val languages: List<String> = emptyList(),
    val visuals: List<String> = emptyList(),
    val artStyle: List<String> = emptyList(),
    val gameplay: List<String> = emptyList(),
    val interfaceType: List<String> = emptyList(),
    val miscellaneous: List<String> = emptyList(),
    val segaClassification: String = "",
    val playerNumber: String = "",
    val isRetrocompatible: Boolean = false,
    val digitalStore: String = "",
    val hasTrophies: Boolean = false,
    val features: String = "",
    val isFavorite: Boolean = false,
    val releases: List<Release> = emptyList()
)

data class Release(
    val region: String,
    val releaseDate: String,
    val publisher: String,
    val catalogNumber: String,
    val images: List<String>
)

// Datos de ejemplo
object DataSource {
    val consoles = listOf(
        Console(
            id = 1,
            name = "Sega Saturn",
            manufacturer = "Sega",
            releaseYear = 1994,
            image = "sega_saturn_console"
        ),
        Console(
            id = 2,
            name = "PlayStation",
            manufacturer = "Sony",
            releaseYear = 1994,
            image = "playstation_console"
        )
    )

    val segaSaturnGames = listOf(
        // Mahjong & Estrategia
        Game(
            id = 1,
            name = "2do Aru Koto ha Sando R",
            developer = "Media Works",
            mobyScore = 0.0,
            genres = listOf("Estrategia", "Mahjong"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Japonés"),
            releases = listOf(
                Release(
                    region = "JPN",
                    releaseDate = "22/11/1996",
                    publisher = "Media Works",
                    catalogNumber = "T_6802G",
                    images = listOf("t_6802g_300x400", "t_6802g_600x800")
                )
            )
        ),
        Game(
            id = 2,
            name = "Akagi: Yami ni Oritatta Tensai",
            developer = "Sega",
            mobyScore = 6.0,
            genres = listOf("Estrategia", "Mahjong"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Japonés"),
            releases = listOf(
                Release(
                    region = "JPN",
                    releaseDate = "04/04/1997",
                    publisher = "Sega",
                    catalogNumber = "GS_9145",
                    images = listOf("gs_9145_300x400")
                )
            )
        ),
        Game(
            id = 3,
            name = "Idol Mahjong Final Romance 4",
            developer = "Jaleco",
            mobyScore = 6.5,
            genres = listOf("Mahjong"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Japonés"),
            releases = listOf(
                Release(
                    region = "JPN",
                    releaseDate = "28/06/1996",
                    publisher = "Jaleco",
                    catalogNumber = "T_24801G",
                    images = listOf("t_24801g_300x400")
                )
            )
        ),
        Game(
            id = 4,
            name = "Tokimeki Mahjong Paradise",
            developer = "Toshiba EMI",
            mobyScore = 5.0,
            genres = listOf("Mahjong"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Japonés"),
            releases = listOf(
                Release(
                    region = "JPN",
                    releaseDate = "28/02/1997",
                    publisher = "Toshiba EMI",
                    catalogNumber = "T_10603G",
                    images = listOf("t_10603g_300x400")
                )
            )
        ),
        // Lucha
        Game(
            id = 5,
            name = "Fighters Megamix",
            developer = "Sega",
            mobyScore = 8.8,
            genres = listOf("Lucha"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Inglés", "Japonés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "27/11/1996",
                    publisher = "Sega",
                    catalogNumber = "81016",
                    images = listOf("81016_300x400")
                )
            )
        ),
        Game(
            id = 6,
            name = "Virtua Fighter 2",
            developer = "Sega",
            mobyScore = 9.2,
            genres = listOf("Lucha"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Japonés", "Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "21/11/1995",
                    publisher = "Sega",
                    catalogNumber = "81005",
                    images = listOf("81005_300x400")
                )
            )
        ),
        Game(
            id = 7,
            name = "X-Men: Children of the Atom",
            developer = "Capcom",
            mobyScore = 8.5,
            genres = listOf("Lucha"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "19/02/1996",
                    publisher = "Capcom",
                    catalogNumber = "T_1201G",
                    images = listOf("t_1201g_300x400")
                )
            )
        ),
        Game(
            id = 8,
            name = "Street Fighter Alpha 2",
            developer = "Capcom",
            mobyScore = 9.0,
            genres = listOf("Lucha"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "28/08/1996",
                    publisher = "Capcom",
                    catalogNumber = "T_1203G",
                    images = listOf("t_1203g_300x400")
                )
            )
        ),
        // Acción
        Game(
            id = 9,
            name = "Panzer Dragoon Saga",
            developer = "Sega",
            mobyScore = 9.5,
            genres = listOf("Acción", "RPG"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "14/04/1998",
                    publisher = "Sega",
                    catalogNumber = "81043",
                    images = listOf("81043_300x400")
                )
            )
        ),
        Game(
            id = 10,
            name = "Nights into Dreams...",
            developer = "Sega",
            mobyScore = 9.1,
            genres = listOf("Acción", "Plataformas"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "17/09/1996",
                    publisher = "Sega",
                    catalogNumber = "81014",
                    images = listOf("81014_300x400")
                )
            )
        ),
        Game(
            id = 11,
            name = "Sonic R",
            developer = "Sonic Team",
            mobyScore = 7.8,
            genres = listOf("Acción", "Carreras"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "18/11/1997",
                    publisher = "Sega",
                    catalogNumber = "81023",
                    images = listOf("81023_300x400")
                )
            )
        ),
        Game(
            id = 12,
            name = "Burning Rangers",
            developer = "Sonic Team",
            mobyScore = 8.5,
            genres = listOf("Acción", "Aventura"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "31/05/1998",
                    publisher = "Sega",
                    catalogNumber = "81048",
                    images = listOf("81048_300x400")
                )
            )
        ),
        // Disparos
        Game(
            id = 13,
            name = "Radiant Silvergun",
            developer = "Treasure",
            mobyScore = 9.4,
            genres = listOf("Disparos"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Japonés"),
            releases = listOf(
                Release(
                    region = "JPN",
                    releaseDate = "23/07/1998",
                    publisher = "Treasure",
                    catalogNumber = "T_11003G",
                    images = listOf("t_11003g_300x400")
                )
            )
        ),
        Game(
            id = 14,
            name = "Panzer Dragoon",
            developer = "Sega",
            mobyScore = 8.9,
            genres = listOf("Disparos"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "11/05/1995",
                    publisher = "Sega",
                    catalogNumber = "81001",
                    images = listOf("81001_300x400")
                )
            )
        ),
        Game(
            id = 15,
            name = "House of the Dead",
            developer = "Sega",
            mobyScore = 7.5,
            genres = listOf("Disparos"),
            gameModes = listOf("Un jugador", "Multijugador"),
            maxPlayers = 2,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "04/03/1998",
                    publisher = "Sega",
                    catalogNumber = "81027",
                    images = listOf("81027_300x400")
                )
            )
        ),
        Game(
            id = 16,
            name = "Galactic Attack",
            developer = "Taito",
            mobyScore = 8.0,
            genres = listOf("Disparos"),
            gameModes = listOf("Un jugador"),
            maxPlayers = 1,
            languages = listOf("Inglés"),
            releases = listOf(
                Release(
                    region = "USA",
                    releaseDate = "15/09/1995",
                    publisher = "Acclaim",
                    catalogNumber = "T_8104G",
                    images = listOf("t_8104g_300x400")
                )
            )
        )
    )
}