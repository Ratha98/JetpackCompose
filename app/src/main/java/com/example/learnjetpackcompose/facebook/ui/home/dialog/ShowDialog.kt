package com.example.learnjetpackcompose.facebook.ui.home.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun ShowDialog(
    onDismiss: () -> Unit,
    onSubmit: () -> Unit
){
    Dialog (
        onDismissRequest = onDismiss,
    ){
        Surface (
            shape = RoundedCornerShape(16.dp),
            color = Color.Transparent,
            tonalElevation = 8.dp,
            shadowElevation = 8.dp,
            content = {
                Box(
                    modifier = Modifier.background(Color.White).fillMaxWidth().height(250.dp).padding(22.dp)
                ){
                    Text("Custom Dialog", color = Color.Black, modifier = Modifier.align(Alignment.TopCenter))
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = onSubmit,
                        modifier = Modifier.align(Alignment.BottomCenter)
                    ) {
                        Text("Submit")
                    }
                }
            },
        )
    }
}