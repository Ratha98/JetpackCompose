package com.example.learnjetpackcompose.facebook.ui.home.bottomSheet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeLanguageBottomSheet(
    languages: List<String>,
    onSaved : (value: String) -> Unit,
    onDismiss : () -> Unit
 ){

    var isSelected by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()){
        ModalBottomSheet(
            onDismissRequest = {
                onDismiss()
            }
        ) {
            LazyColumn (
                modifier = Modifier.fillMaxWidth().wrapContentHeight()
            ){
                items(languages.size){
                    Text(
                        text = languages[it], color = Color.Black,
                        modifier = Modifier.fillMaxWidth().background(
                            if (isSelected) Color.Blue else Color.Red
                        ).align(Alignment.CenterHorizontally).padding(12.dp).clickable {
                            isSelected = true
                            onSaved(languages[it])
                        }
                    )
                }
            }
        }
    }
}
