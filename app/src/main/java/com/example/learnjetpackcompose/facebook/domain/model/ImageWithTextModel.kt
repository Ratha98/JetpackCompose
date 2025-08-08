package com.example.learnjetpackcompose.facebook.domain.model

import androidx.compose.ui.graphics.painter.Painter

data class ImageWithTextModel(
    val image: Painter,
    val text: String
)