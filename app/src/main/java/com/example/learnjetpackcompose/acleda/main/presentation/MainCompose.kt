package com.example.learnjetpackcompose.acleda.main.presentation

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.learnjetpackcompose.R
import androidx.navigation.compose.*
import com.example.learnjetpackcompose.acleda.liveChat.presentation.LiveChatScreen
import com.example.learnjetpackcompose.acleda.favorite.presentation.FavoriteScreen
import com.example.learnjetpackcompose.acleda.home.presentation.HomeScreen
import com.example.learnjetpackcompose.acleda.main.data.BottomNavigationItemModel
import com.example.learnjetpackcompose.acleda.main.utils.CustomTheme.Companion.colorScheme
import androidx.navigation.compose.composable as composable

class MainCompose : ComponentActivity(){

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val items = listOf(
                BottomNavigationItemModel(
                    title = "Home",
                    selectedIcon = painterResource(R.drawable.ic_home_selected),
                    unselectedIcon = painterResource(R.drawable.ic_home_unselected),
                    hasNews = false,
                ),
                BottomNavigationItemModel(
                    title = "Favorite",
                    selectedIcon = painterResource(R.drawable.ic_favorite_selected),
                    unselectedIcon = painterResource(R.drawable.ic_favorite_unselected),
                    hasNews = true,
                ),
                BottomNavigationItemModel(
                    title = "LiveChat",
                    selectedIcon = painterResource(R.drawable.ic_chat_selected),
                    unselectedIcon = painterResource(R.drawable.ic_chat_unselected),
                    hasNews = false,
                    badgeCount = 3
                ),
            )
            val navController = rememberNavController()
            val selectedBottomItemIndex = rememberSaveable{ mutableIntStateOf(0) }
            MaterialTheme (
                colorScheme = colorScheme,
                typography = typography,
                shapes = MaterialTheme.shapes
            ){
                Scaffold(
                    content = { _ ->
                        NavHost(
                            navController = navController,
                            startDestination = "Home",
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable("Home") { HomeScreen() }
                            composable("Favorite") { LiveChatScreen() }
                            composable("LiveChat") { FavoriteScreen() }
                        }
                    },
                    bottomBar = {
                        NavigationBar {
                            val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
                            items.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    selected = selectedBottomItemIndex.intValue == index,
                                    onClick = {
                                        selectedBottomItemIndex.intValue = index
                                        // navigation
                                        if(currentRoute != item.title){
                                            navController.navigate(item.title){
                                                popUpTo(navController.graph.startDestinationId){
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    },
                                    label = {
                                        Text(item.title)
                                    },
                                    icon = {
                                        BadgedBox(
                                            badge = {
                                                if (item.badgeCount != null){
                                                    Badge {
                                                        Text(text = "${item.badgeCount}")
                                                    }
                                                }else if(item.hasNews){
                                                    Badge()
                                                }
                                            }
                                        ) {
                                            Icon(
                                                painter = if (index == selectedBottomItemIndex.intValue) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.title,
                                                tint = if(index == selectedBottomItemIndex.intValue) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    }
                                )
                            }
                        }
                    },
                )
            }
        }
    }

}

