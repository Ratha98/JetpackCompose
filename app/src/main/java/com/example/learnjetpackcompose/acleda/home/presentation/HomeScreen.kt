package com.example.learnjetpackcompose.acleda.home.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.learnjetpackcompose.R
import com.example.learnjetpackcompose.acleda.home.data.Child
import com.example.learnjetpackcompose.acleda.home.data.HomeDataSource
import com.example.learnjetpackcompose.acleda.home.data.ThemeManager
import com.example.learnjetpackcompose.custom.RoundBox
import com.example.learnjetpackcompose.custom.RoundImage
import com.example.learnjetpackcompose.showToast
import com.example.learnjetpackcompose.ui.theme.Blue
import com.example.learnjetpackcompose.ui.theme.Pink80
import com.example.learnjetpackcompose.ui.theme.Purple40
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.core.graphics.toColorInt
import androidx.core.graphics.toRect

@Composable
fun HomeScreen() {
    var mainBgTheme by remember { mutableIntStateOf(R.drawable.bg_theme_linear) }
    Box(modifier = Modifier.fillMaxSize()){
        Image(
            painter = painterResource(id = mainBgTheme),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
    Column (modifier = Modifier.padding(horizontal = 20.dp)) {
        Spacer(modifier = Modifier.height(50.dp))
        AppBar()
        Spacer(modifier = Modifier.height(26.dp))
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                HomeProfile()
                Spacer(modifier = Modifier.height(16.dp))
                HomeViewAccount()
                Spacer(modifier = Modifier.height(16.dp))
                HomeMenu()
                Spacer(modifier = Modifier.height(16.dp))
                HomeOtherMenu()
                Spacer(modifier = Modifier.height(14.dp))
                HomeRecommended()
                Spacer(modifier = Modifier.height(8.dp))
                HomePublicServices()
                Spacer(modifier = Modifier.height(14.dp))
                HomeAppearance(
                    onCallBack = {
                        mainBgTheme = it
                    }
                )
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun AppBar(){
    val context = LocalContext.current
    Row {
        Image(
            painter = painterResource(R.drawable.acleda_logo),
            contentDescription = "Logo",
            modifier = Modifier.weight(2f)
        )
        Spacer(modifier = Modifier.weight(2f))
        Row (modifier = Modifier.weight(1f)){
            Image(
                painter = painterResource(R.drawable.ic_notification),
                contentDescription = "Notification",
                modifier = Modifier
                    .width(35.dp)
                    .height(35.dp)
                    .clickable {
                        showToast(context, "Notification")
                    }
            )
            Spacer(modifier = Modifier.width(10.dp))
            Image(
                painter = painterResource(R.drawable.ic_qr),
                contentDescription = "Notification",
                modifier = Modifier
                    .width(35.dp)
                    .height(35.dp)
                    .clickable {
                        showToast(context, "My KHQR")
                    }
            )
        }
    }
}

@Composable
private fun HomeProfile(){
    Row (modifier = Modifier.fillMaxWidth()) {
        RoundImage(
            imagePainter = painterResource(R.drawable.ic_notification_foreground),
            modifier = Modifier
                .width(50.dp)
                .height(50.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column (modifier = Modifier.height(50.dp)) {
            Row {
                Text("Hello, ", color = Color.White)
                Text("Compose", color = Color.White)
            }
            Row {
                Text("Profile", color = Color.White)
                Spacer(modifier = Modifier.width(4.dp))
                Image(
                    painter = painterResource(R.drawable.ic_more),
                    contentDescription = "Edit",
                    modifier = Modifier
                        .width(20.dp)
                        .height(20.dp)
                )
            }
        }
    }
}

@Composable
private fun HomeViewAccount(){
    var isShowBalance by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .border(width = 1.dp, color = Blue, shape = RoundedCornerShape(12.dp))
            .background(color = Color.Transparent, shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
            .clickable {
                showToast(context, "View Account")
            }
    ){
        Row (modifier = Modifier.fillMaxWidth()) {
            RoundImage(
                imagePainter = painterResource(R.drawable.ic_notification_foreground),
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
            )
            Spacer(modifier = Modifier
                .weight(1f)
                .background(color = Color.Blue))
            Column (modifier = Modifier.weight(2f)) {
                Row (modifier = Modifier.clickable { isShowBalance = !isShowBalance }){
                    ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
                        val (txtTotalBalanceRefs, icEyeRefs) = createRefs()
                        Text("Total Balance", color = Color.White, modifier = Modifier
                            .padding(end = 12.dp)
                            .constrainAs(txtTotalBalanceRefs) {
                                end.linkTo(icEyeRefs.start)
                            }
                        )
                        if (!isShowBalance){
                            Image(
                                painter = painterResource(R.drawable.ic_eye_open),
                                contentDescription = "Show",
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(20.dp)
                                    .constrainAs(icEyeRefs) {
                                        top.linkTo(parent.top)
                                        end.linkTo(parent.end)
                                    }
                            )
                        }else {
                            Image(
                                painter = painterResource(R.drawable.ic_eye_closed),
                                contentDescription = "Show",
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(20.dp)
                                    .constrainAs(icEyeRefs) {
                                        top.linkTo(parent.top)
                                        end.linkTo(parent.end)
                                    }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Row {
                    ConstraintLayout (modifier = Modifier.fillMaxWidth()){
                        val (txtBalanceRielRefs, icRielRefs) = createRefs()
                        if (!isShowBalance){
                            Text("10000", color = Color.White, modifier = Modifier
                                .constrainAs(txtBalanceRielRefs) {
                                    end.linkTo(icRielRefs.start)
                                }
                            )
                        }else {
                            Box(modifier = Modifier
                                .background(color = Color.Transparent)
                                .constrainAs(txtBalanceRielRefs) {
                                    end.linkTo(icRielRefs.start)
                                }
                            ){
                                Text("10000")
                                Box(modifier = Modifier
                                    .matchParentSize()
                                    .background(color = Color.White))
                            }
                        }
                        Image(
                            painter = painterResource(R.drawable.ic_riel),
                            contentDescription = "Show",
                            modifier = Modifier
                                .width(20.dp)
                                .height(20.dp)
                                .constrainAs(icRielRefs) {
                                    end.linkTo(parent.end)
                                }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Row {
                    ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
                        val (txtBalanceDollarRefs, icDollarRefs) = createRefs()
                        if (!isShowBalance){
                            Text("3000000", color = Color.White, modifier = Modifier
                                .constrainAs(txtBalanceDollarRefs) {
                                    end.linkTo(icDollarRefs.start)
                                }
                            )
                        }else {
                            Box(modifier = Modifier
                                .background(color = Color.Transparent)
                                .constrainAs(txtBalanceDollarRefs) {
                                    end.linkTo(icDollarRefs.start)
                                }
                            ){
                                Text("3000000")
                                Box(modifier = Modifier
                                    .matchParentSize()
                                    .background(color = Color.White))
                            }
                        }
                        Image(
                            painter = painterResource(R.drawable.ic_dollar),
                            contentDescription = "Show",
                            modifier = Modifier
                                .width(20.dp)
                                .height(20.dp)
                                .constrainAs(icDollarRefs) {
                                    end.linkTo(parent.end)
                                }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
private fun HomeMenu(){
    val context = LocalContext.current
    val menuList = HomeDataSource.getHomeMenus()
    Row (modifier = Modifier.fillMaxWidth()) {
        IconWithTextRowItem(
            painter = painterResource(R.drawable.ic_payment),
            txtTitle = "Payment",
            modifier = Modifier
                .weight(1f)
                .clickable {
                    showToast(context = context, "Payment")
                }
        )
        Spacer(modifier = Modifier.width(16.dp))
        IconWithTextRowItem(
            painter = painterResource(R.drawable.ic_mobile_top_up),
            txtTitle = "Top up",
            modifier = Modifier
                .weight(1f)
                .clickable {
                    showToast(context = context, "Top Up")
                }
        )
    }
    Spacer(modifier = Modifier.height(16.dp))
    FlowRow (
        maxItemsInEachRow = 3,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ){
        menuList.forEachIndexed { index, item ->
            IconWithTextColumnItem(
                painter = item.icon,
                txtTitle = item.txtTitle,
                onClick = {
                    showToast(context = context, item.txtTitle)
                },
                // Fit 3 per row (adjust as needed)
                modifier = Modifier.fillMaxWidth(0.3f)
            )
        }
    }
}

@Composable
private fun IconWithTextColumnItem(painter: Painter, txtTitle: String, modifier: Modifier = Modifier, onClick: () -> Unit){
    Box (
        modifier = modifier
            .border(width = 1.dp, color = Blue, shape = RoundedCornerShape(12.dp))
            .background(color = Color.Transparent, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
            .clickable {
                onClick()
            }
    ){
        Column (
            modifier = Modifier.height(70.dp)
        ){
            ConstraintLayout(modifier = Modifier.fillMaxSize()) {
                val (imageViewRefs, titleRefs) = createRefs()
                Image(
                    painter = painter,
                    contentDescription = "Icon",
                    modifier = Modifier
                        .size(30.dp)
                        .constrainAs(imageViewRefs) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                            bottom.linkTo(titleRefs.top)
                        }
                )
                Text(text = txtTitle, color = Color.White, overflow = TextOverflow.Ellipsis, maxLines = 1,modifier = Modifier
                    .padding(top = 8.dp)
                    .constrainAs(titleRefs) {
                        top.linkTo(imageViewRefs.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                    }
                )
            }
        }
    }
}

@Composable
private fun IconWithTextRowItem(
    painter: Painter, txtTitle: String, modifier: Modifier = Modifier,
){
    Box (
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .border(width = 1.dp, color = Blue, shape = RoundedCornerShape(12.dp))
            .background(color = Color.Transparent, shape = RoundedCornerShape(12.dp))
    ){
        Row (
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize().padding(start = 12.dp),
        ){
            Image(painter = painter, contentDescription = txtTitle, Modifier.size(30.dp))
            Text(text = txtTitle, Modifier.padding(start = 8.dp), color = Color.White)
        }
    }
}

@Composable
private fun HomeOtherMenu(){
    val homeOtherMenus = HomeDataSource.getHomeOtherMenus()
    val context = LocalContext.current
    Box (
        modifier = Modifier.fillMaxWidth().height(120.dp)
            .background(color = Pink80, shape = RoundedCornerShape(12.dp))
            .border(width = 0.dp, color = Pink80, shape = RoundedCornerShape(12.dp))){
        LazyRow (
            modifier = Modifier.fillMaxWidth().fillMaxHeight(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ){
            items(homeOtherMenus.size){ index ->
                OtherMenuItem(
                    image = homeOtherMenus[index].icon,
                    title = homeOtherMenus[index].txtTitle,
                    onClick = {
                        showToast(context = context, "Clicked ${homeOtherMenus[index].txtTitle}")
                    }
                )
            }
        }
    }
}

@Composable
private fun OtherMenuItem(image: Painter, title: String, onClick : () -> Unit){
    Column (
        modifier = Modifier.size(100.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(
            modifier = Modifier.size(70.dp)
                .background(color = Color.Transparent, shape = RoundedCornerShape(16.dp))
                .border(width = 1.dp, color = Blue, shape = RoundedCornerShape(16.dp))
                .clickable { onClick() }
        ){
            Image(
                painter = image, contentDescription = title,
                modifier = Modifier.fillMaxSize().padding(18.dp)
            )
        }
        Text(title, overflow = TextOverflow.Ellipsis, maxLines = 1, color = Color.White)
    }
}

@OptIn(ExperimentalPagerApi::class)
@Composable
private fun HomeRecommended(){
    val pageCount = 3
    val pagerState = rememberPagerState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            val nextPage = (pagerState.currentPage + 1) % pageCount
            coroutineScope.launch {
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Column (modifier = Modifier.fillMaxWidth()){
        Text("Recommended", color = Color.White)
        Spacer(modifier = Modifier.height(4.dp))
        HorizontalPager(
            count = pageCount,
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            itemSpacing = 22.dp
        ) { page ->
            when (page) {
                0 -> TermDepositPager()
                1 -> OfferQrPager()
                2 -> LoanPager()
                else -> {}
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalPagerIndicator(
            pagerState = pagerState, activeColor = Color.White, inactiveColor = Color.Black, indicatorWidth = 10.dp, indicatorHeight = 10.dp, spacing = 12.dp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun TermDepositPager(){
    val context = LocalContext.current
    Box(
        Modifier
            .fillMaxWidth().height(140.dp)
            .background(color = Pink80, shape = RoundedCornerShape(12.dp))
            .border(width = 0.dp, color = Pink80, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ){
        val txtStyle = TextStyle (
            color = Color.White
        )
        ConstraintLayout(modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()) {
            val (textRefs, buttonRefs) = createRefs()
            Column (modifier = Modifier.constrainAs(textRefs){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }) {
                Text("Welcome", style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                ))
                Text("SAO RATHA !", style = txtStyle)
                Text("Get high interest for term deposit", style = txtStyle)
            }
            Button(
                onClick = {
                    showToast(context = context, "Term deposit")
                },
                modifier = Modifier.constrainAs(buttonRefs){
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            ) {
                Text("Click Here")
            }
        }
    }
}

@Composable
private fun OfferQrPager(){
    val context = LocalContext.current
    Box(
        Modifier
            .fillMaxWidth().height(140.dp)
            .background(color = Blue, shape = RoundedCornerShape(12.dp))
            .border(width = 0.dp, color = Blue, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ){
        val txtStyle = TextStyle (
            color = Color.White
        )
        ConstraintLayout(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
            val (textRefs, buttonRefs) = createRefs()
            Column (modifier = Modifier.constrainAs(textRefs){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }) {
                Text("Welcome", style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                ))
                Text("SAO RATHA !", style = txtStyle)
                Text("Offer KHQR or POS for your business.", style = txtStyle)
            }
            Button(
                onClick = {
                    showToast(context = context, "Offer KHQR or POS")
                },
                modifier = Modifier.constrainAs(buttonRefs){
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            ) {
                Text("Click Here")
            }
        }
    }
}

@Composable
private fun LoanPager(){
    val context = LocalContext.current
    Box(
        Modifier.fillMaxWidth().height(140.dp)
            .background(color = Purple40, shape = RoundedCornerShape(12.dp))
            .border(width = 0.dp, color = Purple40, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ){
        val txtStyle = TextStyle (
            color = Color.White
        )
        ConstraintLayout(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
            val (textRefs, buttonRefs) = createRefs()
            Column (modifier = Modifier.constrainAs(textRefs){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }) {
                Text("Welcome", style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                ))
                Text("SAO RATHA !", style = txtStyle)
                Text("Get your loans for business expansion or other uses quickly.", style = txtStyle)
            }
            Button(
                onClick = {
                    showToast(context = context, "Get your loans")
                },
                modifier = Modifier.constrainAs(buttonRefs){
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                }
            ) {
                Text("Click Here")
            }
        }
    }
}

@Composable
private fun HomePublicServices(){
    val homeMenuServices = HomeDataSource.getHomeMenuServices()
    val context = LocalContext.current
    Column {
        Text("Public Services", color = Color.White)
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            Modifier.fillMaxWidth().height(140.dp)
                .background(color = Pink80, shape = RoundedCornerShape(12.dp))
                .border(width = 0.dp, color = Pink80, shape = RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            LazyRow (modifier = Modifier.fillMaxWidth()
                .fillMaxHeight(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(homeMenuServices.size) {
                    HomePublicServiceItem(
                        painter = homeMenuServices[it].icon,
                        txtTitle = homeMenuServices[it].txtTitle,
                        onClick = {
                            showToast(context = context, "Clicked ${homeMenuServices[it].txtTitle}")
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomePublicServiceItem(
    painter: Painter,
    txtTitle: String,
    onClick: () -> Unit,
){
    Box(
        Modifier.width(80.dp).height(100.dp)
            .background(color = Color.Transparent, shape = RoundedCornerShape(12.dp))
            .border(width = 0.dp, color = Color.White, shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
            .clickable {
                onClick()
            }
    ){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            RoundImage(
                imagePainter = painter,
                modifier = Modifier.size(50.dp)
            )
            Text(text = txtTitle, color = Color.White, style = TextStyle(
                fontSize = 12.sp
            ), maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeAppearance(onCallBack: (mainBgTheme: Int) -> Unit){
    val bottomSheetParentState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val bottomSheetChildState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var isBottomSheetParentShow by remember { mutableStateOf(false) }
    var isBottomSheetChildShow by remember { mutableStateOf(false) }
    val childTheme = remember { mutableStateListOf<Child>()}
    val context = LocalContext.current
    val themeMode = ThemeManager().getThemesListFromJson(context)
    Column {
        Text("Appearance", color = Color.White)
        Spacer(modifier = Modifier.height(8.dp))










































        Box(Modifier.fillMaxWidth().height(100.dp)
            .background(color = Purple40, shape = RoundedCornerShape(12.dp))) {
            Image(
                painter = painterResource(R.drawable.bg_appearance),
                contentDescription = "Appearance",
                modifier = Modifier.fillMaxSize()
            )
            ConstraintLayout(modifier = Modifier.fillMaxSize()) {
                val (btnCustomizeRefs) = createRefs()
                Box(
                    modifier = Modifier.background(color = Color.Transparent).padding(end = 14.dp)
                        .clickable {
                            isBottomSheetParentShow = true
                        }
                        .border(width = 1.dp, color = Blue, shape = RoundedCornerShape(22.dp))
                        .constrainAs(btnCustomizeRefs) {
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                            end.linkTo(parent.end)
                        }
                ){
                    Text("Customize", modifier = Modifier.padding(vertical = 6.dp, horizontal = 14.dp), color = Color.White)
                }
            }
        }
    }
    // Parent
    if (isBottomSheetParentShow){
        ModalBottomSheet(
            onDismissRequest = {
                isBottomSheetParentShow = false
            },
            sheetState = bottomSheetParentState,
        ){
            Column (modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally){
                Text("Appearance")
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    Modifier.background(color = Pink80, shape = RoundedCornerShape(12.dp)).padding(12.dp)
                ){
                    LazyRow (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)){
                        items(themeMode!!.size) { index ->
                            AppearanceItem(
                                themeMode[index].name.toString(),
                                themeMode[index].bgThemeId!!,
                                onClicked = {
                                    isBottomSheetChildShow = true
                                    showToast(context = context, "Clicked ${themeMode[index].name}")
                                    themeMode[index].childList.forEach {
                                        childTheme.add(it)
                                    }
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Box(Modifier.fillMaxWidth().height(50.dp)
                    .background(color = Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(12.dp)){
                    Row {
                        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
                            val (textRefs, iconRefs) = createRefs()
                            Text("Text Size", modifier = Modifier.constrainAs(textRefs){
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            })
                            Image(painter = painterResource(R.drawable.ic_more), contentDescription = "Text Size", modifier = Modifier.constrainAs(iconRefs){
                                end.linkTo(parent.end)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            })
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Box(Modifier.fillMaxWidth().height(50.dp)
                    .background(color = Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(12.dp)){
                    Row {
                        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
                            val (textRefs, iconRefs) = createRefs()
                            Text("Recent Translation", modifier = Modifier.constrainAs(textRefs){
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            })
                            Switch(
                                checked = false,
                                onCheckedChange = {
                                    showToast(context = context, "Recent Translation")
                                },
                                modifier = Modifier.constrainAs(iconRefs){
                                    end.linkTo(parent.end)
                                    top.linkTo(parent.top)
                                    bottom.linkTo(parent.bottom)
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
    // Child
    if (isBottomSheetChildShow){
        ModalBottomSheet(
            onDismissRequest = { isBottomSheetChildShow = false },
            sheetState = bottomSheetChildState,
        ) {
            Column (modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Select Theme")
                Spacer(modifier = Modifier.height(8.dp))
                Box(Modifier
                    .background(color = Blue, shape = RoundedCornerShape(12.dp))
                    .padding(12.dp)){
                    LazyRow (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(childTheme.size){
                            ThemeItem(
                                txtTitle = childTheme[it].name.toString(),
                                painterResId = childTheme[it].bgChildThemeId!!,
                                dotColor = childTheme[it].dotColor.toString(),
                                onClicked = {
                                    onCallBack(childTheme[it].bgChildThemeSelectedId!!)
                                    isBottomSheetChildShow = false
                                    isBottomSheetParentShow = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AppearanceItem(
    txtTitle: String, painterResId: Int, onClicked: () -> Unit,
){
    Column (modifier = Modifier
        .wrapContentWidth()
        .clickable { onClicked() }, horizontalAlignment = Alignment.CenterHorizontally) {
        Row {
            Text(txtTitle)
            Spacer(modifier = Modifier.width(2.dp))
            Image(painterResource(R.drawable.ic_more), contentDescription = "More", modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.height(4.dp))
        Image(
            painter = painterResource(id = painterResId),
            contentDescription = txtTitle,
            modifier = Modifier.height(120.dp).width(100.dp)
        )
    }
}

@Composable
private fun ThemeItem(
    txtTitle: String, painterResId: Int, dotColor: String, onClicked: () -> Unit,
){
    Column (modifier = Modifier
        .wrapContentWidth()
        .clickable { onClicked() }, horizontalAlignment = Alignment.CenterHorizontally){
        Image(
            painter = painterResource(id = painterResId),
            contentDescription = txtTitle,
            modifier = Modifier.height(140.dp).width(80.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        RoundBox(
            backgroundColor = Color(dotColor.toColorInt()),
            modifier = Modifier.size(8.dp)
        )
    }
}

