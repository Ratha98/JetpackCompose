package com.example.learnjetpackcompose.block.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class BlockAccountActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BlockAccountView(
                modifier = Modifier.fillMaxSize()
            )
        }
    }


}

@Preview(showBackground = true)
@Composable
fun BlockAccountView(
    modifier: Modifier = Modifier
){
    var textBlock by remember { mutableStateOf("") }

    Box(
        modifier = modifier.padding(16.dp)
    ){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Spacer(modifier = Modifier.height(50.dp))
            Text(text = "You can temporarily block access to your ACLEDA mobile  account by providing reason. Please contact branch to unblock access. You will be logged out immediately.", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = textBlock,
                onValueChange = {
                    textBlock = it
                },
                modifier = Modifier.height(250.dp).fillMaxWidth().border(
                    width = 2.dp,
                    color = Color.Gray
                )
            )
        }

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter).padding(bottom = 16.dp)
        ){
            Text("Block")
        }


    }

}
