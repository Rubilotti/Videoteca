package com.example.juegoteca_1.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun StarRating(rating: Double, size: Dp = 16.dp) {
    Row {
        for (i in 1..5) {
            when {
                rating >= i -> Icon(
                    Icons.Default.Star,
                    "Estrella llena",
                    modifier = Modifier.size(size),
                    tint = Color(0xFFFFD700)
                )
                rating > i - 0.5 -> Icon(
                    Icons.Default.Favorite,
                    "Media estrella",
                    modifier = Modifier.size(size),
                    tint = Color(0xFFFFD700)
                )
                else -> Icon(
                    Icons.Default.FavoriteBorder,
                    "Estrella vacía",
                    modifier = Modifier.size(size),
                    tint = Color(0xFFCCCCCC)
                )
            }
            Spacer(modifier = Modifier.width(2.dp))
        }
    }
}