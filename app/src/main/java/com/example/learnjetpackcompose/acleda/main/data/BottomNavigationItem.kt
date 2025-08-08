package com.example.learnjetpackcompose.acleda.main.data

import androidx.compose.ui.graphics.painter.Painter

data class BottomNavigationItemModel(
    val title: String,
    val selectedIcon: Painter,
    val unselectedIcon: Painter,
    val hasNews: Boolean,
    val badgeCount: Int? = null
)