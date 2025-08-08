package com.example.learnjetpackcompose.facebook.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnjetpackcompose.R
import com.example.learnjetpackcompose.facebook.domain.model.ImageWithText
import com.example.learnjetpackcompose.facebook.ui.home.HomeUI
import com.example.learnjetpackcompose.showToast

class FacebookUi : ComponentActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("Rak is cool")
        enableEdgeToEdge()
        setContent {
            Facebook(modifier = Modifier.fillMaxSize())
        }
    }

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @Composable
    fun Facebook(
        modifier: Modifier = Modifier
    ){
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        val context = LocalContext.current
        Scaffold(
            content = {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier
                ){
                    Spacer(modifier = Modifier.height(40.dp))
                    TabViewSection(
                        imageWithTextList = listOf(
                            ImageWithText(image = painterResource(R.drawable.ic_home_foreground), text = "Home"),
                            ImageWithText(image = painterResource(R.drawable.ic_heart_foreground), text = "Heart"),
                            ImageWithText(image = painterResource(R.drawable.ic_notification_foreground), text = "Home"),
                        ),
                        onSelectTabIndex = {
                            selectedTabIndex = it
                        }
                    )
                    when(selectedTabIndex){
                        0 -> {
                            showToast(this@FacebookUi, "Home")
                            HomeUI(modifier = Modifier.fillMaxSize())
                        }
                        1 -> {
                            showToast(this@FacebookUi, "Save")
                        }
                        2 -> {
                            showToast(this@FacebookUi, "Notification")
                        }
                    }

                }
            },
        )
    }

    @Composable
    fun TopBarSection(){
        Row (verticalAlignment = Alignment.CenterVertically){
            Text("Jetpack Compose", color = Color.Blue, fontSize = 22.sp)
        }

    }

    @Composable
    fun TabViewSection(
        modifier: Modifier = Modifier,
        imageWithTextList: List<ImageWithText>,
        onSelectTabIndex: (selectedTabIndex: Int) -> Unit
    ){
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = Color.Transparent,
            modifier = modifier.height(50.dp)
            ) {
            imageWithTextList.forEachIndexed { index, item ->
                Tab(
                    selected = selectedTabIndex == index,
                    selectedContentColor = Color.Blue,
                    unselectedContentColor = Color.Gray,
                    onClick = {
                        selectedTabIndex = index
                        onSelectTabIndex(index)
                    }
                ) {
                    Icon(
                        painter = item.image,
                        contentDescription = item.text,
                        modifier = Modifier.size(50.dp)
                    )
                }
            }
        }
    }




}