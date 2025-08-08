package com.example.learnjetpackcompose.facebook.domain.model

import androidx.compose.ui.graphics.painter.Painter

data class PostModel(
    val profileImage: Painter,
    val userName: String,
    val date: String,
    val time: String,
    val postText: String,
    val postImage: Painter,
    val youReaction: String?,
    val otherCountReaction: Int?,
    val comment: String
)