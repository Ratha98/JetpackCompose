package com.example.learnjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnjetpackcompose.custom.RoundImage
import com.example.learnjetpackcompose.facebook.domain.model.ImageWithTextModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InstagramProfile()
        }
    }

    @Composable
    private fun InstagramProfile(){
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        Column (modifier = Modifier.fillMaxSize()){
            Spacer(modifier = Modifier.height(50.dp))
            TopBarSection("Jetpack Instagram ")
            Spacer(modifier = Modifier.height(4.dp))
            ProfileSection(modifier = Modifier)
            Spacer(modifier = Modifier.height(25.dp))
            ButtonSection(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(25.dp))
            StoryHighlight(
                modifier = Modifier.fillMaxWidth(),
                highlightList = listOf(
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_facebook),
                        text = "Facebook"
                    ),
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_youtube),
                        text = "YouTube"
                    ),
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_discord),
                        text = "Q&A"
                    ),
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_telegram),
                        text = "Telegram"
                    ),
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_linkedin),
                        text = "Linkedin"
                    ),
                    ImageWithTextModel(
                        image = painterResource(R.drawable.ic_youtube),
                        text = "YouTube"
                    ),
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            PostTabView(
                imageWithTextList = listOf(
                    ImageWithTextModel(image = painterResource(R.drawable.ic_person_foreground), text = "Posts"),
                    ImageWithTextModel(image = painterResource(R.drawable.ic_video_foreground), text = "Videos"),
                    ImageWithTextModel(image = painterResource(R.drawable.ic_call_foreground), text = "Calls")
                )
            ) {
                selectedTabIndex = it
            }
            when (selectedTabIndex){
                0 -> {
                    PostSection(
                        listOf(
                            painterResource(R.drawable.dara_kok),
                            painterResource(R.drawable.haha),
                            painterResource(R.drawable.thor),
                            painterResource(R.drawable.ic_rabbit),
                            painterResource(R.drawable.thor),
                            painterResource(R.drawable.ic_rabbit),
                            painterResource(R.drawable.haha),
                            painterResource(R.drawable.dara_kok),
                            painterResource(R.drawable.thor),
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                1 -> {
                    showToast(this@MainActivity, "Videos")
                }
                2 -> {
                    showToast(this@MainActivity, "Call")
                }
            }
        }
    }

    @Composable
    fun TopBarSection(title: String){
        Row (
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back_foreground),
                contentDescription = "Back",
                tint = Color.Black,
                modifier = Modifier
                    .size(30.dp)
                    .clickable {
                        showToast(this@MainActivity, "Back")
                    }
            )
            Text(
                text = title,
                color = Color.Black,
                overflow = TextOverflow.Ellipsis,
                fontSize = 24.sp,
            )
            Icon(
                painter = painterResource(R.drawable.ic_notification_foreground),
                contentDescription = "Notification",
                tint = Color.Black,
                modifier = Modifier
                    .size(30.dp)
                    .clickable {
                        showToast(this@MainActivity, "Notification")
                    }
            )
            Icon(
                painter = painterResource(R.drawable.ic_message_foreground),
                contentDescription = "More",
                tint = Color.Black,
                modifier = Modifier
                    .size(30.dp)
                    .clickable {
                        showToast(this@MainActivity, "More")
                    }
            )

        }
    }

    @Composable
    fun ProfileSection(modifier: Modifier = Modifier){
        Column (modifier = modifier.fillMaxWidth()){
            Row (
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ){
                RoundImage(
                    imagePainter = painterResource(R.drawable.ic_rabbit),
                    modifier = modifier
                        .size(90.dp)
                        .weight(3f)
                )
                StateSection(
                    modifier = Modifier.weight(7f)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            ProfileDescription(
                displayName = "Sao Ratha",
                description = "Hello guys\n" +
                        "Welcome to my channel ...!",
                url = "https://developer.android.com/guide",
                followedBy = listOf("Dara Kok","Jonh Sena"),
                otherCount = 10
            )
        }
    }

    @Composable
    fun StateSection(modifier: Modifier = Modifier){
        Row (
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = modifier
        ){
            ProfileState("601", "Posts")
            ProfileState("100K", "Followers")
            ProfileState("88", "Following")
        }
    }

    @Composable
    fun ProfileState(
        numberText: String,
        title: String,
        modifier: Modifier = Modifier
    ){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = modifier
        ) {
            Text(numberText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(title)
        }
    }

    @Composable
    fun ProfileDescription(
        displayName: String,
        description: String,
        url: String,
        followedBy: List<String>,
        otherCount: Int
    ){
        val letterSpacing = 0.5.sp
        val lineHeight = 20.sp
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.Start
        ){
            Text(displayName, color = Color.Black, fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = letterSpacing, lineHeight = lineHeight)
            Text(description, letterSpacing = letterSpacing, lineHeight = lineHeight)
            Text(url, color = Color.Green, fontSize = 16.sp, letterSpacing = letterSpacing, lineHeight = lineHeight, fontStyle = FontStyle.Italic)
            if (followedBy.isNotEmpty()) {
                Text(
                    text = buildAnnotatedString {
                        val boldStyle =  SpanStyle(
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                        append("Followed by ")
                        followedBy.forEachIndexed { index, name ->
                            pushStyle(boldStyle)
                            append(name)
                            pop()
                            if(index < followedBy.size -1){
                                append(", ")
                            }
                        }
                        if(otherCount > 2){
                            append(" and ")
                            pushStyle(boldStyle)
                            append("$otherCount others")
                        }
                    },
                    fontSize = 16.sp,
                    letterSpacing = letterSpacing,
                    lineHeight = lineHeight
                )
            }
        }

    }

    @Composable
    fun ButtonSection(modifier: Modifier = Modifier){
        val minWidth = 80.dp
        val height = 30.dp
        Row (
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = modifier
        ){
            IconWithText(
                text = "Following",
                icon = painterResource(R.drawable.ic_arrow_back_foreground),
                modifier = Modifier
                    .defaultMinSize(minWidth = minWidth)
                    .height(height)
            )
            IconWithText(
                text = "Message",
                modifier = Modifier
                    .defaultMinSize(minWidth = minWidth)
                    .height(height)
            )
            IconWithText(
                text = "Email",
                modifier = Modifier
                    .defaultMinSize(minWidth = minWidth)
                    .height(height)
            )
            IconWithText(
                icon = painterResource(R.drawable.ic_notification_foreground),
                modifier = Modifier.height(height)
            )
        }
    }

    @Composable
    fun IconWithText(
        text: String? = null,
        icon: Painter? = null,
        modifier: Modifier = Modifier
    ){
        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(4.dp))
                .padding(4.dp),
        ){
            if(text != null){
                Text(text, fontSize = 12.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            }
            if(icon != null){
                Image(
                    painter = icon,
                    contentDescription = "Icon",
                    modifier = Modifier.size(20.dp)
                )
            }
        }

    }

    @Composable
    fun StoryHighlight(
        modifier: Modifier = Modifier,
        highlightList: List<ImageWithTextModel>
    ){
        val selectedIndex = remember { mutableIntStateOf(0) }
        LazyRow(modifier = modifier.padding(horizontal = 10.dp)){
            itemsIndexed(highlightList){ index, item ->
                run {
                        //Spacer(modifier = Modifier.width(0.dp))
                        HighlightSection(
                            icon = item.image,
                            title = item.text,
                            isSelected = index == selectedIndex.intValue,
                            onItemClick = {
                                selectedIndex.intValue = index
                            }
                        )
                        //Spacer(modifier = Modifier.width(0.dp))
                }
            }

        }
    }

    @Composable
    fun HighlightSection(
        icon: Painter,
        title: String,
        isSelected: Boolean = false,
        onItemClick: () -> Unit
    ){
        val textColor = if(isSelected) Color.Red else Color.Black
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(end = 16.dp)
                .clickable {
                    onItemClick()
                }
        ){
            RoundImage(
                imagePainter = icon,
                modifier = Modifier.size(70.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(title, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center, color = textColor)
        }
    }

    @Composable
    fun PostTabView(
        modifier: Modifier = Modifier,
        imageWithTextList: List<ImageWithTextModel>,
        onSelectedTab: (selectedTabIndex: Int) -> Unit,
    ) {
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        val inactiveColor = Color(0xFF777777)
        TabRow(
            selectedTabIndex = selectedTabIndex,
            contentColor = Color.Black,
            modifier = modifier
        ) {
            imageWithTextList.forEachIndexed { index, item ->
                Tab(
                    selected = index == selectedTabIndex,
                    selectedContentColor = Color.Black,
                    unselectedContentColor = inactiveColor,
                    onClick = {
                        selectedTabIndex = index
                        onSelectedTab(index)
                    }
                ) {
                    Icon(
                        painter = item.image,
                        contentDescription = item.text,
                        tint = if(selectedTabIndex == index) Color.Black else inactiveColor,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(20.dp)
                    )
                }
            }
        }
    }

    @Composable
    fun PostSection(
        postList: List<Painter>,
        modifier: Modifier = Modifier
    ){
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = modifier.scale(1.01f)
        ) {
            items(postList.size){
                Image(
                    painter = postList[it],
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.aspectRatio(1f).border(width = 1.dp, color = Color.White)
                )
            }
        }
    }


}


