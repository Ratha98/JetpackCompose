package com.example.learnjetpackcompose.custom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun RoundImage(
    imagePainter: Painter,
    modifier: Modifier = Modifier
){
    Image(
        painter = imagePainter,
        contentDescription = null,
        modifier = modifier
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
            .border(width = 1.dp, color = Color.LightGray, shape = CircleShape)
            .padding(3.dp)
            .clip(CircleShape)
            .background(Color.Black)
    )
}

@Composable
fun RoundBox(
    backgroundColor: Color,
    modifier: Modifier = Modifier
){
    Box(
        modifier.aspectRatio(1f, matchHeightConstraintsFirst = true).clip(CircleShape).background(backgroundColor),
    )
}