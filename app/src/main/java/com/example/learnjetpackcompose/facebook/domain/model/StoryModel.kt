package com.example.learnjetpackcompose.facebook.domain.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.painter.Painter

data class StoryModel(
    @DrawableRes val profileImage: Int,
    @DrawableRes val storyImage: Int,
    var text: String
)