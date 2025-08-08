package com.example.learnjetpackcompose.acleda.main.utils

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class CustomTheme {
    companion object {
        var colorScheme = lightColorScheme(
            primary = Color(0xFFC79C2D),
            secondary = Color(0xFFD81B60),
            background = Color.White,
            onPrimary = Color.White
        )
    }
}