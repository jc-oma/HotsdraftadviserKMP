package com.example.hotsdraftadviser_kmp

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.example.hotsdraftadviser_kmp.composables.CameraIcon
import com.example.hotsdraftadviser_kmp.composables.ExpandFrameIcon
import com.example.hotsdraftadviser_kmp.composables.SpeakerMuteIcon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow.Companion.Ellipsis
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hotsdraftadviser_kmp.Utilitys.getPlatformType
import com.example.hotsdraftadviser_kmp.composables.GooglePlayLinkImage
import com.example.hotsdraftadviser_kmp.composables.ImpressumComposable
import com.example.hotsdraftadviser_kmp.composables.MenuComposable
import com.example.hotsdraftadviser_kmp.composables.PayPalPoolLink
import com.example.hotsdraftadviser_kmp.composables.champListPortraitItem.AvailableChampListComposable
import com.example.hotsdraftadviser_kmp.composables.champListPortraitItem.AvailableChampPortraitComposable
import com.example.hotsdraftadviser_kmp.composables.champListPortraitItem.AvailableWebChampListComposable
import com.example.hotsdraftadviser_kmp.composables.cookiesBanner.CookiesBannerComposable
import com.example.hotsdraftadviser_kmp.composables.getColorByHexString
import com.example.hotsdraftadviser_kmp.composables.getColorByHexStringForET
import com.example.hotsdraftadviser_kmp.composables.menus.DisclaimerComposable
import com.example.hotsdraftadviser_kmp.composables.menus.FloatingActionButtonMainActivity
import com.example.hotsdraftadviser_kmp.composables.menus.tutorial.TutorialCarouselComposable
import com.example.hotsdraftadviser_kmp.composables.searchbar.MapSearchBar
import com.example.hotsdraftadviser_kmp.enums.PlatformType
import com.example.hotsdraftadviser_kmp.enums.SortState
import com.example.hotsdraftadviser_kmp.filter.SearchAndFilterRowForChampsSmall
import com.example.hotsdraftadviser_kmp.pickedChamps.ListOfPickedChampsComposable
import hotsdraftadviser_kmp.composeapp.generated.resources.Res
import hotsdraftadviser_kmp.composeapp.generated.resources.app_Background
import hotsdraftadviser_kmp.composeapp.generated.resources.tutorial_tap_map
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
@Preview
fun App(
    viewModel: MainViewModel = viewModel(
        factory = mainViewModelFactory,
    )
) {
    val mapList by viewModel.filteredMaps.collectAsState(emptyList())
    val choosenMap by viewModel.choosenMap.collectAsState("")
    val chosableChampList by viewModel.chosableChampList.collectAsState(emptyList())
    val sortState by viewModel.sortState.collectAsState(SortState.CHAMPNAME)
    val searchQueryMaps by viewModel.filterMapsString.collectAsState()
    val searchQueryOwnTChamps by viewModel.filterOwnChampString.collectAsState()
    val roleFilter by viewModel.roleFilter.collectAsState()
    val ownPickScore by viewModel.ownPickScore.collectAsState()
    val theirPickScore by viewModel.theirPickScore.collectAsState()
    val capturedScreen by viewModel.capturedScreen.collectAsState()
    val ocrResult by viewModel.ocrResult.collectAsState()

    val targetUIStateByChoosenMap by viewModel.targetState.collectAsState()

    val theirPickedChamps by viewModel.pickedTheirTeamChamps.collectAsState()
    val ownPickedChamps by viewModel.pickedOwnTeamChamps.collectAsState()

    val screenBackgroundColor = "150e35ff"
    val textColor = "f8f8f9ff"
    val mapTextColor = "AFEEEEff"
    val composeTextColor = getColorByHexString(textColor)
    val composeMapTextColor = getColorByHexStringForET(mapTextColor)

    var targetStateMapName by remember { mutableStateOf<String>("") }

    val isDisclaymerShown by viewModel.isDisclaymerShown.collectAsState()
    val isTutorialShown by viewModel.isTutorialShown.collectAsState()
    val isListMode by viewModel.isListMode.collectAsState()
    val isStarRatingMode by viewModel.isStarRatingMode.collectAsState()

    val isCookieBanner by viewModel.isCookieBanner.collectAsState()
    val isLegalNotice by viewModel.isLegalNotice.collectAsState()

    val platformType = remember { getPlatformType() }
    val modifier = Modifier
    var composeScreenBackgroundColor: Color = Color.Transparent

    if (platformType == PlatformType.WEB) {
        val webPadding = 160.dp
        modifier.padding(start = webPadding, end = webPadding)
        composeScreenBackgroundColor = getColorByHexString(screenBackgroundColor)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButtonMainActivity(
                resetSelections = {
                    viewModel.resetAll()
                    viewModel.incrementResetCounter()
                },
                resetCount = 0
            )
        }
    ) { innerPadding ->
        MaterialTheme {
            Image(
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                painter = painterResource(
                    resource = Res.drawable.app_Background,
                ),
                contentDescription = "background"
            )
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomStart) {
                Column {
                    GooglePlayLinkImage()
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable{viewModel.toggleLegalNotice()},
                        text = "legal notice",
                        textDecoration = TextDecoration.Underline,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable{viewModel.toggleLegalNotice()},
                        text = "privacy policy",
                        textDecoration = TextDecoration.Underline,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable{viewModel.toggleLegalNotice()},
                        text = "disclaimer",
                        textDecoration = TextDecoration.Underline,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }
            if (isCookieBanner) {
                SharedTransitionLayout {
                    AnimatedContent(
                        modifier = Modifier,
                        targetState = targetUIStateByChoosenMap
                    ) { targetState ->
                        val animatedVisibilityScope = this@AnimatedContent
                        val sharedTransitionScope = this@SharedTransitionLayout

                        Column(
                            modifier = modifier
                                .fillMaxSize()
                                .background(composeScreenBackgroundColor)
                        ) {
                            if (targetState) {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    // Header Bar
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 24.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text(
                                                text = "Draft-Assistent",
                                                color = Color.White,
                                                fontSize = 22.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Box(
                                                modifier = Modifier
                                                    .background(Color(0xFF182030), shape = RoundedCornerShape(50))
                                                    .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.5f), shape = RoundedCornerShape(50))
                                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(8.dp)
                                                            .background(Color(0xFFEF4444), shape = CircleShape)
                                                    )
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Text(
                                                        text = "LIVE",
                                                        color = Color.White,
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(
                                                onClick = { viewModel.toggleTutorial() },
                                                modifier = Modifier
                                                    .padding(end = 8.dp)
                                                    .size(36.dp)
                                                    .background(Color(0xFF1E293B), shape = CircleShape)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Settings,
                                                    contentDescription = "Settings",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                            IconButton(
                                                onClick = {
                                                    viewModel.resetAll()
                                                    viewModel.incrementResetCounter()
                                                },
                                                modifier = Modifier
                                                    .size(36.dp)
                                                    .background(Color(0xFF1E293B), shape = CircleShape)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Refresh,
                                                    contentDescription = "Reset",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Main Two-Column Layout
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 24.dp, vertical = 8.dp)
                                    ) {
                                        // Left Column: Live Stream & Screen Capture Box + Status Bar
                                        Column(
                                            modifier = Modifier
                                                .width(320.dp)
                                                .padding(end = 16.dp)
                                        ) {
                                            // Live Stream / Screen Capture Video Box
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(185.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Color(0xFF0F172A))
                                                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                                    .clickable {
                                                        viewModel.captureScreen()
                                                    }
                                            ) {
                                                if (capturedScreen != null) {
                                                    Image(
                                                        bitmap = capturedScreen!!,
                                                        contentDescription = "Captured Screen",
                                                        modifier = Modifier.fillMaxSize(),
                                                        contentScale = ContentScale.Crop
                                                    )
                                                } else {
                                                    Image(
                                                        painter = painterResource(Res.drawable.tutorial_tap_map),
                                                        contentDescription = "Live Stream Preview",
                                                        modifier = Modifier.fillMaxSize(),
                                                        contentScale = ContentScale.Crop,
                                                        colorFilter = ColorFilter.tint(Color.Black.copy(alpha = 0.35f), BlendMode.Darken)
                                                    )

                                                    Column(
                                                        modifier = Modifier
                                                            .fillMaxSize()
                                                            .padding(12.dp),
                                                        verticalArrangement = Arrangement.Center
                                                    ) {
                                                        Spacer(modifier = Modifier.weight(1f))
                                                        Text(
                                                            text = "DIGITALER DURCHBRUCH",
                                                            color = Color.White,
                                                            fontSize = 15.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                        Text(
                                                            text = "Wie KI Ihr Business transformiert",
                                                            color = Color(0xFFCBD5E1),
                                                            fontSize = 10.sp
                                                        )
                                                        Spacer(modifier = Modifier.weight(1f))
                                                    }
                                                }

                                                // Green OCR Boundary Rectangles Overlay
                                                com.example.hotsdraftadviser_kmp.composables.OcrBoundaryOverlay(
                                                    modifier = Modifier.fillMaxSize()
                                                )

                                                // Top-left Badges
                                                Row(
                                                    modifier = Modifier
                                                        .align(Alignment.TopStart)
                                                        .padding(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .background(Color.Black.copy(alpha = 0.7f), shape = RoundedCornerShape(4.dp))
                                                            .padding(horizontal = 6.dp, vertical = 3.dp)
                                                    ) {
                                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                                            Box(
                                                                modifier = Modifier
                                                                    .size(6.dp)
                                                                    .background(Color(0xFFEF4444), shape = CircleShape)
                                                            )
                                                            Spacer(modifier = Modifier.width(4.dp))
                                                            Text(
                                                                text = "LIVE STREAM",
                                                                color = Color.White,
                                                                fontSize = 9.sp,
                                                                fontWeight = FontWeight.Bold
                                                            )
                                                        }
                                                    }

                                                    Spacer(modifier = Modifier.width(6.dp))

                                                    Box(
                                                        modifier = Modifier
                                                            .background(Color.Black.copy(alpha = 0.7f), shape = RoundedCornerShape(4.dp))
                                                            .padding(horizontal = 6.dp, vertical = 3.dp)
                                                    ) {
                                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                                            Box(
                                                                modifier = Modifier
                                                                    .size(6.dp)
                                                                    .background(Color(0xFFEF4444), shape = CircleShape)
                                                            )
                                                            Spacer(modifier = Modifier.width(4.dp))
                                                            Text(
                                                                text = "LIVE • 4.8K ZUSCHAUER",
                                                                color = Color.White,
                                                                fontSize = 9.sp,
                                                                fontWeight = FontWeight.Bold
                                                            )
                                                        }
                                                    }
                                                }

                                                // Top-Right Badge: Jetzt live!
                                                Box(
                                                    modifier = Modifier
                                                        .align(Alignment.TopEnd)
                                                        .padding(8.dp)
                                                        .background(Color(0xFF334155).copy(alpha = 0.8f), shape = RoundedCornerShape(4.dp))
                                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                                ) {
                                                    Text(
                                                        text = "Jetzt live!",
                                                        color = Color.White,
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                }

                                                // Center Overlay: Capture Screen Button
                                                Box(
                                                    modifier = Modifier
                                                        .align(Alignment.Center)
                                                        .background(Color.Black.copy(alpha = 0.6f), shape = RoundedCornerShape(20.dp))
                                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                                ) {
                                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                                        CameraIcon(tint = Color.White, size = 14.dp)
                                                        Spacer(modifier = Modifier.width(6.dp))
                                                        Text(
                                                            text = if (capturedScreen != null) "Erneut erfassen" else "Bildschirm erfassen",
                                                            color = Color.White,
                                                            fontSize = 11.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }

                                                // Bottom Control Overlay Icons (Volume & Expand)
                                                Row(
                                                    modifier = Modifier
                                                        .align(Alignment.BottomCenter)
                                                        .fillMaxWidth()
                                                        .padding(8.dp),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(24.dp)
                                                            .background(Color.Black.copy(alpha = 0.6f), shape = CircleShape),
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        SpeakerMuteIcon(tint = Color.White, size = 12.dp)
                                                    }

                                                    Box(
                                                        modifier = Modifier
                                                            .size(24.dp)
                                                            .background(Color.Black.copy(alpha = 0.6f), shape = CircleShape),
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        ExpandFrameIcon(tint = Color.White, size = 12.dp)
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(12.dp))

                                            // Status Bar Card below Live Stream Box
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Color(0xFF131B2A))
                                                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                                    .padding(horizontal = 14.dp, vertical = 14.dp)
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(10.dp)
                                                            .background(Color(0xFF00F2FE), shape = CircleShape)
                                                    )
                                                    Spacer(modifier = Modifier.width(10.dp))
                                                    Text(
                                                        text = if (capturedScreen != null)
                                                            "Bildschirm erfasst • Wähle die aktuelle Karte für den Draft"
                                                        else
                                                            "Live-Stream aktiv • Wähle die aktuelle Karte für den Draft",
                                                        color = Color.White,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(12.dp))

                                            // Realtime OCR Recognition Results Window
                                            com.example.hotsdraftadviser_kmp.composables.OcrResultsCard(
                                                ocrResult = ocrResult
                                            )
                                        }

                                        // Right Column: Map Search Bar & Map Grid
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .fillMaxHeight()
                                        ) {
                                            // Map Search Bar
                                            MapSearchBar(
                                                searchQuery = searchQueryMaps,
                                                updateMapsSearchQuery = { viewModel.updateMapsSearchQuery(it) },
                                                label = "Nach Karte suchen..."
                                            )

                                            Spacer(modifier = Modifier.height(16.dp))

                                            // Map Grid
                                            if (mapList.isEmpty()) {
                                                Text(
                                                    text = "Loading maps or no maps found",
                                                    color = Color.White,
                                                    modifier = Modifier.padding(16.dp)
                                                )
                                            } else {
                                                LazyVerticalGrid(
                                                    columns = GridCells.Fixed(2),
                                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                                    verticalArrangement = Arrangement.spacedBy(12.dp),
                                                    contentPadding = PaddingValues(bottom = 60.dp),
                                                    modifier = Modifier.fillMaxSize()
                                                ) {
                                                    items(mapList) { map ->
                                                        val mapShape = RoundedCornerShape(12.dp)
                                                        val isSelected = (choosenMap == map || targetStateMapName == map)
                                                        val displayName = Utilitys.mapMapNameToDisplayName(map)

                                                        with(sharedTransitionScope) {
                                                            Box(
                                                                modifier = Modifier
                                                                    .fillMaxWidth()
                                                                    .height(115.dp)
                                                                    .background(Color(0xFF131B2A), shape = mapShape)
                                                                    .sharedBounds(
                                                                        sharedContentState = rememberSharedContentState(key = "image$map"),
                                                                        animatedVisibilityScope = animatedVisibilityScope
                                                                    )
                                                                    .border(
                                                                        width = if (isSelected) 2.dp else 1.dp,
                                                                        color = if (isSelected) Color(0xFF38BDF8) else Color(0xFF1E293B),
                                                                        shape = mapShape
                                                                    )
                                                                    .clip(mapShape)
                                                                    .clickable {
                                                                        viewModel.setChosenMapByName(map)
                                                                        targetStateMapName = map
                                                                    },
                                                                contentAlignment = Alignment.Center
                                                            ) {
                                                                // Map Artwork Image
                                                                Image(
                                                                    modifier = Modifier.fillMaxSize(),
                                                                    contentScale = ContentScale.Crop,
                                                                    painter = painterResource(
                                                                        resource = Utilitys.mapMapNameToDrawable(map)!!
                                                                    ),
                                                                    contentDescription = map
                                                                )

                                                                // Dark Gradient Overlay
                                                                Box(
                                                                    modifier = Modifier
                                                                        .fillMaxSize()
                                                                        .background(
                                                                            brush = Brush.verticalGradient(
                                                                                colors = listOf(
                                                                                    Color.Black.copy(alpha = 0.2f),
                                                                                    Color.Black.copy(alpha = 0.5f),
                                                                                    Color.Black.copy(alpha = 0.85f)
                                                                                )
                                                                            )
                                                                        )
                                                                )

                                                                // Highlight Accent Side Handles for Selected Card (matching "Verfluchtes Tal" in screenshot)
                                                                if (isSelected) {
                                                                    Box(
                                                                        modifier = Modifier
                                                                            .align(Alignment.CenterStart)
                                                                            .width(5.dp)
                                                                            .fillMaxHeight(0.75f)
                                                                            .background(Color(0xFFE2E8F0), shape = RoundedCornerShape(3.dp))
                                                                    )
                                                                    Box(
                                                                        modifier = Modifier
                                                                            .align(Alignment.CenterEnd)
                                                                            .width(5.dp)
                                                                            .fillMaxHeight(0.75f)
                                                                            .background(Color(0xFFE2E8F0), shape = RoundedCornerShape(3.dp))
                                                                    )
                                                                }

                                                                // Centered Bold Map Name
                                                                Text(
                                                                    modifier = Modifier
                                                                        .fillMaxWidth()
                                                                        .padding(horizontal = 12.dp),
                                                                    text = displayName,
                                                                    color = Color.White,
                                                                    fontSize = 15.sp,
                                                                    fontWeight = FontWeight.Bold,
                                                                    textAlign = TextAlign.Center
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                Row(modifier = Modifier.padding(end = 160.dp)) {
                                    val shape = RoundedCornerShape(4.dp)
                                    Spacer(modifier = Modifier.weight(0.15f))
                                    with(sharedTransitionScope) {
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .padding(start = 8.dp, end = 8.dp)
                                                .background(
                                                    composeScreenBackgroundColor,
                                                    shape = shape
                                                )
                                                .height(48.dp)
                                                .border(1.dp, composeTextColor, shape = shape)
                                                .clickable {
                                                    viewModel.clearChoosenMap()
                                                }
                                                .clip(shape)
                                                .sharedBounds(
                                                    sharedContentState = rememberSharedContentState(
                                                        key = "image$targetStateMapName"
                                                    ),
                                                    animatedVisibilityScope = animatedVisibilityScope
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {

                                            Image(
                                                modifier = Modifier
                                                    .fillMaxSize(),
                                                contentScale = ContentScale.Crop,
                                                painter = painterResource(
                                                    resource = Utilitys.mapMapNameToDrawable(
                                                        targetStateMapName
                                                    )!!
                                                ),
                                                contentDescription = choosenMap,
                                                colorFilter = ColorFilter.tint(
                                                    Color.Black.copy(alpha = 0.5f),
                                                    blendMode = BlendMode.Darken
                                                )
                                            )

                                            Box(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                            ) {

                                                Text(
                                                    text = Utilitys.mapMapNameToDisplayName(targetStateMapName),
                                                    fontSize = 20.sp,
                                                    color = Color.White,
                                                    overflow = Ellipsis,
                                                    textAlign = TextAlign.Center,
                                                    maxLines = 1,
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(
                                                            top = 12.dp,
                                                            start = 12.dp,
                                                            end = 12.dp
                                                        ),
                                                )

                                            }
                                        }
                                    }

                                    MenuComposable(
                                        modifier = Modifier.weight(0.24f),
                                        onDisclaymer = { viewModel.toggleDisclaymer() },
                                        onToggleListMode = { viewModel.toggleListMode() },
                                        onToggleStarRating = { viewModel.toggleStarRateMode() },
                                        onTutorial = { viewModel.toggleTutorial() },
                                        isListMode = isListMode,
                                        isStarRating = isStarRatingMode
                                    )
                                }
                            }


                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                            ) { }


                            if (choosenMap.isNotEmpty()) {
                                if (!(theirPickedChamps.isEmpty() && ownPickedChamps.isEmpty())) {
                                    ListOfPickedChampsComposable(
                                        ownPickedChamps = ownPickedChamps,
                                        theirPickedChamps = theirPickedChamps,
                                        composeTextColor = composeTextColor,
                                        removePick = { i, teamSide ->
                                            viewModel.removePick(
                                                i,
                                                teamSide
                                            )
                                        },
                                        ownPickScore = ownPickScore,
                                        theirPickScore = theirPickScore,
                                        isStarrating = isStarRatingMode
                                    )
                                }
                                val favFilter by viewModel.favFilter.collectAsState(false)
                                SearchAndFilterRowForChampsSmall(
                                    searchQueryOwnTChamps = searchQueryOwnTChamps,
                                    roleFilter = roleFilter,
                                    favFilter = favFilter,
                                    setRoleFilter = { roleEnum -> viewModel.setRoleFilter(roleEnum) },
                                    updateChampSearchQuery = { queryString ->
                                        viewModel.updateChampSearchQuery(
                                            queryString
                                        )
                                    },
                                    toggleFavFilter = { viewModel.toggleFavFilter() },
                                    platformType = platformType
                                )

                                Box(modifier = Modifier.height(8.dp))

                                if (chosableChampList.isEmpty()) {
                                    Text("Loading Champs or no champs found…")
                                } else {
                                    val distinctChosableChampList by viewModel.distinctChosableChampList.collectAsState(
                                        emptyList()
                                    )
                                    val distinctAndUnfilteredChosableChampList by viewModel.distinctfilteredChosableChampList.collectAsState(
                                        emptyList()
                                    )
                                    val fitTeamMax by viewModel.fitTeamMax.collectAsState(1)
                                    val goodAgainstTeamMax by viewModel.goodAgainstTeamMax.collectAsState(
                                        1
                                    )
                                    val ownScoreMax by viewModel.ownScoreMax.collectAsState(1)
                                    val theirScoreMax by viewModel.theirScoreMax.collectAsState(1)
                                    val choosenMap by viewModel.choosenMap.collectAsState("")
                                    val isStarRatingMode by viewModel.isStarRatingMode.collectAsState()

                                    if (isListMode) {
                                        AvailableChampListComposable(
                                            sortState = sortState,
                                            composeTextColor = composeTextColor,
                                            chosableChampList = chosableChampList,
                                            setSortState = { sortState ->
                                                viewModel.setSortState(
                                                    sortState
                                                )
                                            },
                                            onButtonClick = { listState, coroutineScope ->
                                                viewModel.scrollList(
                                                    listState,
                                                    coroutineScope
                                                )
                                            },
                                            pickChampForTeam = { i, teamSide ->
                                                viewModel.pickChampForTeam(
                                                    i,
                                                    teamSide
                                                )
                                            },
                                            setBansPerTeam = { i, teamSide ->
                                                viewModel.setBansPerTeam(
                                                    i,
                                                    teamSide
                                                )
                                            },
                                            updateChampSearchQuery = { string ->
                                                viewModel.updateChampSearchQuery(
                                                    string
                                                )
                                            },
                                            isStarRatingMode = isStarRatingMode,
                                            ownScoreMax = ownScoreMax,
                                            theirScoreMax = theirScoreMax
                                        )
                                    } else {
                                        if (platformType == PlatformType.ANDROID) {
                                            AvailableChampPortraitComposable(
                                                sortState = sortState,
                                                distinctChosableChampList = distinctChosableChampList,
                                                distinctAndUnfilteredChosableChampList = distinctAndUnfilteredChosableChampList,
                                                fitTeamMax = fitTeamMax,
                                                goodAgainstTeamMax = goodAgainstTeamMax,
                                                ownScoreMax = ownScoreMax,
                                                theirScoreMax = theirScoreMax,
                                                choosenMap = choosenMap,
                                                isStarRatingMode = isStarRatingMode,
                                                setSortState = { sortState ->
                                                    viewModel.setSortState(
                                                        sortState
                                                    )
                                                },
                                                scrollList = { lazyListState, coroutineScope ->
                                                    viewModel.scrollList(
                                                        lazyListState,
                                                        coroutineScope
                                                    )
                                                },
                                                toggleFavoriteStatus = { string ->
                                                    viewModel.toggleFavoriteStatus(
                                                        string
                                                    )
                                                },
                                                pickChampForOwnTeam = { i, teamSide ->
                                                    viewModel.pickChampForTeam(
                                                        i,
                                                        teamSide
                                                    )
                                                },
                                                updateChampSearchQuery = { string ->
                                                    viewModel.updateChampSearchQuery(
                                                        string
                                                    )
                                                },
                                                setBansPerTeam = { i, teamSide ->
                                                    viewModel.setBansPerTeam(
                                                        i,
                                                        teamSide
                                                    )
                                                },
                                                platformType = platformType
                                            )
                                        } else {
                                            AvailableWebChampListComposable(
                                                sortState = sortState,
                                                distinctChosableChampList = distinctChosableChampList,
                                                distinctAndUnfilteredChosableChampList = distinctAndUnfilteredChosableChampList,
                                                fitTeamMax = fitTeamMax,
                                                goodAgainstTeamMax = goodAgainstTeamMax,
                                                ownScoreMax = ownScoreMax,
                                                theirScoreMax = theirScoreMax,
                                                choosenMap = choosenMap,
                                                isStarRatingMode = isStarRatingMode,
                                                setSortState = { sortState ->
                                                    viewModel.setSortState(
                                                        sortState
                                                    )
                                                },
                                                scrollList = { lazyListState, coroutineScope ->
                                                    viewModel.scrollList(
                                                        lazyListState,
                                                        coroutineScope
                                                    )
                                                },
                                                toggleFavoriteStatus = { string ->
                                                    viewModel.toggleFavoriteStatus(
                                                        string
                                                    )
                                                },
                                                pickChampForOwnTeam = { i, teamSide ->
                                                    viewModel.pickChampForTeam(
                                                        i,
                                                        teamSide
                                                    )
                                                },
                                                updateChampSearchQuery = { string ->
                                                    viewModel.updateChampSearchQuery(
                                                        string
                                                    )
                                                },
                                                setBansPerTeam = { i, teamSide ->
                                                    viewModel.setBansPerTeam(
                                                        i,
                                                        teamSide
                                                    )
                                                },
                                                platformType = platformType
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        if (isDisclaymerShown) {
                            Column {
                                Box(modifier = Modifier.height(48.dp))
                                DisclaimerComposable(onClose = { viewModel.toggleDisclaymer() })
                            }
                        }

                        if (isTutorialShown) {
                            Column {
                                Box(modifier = Modifier.height(48.dp))
                                TutorialCarouselComposable(
                                    modifier = Modifier.fillMaxSize(),
                                    onClose = { viewModel.toggleTutorial() })
                            }
                        }

                        if (isLegalNotice) {
                            ImpressumComposable(onClose = {viewModel.toggleLegalNotice()})
                        }
                    }
                }
            } else {
                CookiesBannerComposable(onClose = { viewModel.toggleCookieBanner() })
            }
        }
    }
}
