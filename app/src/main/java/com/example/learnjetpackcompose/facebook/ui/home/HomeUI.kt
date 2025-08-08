package com.example.learnjetpackcompose.facebook.ui.home

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnjetpackcompose.R
import com.example.learnjetpackcompose.block.presentation.BlockAccountActivity
import com.example.learnjetpackcompose.custom.RoundImage
import com.example.learnjetpackcompose.facebook.domain.model.PostModel
import com.example.learnjetpackcompose.facebook.domain.model.StoryModel
import com.example.learnjetpackcompose.facebook.ui.home.bottomSheet.ChangeLanguageBottomSheet
import com.example.learnjetpackcompose.facebook.ui.home.dialog.ShowDialog
import com.example.learnjetpackcompose.showToast

@Composable
fun HomeUI(
    modifier: Modifier = Modifier
){
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier.fillMaxWidth().verticalScroll(scrollState).padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        PostSection(modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(12.dp))
        LineView()
        Spacer(modifier = Modifier.height(12.dp))
        val storyList = listOf(
            StoryModel(profileImage = R.drawable.img_boy, storyImage = R.drawable.img_boy, text = "Your Story"),
            StoryModel(profileImage = R.drawable.img_girl, storyImage = R.drawable.img_girl, text = "Ma Dona"),
            StoryModel(profileImage = R.drawable.dara_kok, storyImage = R.drawable.dara_kok, text = "Dara Kok"),
            StoryModel(profileImage = R.drawable.ic_rabbit, storyImage = R.drawable.img_girl, text = "Bong Rak"),
            StoryModel(profileImage = R.drawable.ic_rabbit, storyImage = R.drawable.img_girl, text = "John sena"),
            StoryModel(profileImage = R.drawable.ic_rabbit, storyImage = R.drawable.img_girl, text = "Pathasta"),
            StoryModel(profileImage = R.drawable.ic_rabbit, storyImage = R.drawable.img_girl, text = "Keo Romchong"),
        )
        StorySection(
            modifier = Modifier.fillMaxWidth(),
            storyList = storyList
        )
        Spacer(modifier = Modifier.height(12.dp))
        LineView()
        val postList = listOf(
            PostModel(profileImage = painterResource(R.drawable.img_boy), userName = "Sao Ratha", date = "Today", time = "10:00pm", postText = "Jetpack Compose is a modern toolkit for building native Android UI. Jetpack Compose simplifies and accelerates UI development on Android with less code, powerful tools, and intuitive Kotlin APIs.", postImage = painterResource(R.drawable.jetpack), youReaction = "You", otherCountReaction = 100, comment = "101"),
            PostModel(profileImage = painterResource(R.drawable.img_girl), userName = "Ma Dona", date = "Yesterday", time = "6:00am", postText = "Good Morning!", postImage = painterResource(R.drawable.img_boy), youReaction = null, otherCountReaction = null, comment = "16"),
            PostModel(profileImage = painterResource(R.drawable.ic_rabbit), userName = "Ma Dona", date = "12/03/2024", time = "2:00pm", postText = "Have a nice day everyone.", postImage = painterResource(R.drawable.img_girl), youReaction = "You", otherCountReaction = 0, comment = "16")
        )
        postList.forEach {
            OnPost(postModel = it)
        }
    }
}

@Composable
fun PostSection(
    modifier: Modifier = Modifier
){
    val context = LocalContext.current
    var isShowDialog by remember { mutableStateOf(false) }
    Row (
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.height(50.dp).padding(horizontal = 8.dp)
    ){
        RoundImage(
            imagePainter = painterResource(R.drawable.ic_rabbit),
            modifier = modifier.size(50.dp).weight(1f).clickable {
                val intent = Intent(context, BlockAccountActivity::class.java)
                context.startActivity(intent)
            },
        )
        Spacer(modifier = Modifier.width(4.dp))
        Button(
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, color = Color.Gray),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            ),
            modifier = Modifier.weight(4f),
            onClick = {
                // showToast(context, "What's on your mind?")
                isShowDialog = true
            }
        ) {
            Text(text = "What's on your mind?", textAlign = TextAlign.Start, color = Color.Black)
        }
        Spacer(modifier = Modifier.width(4.dp))
        Box (modifier = modifier.weight(1f)) {
            Icon(
                painter = painterResource(R.drawable.ic_message_foreground),
                contentDescription = null,
                modifier.size(50.dp).align(Alignment.BottomStart)
            )
        }
        if(isShowDialog){
            ShowDialog(
                onDismiss = {
                    isShowDialog = false
                },
                onSubmit = {}
            )
        }
    }
}

@Composable
fun LineView(
    modifier: Modifier = Modifier
){
    Box(modifier = modifier.fillMaxWidth().height(2.dp).background(Color.LightGray))
}

@Composable
fun StorySection(
    modifier: Modifier = Modifier,
    storyList: List<StoryModel>
){
    val context = LocalContext.current
    var isShowBottomSheet by remember { mutableStateOf(false) }
    LazyRow (
        modifier= modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
        itemsIndexed(storyList){ index, storyModel ->
            if (index == 0){
                CreateStory(
                    storyModel = storyModel,
                    onSelectedIndex = {
                        showToast(context, "Creates Story")
                        isShowBottomSheet = true

                    }
                )
            }else {
                StoryItem(
                    storyModel = storyModel,
                    onSelectedIndex = {
                        showToast(context, storyModel.text)
                    }
                )
            }
        }
    }
    if(isShowBottomSheet){
        ChangeLanguageBottomSheet(
            languages = listOf("Khmer", "English", "Lao", "Chinese"),
            onSaved = {
                isShowBottomSheet = false
                showToast(context, it)
            },
            onDismiss = {
                isShowBottomSheet = false
                showToast(context, "false")
            }
        )
    }
}

@Composable
fun StoryItem(
    modifier: Modifier = Modifier,
    storyModel: StoryModel,
    onSelectedIndex: () -> Unit
){
    Box(
        modifier = modifier.height(170.dp).width(100.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(0.dp, Color.Gray, RoundedCornerShape(12))
            .clickable {
                onSelectedIndex()
            },
    ){
        Image(
            painter = painterResource(storyModel.storyImage),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        RoundImage(
            imagePainter = painterResource(storyModel.profileImage),
            modifier = modifier
                .size(40.dp)
                .align(Alignment.TopStart)
                .padding(8.dp)
        )
        Text(
            storyModel.text,
            color = Color.White,
            modifier = modifier
                .align(Alignment.BottomStart)
                .padding(8.dp))
    }

}

@Composable
fun CreateStory(
    modifier: Modifier = Modifier, storyModel: StoryModel,
    onSelectedIndex: () -> Unit
    ){
    Box(
        modifier = modifier
            .height(170.dp)
            .width(100.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(0.dp, Color.Gray, RoundedCornerShape(12)).clickable {
                onSelectedIndex()
            },
    ){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ){
            Image(
                painter = painterResource(storyModel.storyImage),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier.weight(2f, true),
            )
            Box(
                modifier = modifier
                    .weight(1f, true).fillMaxWidth()
                    .background(Color.White),
            ){
                Icon(
                    painter = painterResource(R.drawable.ic_heart_foreground),
                    contentDescription = null,
                    modifier = modifier.align(Alignment.TopCenter).size(20.dp),
                )
                Text("Creates\n Story", modifier = modifier.align(Alignment.Center), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun OnPost(
    modifier: Modifier = Modifier,
    postModel: PostModel
){
    Column (
        modifier = modifier.fillMaxWidth().wrapContentHeight().padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row (
            modifier = modifier.fillMaxWidth().height(60.dp).padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Row {
                RoundImage(imagePainter = postModel.profileImage, modifier = modifier.size(50.dp))
                Spacer(modifier = modifier.width(8.dp))
                Column (verticalArrangement = Arrangement.Center, modifier = modifier.fillMaxHeight()
                ){
                    Text(postModel.userName, color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Row (horizontalArrangement = Arrangement.Start){
                        Text(postModel.date, color = Color.Gray)
                        Spacer(modifier = modifier.width(4.dp))
                        Text(postModel.time, color = Color.Gray)
                    }
                }
            }
            Icon(
                painter = painterResource(R.drawable.ic_notification_foreground),
                contentDescription = null,
                modifier = modifier.size(30.dp).align(Alignment.CenterVertically)
            )

        }
        Spacer(modifier = modifier.height(4.dp))
        Text(postModel.postText, modifier = modifier.padding(horizontal = 12.dp).align(Alignment.Start))
        Spacer(modifier = modifier.height(12.dp))
        Image(painter = postModel.postImage, contentDescription = null, modifier = modifier.fillMaxWidth().height(250.dp), contentScale = ContentScale.Crop)
        Spacer(modifier = modifier.height(12.dp))
        LineView(modifier = modifier.padding(horizontal = 12.dp))
        ButtonSection(modifier = Modifier.fillMaxWidth())
    }
}

@Composable
fun ButtonSection(modifier: Modifier = Modifier){
    var isLikeSelected by remember { mutableStateOf(false) }
    var isCommentSelected by remember { mutableStateOf(false) }
    var isShareSelected by remember { mutableStateOf(false) }
    Row (
        modifier = Modifier.fillMaxWidth()
    ){
        IconWithButtonView(
            modifier = modifier.weight(1f),
            image = painterResource(R.drawable.ic_notification_foreground),
            text = "Like",
            isSelected = isLikeSelected,
            onSelected = {
                isLikeSelected = !isLikeSelected
            }
        )
        IconWithButtonView(
            modifier = modifier.weight(1f),
            image = painterResource(R.drawable.ic_comment_foreground),
            text = "Comment",
            isSelected = isCommentSelected,
            onSelected = {
                isCommentSelected = !isCommentSelected
            }
        )
        IconWithButtonView(
            modifier = modifier.weight(1f),
            image = painterResource(R.drawable.ic_share_foreground),
            text = "Share",
            isSelected = isShareSelected,
            onSelected = {
                isShareSelected = !isShareSelected
            }
        )
    }
}

@Composable
fun IconWithButtonView(
    modifier: Modifier = Modifier,
    image: Painter,
    text: String,
    isSelected: Boolean = false,
    onSelected: () -> Unit = {}

){
    if (!isSelected){
        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.clickable {
                onSelected()
            }
        ){
            Icon(
                painter = image,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(30.dp)
            )
            Text(text, color = Color.Gray, fontWeight = FontWeight.Bold)
        }
    }else {
        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.clickable {
                onSelected()
            }
        ){
            Icon(
                painter = image,
                contentDescription = null,
                tint = Color.Blue,
                modifier = Modifier.size(30.dp)
            )
            Text(text, color = Color.Blue, fontWeight = FontWeight.Bold)


        }
    }
}
