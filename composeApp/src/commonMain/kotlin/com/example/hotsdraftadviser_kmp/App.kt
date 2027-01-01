package com.example.hotsdraftadviser_kmp

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.hotsdraftadviser_kmp.composables.CameraIcon
import com.example.hotsdraftadviser_kmp.composables.ExpandFrameIcon
import com.example.hotsdraftadviser_kmp.composables.GooglePlayLinkImage
import com.example.hotsdraftadviser_kmp.composables.ImpressumComposable
import com.example.hotsdraftadviser_kmp.composables.OcrBoundaryOverlay
import com.example.hotsdraftadviser_kmp.composables.OcrResultsCard
import com.example.hotsdraftadviser_kmp.composables.SpeakerMuteIcon
import com.example.hotsdraftadviser_kmp.composables.cookiesBanner.CookiesBannerComposable
import com.example.hotsdraftadviser_kmp.composables.getColorByHexString
import com.example.hotsdraftadviser_kmp.composables.getColorByHexStringForET
import com.example.hotsdraftadviser_kmp.composables.menus.DisclaimerComposable
import com.example.hotsdraftadviser_kmp.composables.menus.FloatingActionButtonMainActivity
import com.example.hotsdraftadviser_kmp.composables.menus.tutorial.TutorialCarouselComposable
import com.example.hotsdraftadviser_kmp.composables.searchbar.MapSearchBar
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesAiTacticalPicksSection
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesAlternativeOptionItem
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesBansSummaryBar
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesMapCard
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesSearchAndFilterRowForChampsSmall
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesStatsSummaryBar
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesTeamSelectionRow
import com.example.hotsdraftadviser_kmp.composables.stitches.StitchesTopRecommendationCard
import com.example.hotsdraftadviser_kmp.composables.stitches.rememberDraftStats
import com.example.hotsdraftadviser_kmp.enums.PlatformType
import com.example.hotsdraftadviser_kmp.enums.SortState
import com.example.hotsdraftadviser_kmp.enums.TeamSide
import com.example.hotsdraftadviser_kmp.ui.theme.PrimaryCyan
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
    val chosableChampList by viewModel.distinctChosableChampList.collectAsState(emptyList())
    val sortState by viewModel.sortState.collectAsState(SortState.OWNPOINTS)
    val searchQueryMaps by viewModel.filterMapsString.collectAsState()
    val searchQueryOwnTChamps by viewModel.filterOwnChampString.collectAsState()
    val roleFilter by viewModel.roleFilter.collectAsState()
    val ownPickScore by viewModel.ownPickScore.collectAsState()
    val theirPickScore by viewModel.theirPickScore.collectAsState()
    val capturedScreen by viewModel.capturedScreen.collectAsState()
    val isLiveCaptureActive by viewModel.isLiveCaptureActive.collectAsState()
    val ocrResult by viewModel.ocrResult.collectAsState()
    val ocrContrast by viewModel.ocrContrast.collectAsState()
    val ocrBrightness by viewModel.ocrBrightness.collectAsState()
    val ocrThreshold by viewModel.ocrThreshold.collectAsState()
    val ocrScale by viewModel.ocrScale.collectAsState()

    val targetUIStateByChoosenMap by viewModel.targetState.collectAsState()

    val theirPickedChamps by viewModel.pickedTheirTeamChamps.collectAsState()
    val ownPickedChamps by viewModel.pickedOwnTeamChamps.collectAsState()
    val ownBans by viewModel.ownBannedChamps.collectAsState()
    val theirsBans by viewModel.theirsBannedChamps.collectAsState()

    val screenBackgroundColor = "0B0E14"
    val composeScreenBackgroundColor = Color(0xFF0B0E14)

    var targetStateMapName by remember { mutableStateOf<String>("") }
    var isOcrCardExpanded by remember { mutableStateOf(false) }

    val isDisclaymerShown by viewModel.isDisclaymerShown.collectAsState()
    val isTutorialShown by viewModel.isTutorialShown.collectAsState()

    val isCookieBanner by viewModel.isCookieBanner.collectAsState()
    val isLegalNotice by viewModel.isLegalNotice.collectAsState()

    val platformType = remember { getPlatformType() }
    val modifier = Modifier

    if (platformType == PlatformType.WEB) {
        val webPadding = 40.dp
        modifier.padding(start = webPadding, end = webPadding)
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
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                painter = painterResource(resource = Res.drawable.app_Background),
                contentDescription = "background"
            )
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomStart) {
                Column {
                    GooglePlayLinkImage()
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable { viewModel.toggleLegalNotice() },
                        text = "legal notice",
                        textDecoration = TextDecoration.Underline,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable { viewModel.toggleLegalNotice() },
                        text = "privacy policy",
                        textDecoration = TextDecoration.Underline,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Text(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable { viewModel.toggleLegalNotice() },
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
                                // Screen 1: Map Selection View with Live OCR (matching Screenshot)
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
                                                color = PrimaryCyan,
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

                                    // Main Two-Column Layout for Map Selection with Live OCR
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 24.dp, vertical = 8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                                    ) {
                                        // Left Column: Live Stream Video Box + Status Bar Card + Collapsible OCR Results
                                        Column(
                                            modifier = Modifier
                                                .width(340.dp)
                                                .fillMaxHeight(),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            // Live Stream / Screen Capture Video Box
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .aspectRatio(16f / 9.5f)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Color(0xFF0F172A))
                                                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                                    .clickable { viewModel.captureScreen() }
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
                                                }

                                                // Green OCR Boundary Overlay
                                                OcrBoundaryOverlay(modifier = Modifier.fillMaxSize())

                                                // Center Floating Buttons: Live-OCR & Einzelbild
                                                Row(
                                                    modifier = Modifier
                                                        .align(Alignment.Center)
                                                        .background(Color.Black.copy(alpha = 0.65f), shape = RoundedCornerShape(20.dp))
                                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    if (viewModel.isLiveStreamSupported) {
                                                        Row(
                                                            modifier = Modifier
                                                                .clip(RoundedCornerShape(12.dp))
                                                                .background(if (isLiveCaptureActive) Color(0xFFEF4444) else Color(0xFF1E293B))
                                                                .clickable { viewModel.toggleLiveCapture() }
                                                                .padding(horizontal = 10.dp, vertical = 6.dp),
                                                            verticalAlignment = Alignment.CenterVertically
                                                        ) {
                                                            Box(
                                                                modifier = Modifier
                                                                    .size(8.dp)
                                                                    .background(if (isLiveCaptureActive) Color.White else Color(0xFF10B981), CircleShape)
                                                            )
                                                            Spacer(modifier = Modifier.width(6.dp))
                                                            Text(
                                                                text = if (isLiveCaptureActive) "Live Stopp" else "Live-OCR",
                                                                color = Color.White,
                                                                fontSize = 11.sp,
                                                                fontWeight = FontWeight.Bold
                                                            )
                                                        }
                                                    }

                                                    Row(
                                                        modifier = Modifier
                                                            .clip(RoundedCornerShape(12.dp))
                                                            .background(Color(0xFF1E293B))
                                                            .clickable { viewModel.captureScreen() }
                                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        CameraIcon(tint = Color.White, size = 12.dp)
                                                        Spacer(modifier = Modifier.width(6.dp))
                                                        Text(
                                                            text = if (capturedScreen != null && !isLiveCaptureActive) "Erneut erfassen" else "Einzelbild",
                                                            color = Color.White,
                                                            fontSize = 11.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }

                                                // Bottom Overlay Controls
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

                                            // Status Bar Card (matching Screenshot)
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Color(0xFF131B2A))
                                                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                                    .padding(horizontal = 14.dp, vertical = 14.dp)
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    val (statusDotColor, statusText) = when {
                                                        isLiveCaptureActive -> Color(0xFF00F2FE) to "Live-Stream aktiv • Wähle die aktuelle Karte für den Draft"
                                                        capturedScreen != null -> Color(0xFF00F2FE) to "Bildschirm erfasst • Wähle die aktuelle Karte für den Draft"
                                                        else -> Color(0xFF10B981) to "Bereit • Starte Live-OCR oder erfasse ein Einzelbild"
                                                    }

                                                    Box(
                                                        modifier = Modifier
                                                            .size(10.dp)
                                                            .background(statusDotColor, shape = CircleShape)
                                                    )
                                                    Spacer(modifier = Modifier.width(10.dp))
                                                    Text(
                                                        text = statusText,
                                                        color = Color.White,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                }
                                            }

                                            // Collapsible OCR Recognition Details
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(Color(0xFF141A23))
                                                    .clickable { isOcrCardExpanded = !isOcrCardExpanded }
                                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = "OCR Erkennung Details",
                                                    color = Color.Gray,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Icon(
                                                    imageVector = if (isOcrCardExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                                    contentDescription = "Toggle OCR",
                                                    tint = Color.Gray,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                            }

                                            AnimatedVisibility(visible = isOcrCardExpanded) {
                                                OcrResultsCard(
                                                    ocrResult = ocrResult,
                                                    contrast = ocrContrast,
                                                    onContrastChange = { viewModel.updateOcrContrast(it) },
                                                    brightness = ocrBrightness,
                                                    onBrightnessChange = { viewModel.updateOcrBrightness(it) },
                                                    threshold = ocrThreshold,
                                                    onThresholdChange = { viewModel.updateOcrThreshold(it) },
                                                    scale = ocrScale,
                                                    onScaleChange = { viewModel.updateOcrScale(it) }
                                                )
                                            }
                                        }

                                        // Right Column: Map Search Bar & Map Grid (Fixed 2 Columns matching Screenshot)
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .fillMaxHeight()
                                        ) {
                                            MapSearchBar(
                                                searchQuery = searchQueryMaps,
                                                updateMapsSearchQuery = { viewModel.updateMapsSearchQuery(it) },
                                                label = "Nach Karte suchen..."
                                            )

                                            Spacer(modifier = Modifier.height(16.dp))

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
                                                                        color = if (isSelected) PrimaryCyan else Color(0xFF1E293B),
                                                                        shape = mapShape
                                                                    )
                                                                    .clip(mapShape)
                                                                    .clickable {
                                                                        viewModel.setChosenMapByName(map)
                                                                        targetStateMapName = map
                                                                    },
                                                                contentAlignment = Alignment.Center
                                                            ) {
                                                                Image(
                                                                    modifier = Modifier.fillMaxSize(),
                                                                    contentScale = ContentScale.Crop,
                                                                    painter = painterResource(
                                                                        resource = Utilitys.mapMapNameToDrawable(map)!!
                                                                    ),
                                                                    contentDescription = map
                                                                )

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
                                // Screen 2: Stitches Drafting Assistant Widescreen UI (matching Screenshot)
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 24.dp, vertical = 12.dp)
                                ) {
                                    // Header Bar
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "Draft-Assistent",
                                            color = PrimaryCyan,
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            IconButton(
                                                onClick = { viewModel.toggleTutorial() },
                                                modifier = Modifier
                                                    .size(38.dp)
                                                    .background(Color(0xFF141A23), shape = RoundedCornerShape(10.dp))
                                                    .border(1.dp, Color(0xFF1E2633), shape = RoundedCornerShape(10.dp))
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
                                                    .size(38.dp)
                                                    .background(Color(0xFF141A23), shape = RoundedCornerShape(10.dp))
                                                    .border(1.dp, Color(0xFF1E2633), shape = RoundedCornerShape(10.dp))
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

                                    Spacer(modifier = Modifier.height(12.dp))

                                    // Main Widescreen Two-Column Layout (Matching Screenshot Ratios 0.42f : 0.58f)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .weight(1f),
                                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                                    ) {
                                        // Left Column: Map Card, Live OCR Video Box, Teams, Bans, Stats (42% width)
                                        Column(
                                            modifier = Modifier
                                                .weight(0.42f)
                                                .fillMaxHeight()
                                                .verticalScroll(rememberScrollState()),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            // Map Card
                                            StitchesMapCard(
                                                mapName = choosenMap,
                                                onMapClick = { viewModel.clearChoosenMap() }
                                            )

                                            // Live Stream / Screen Capture Video Box
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .aspectRatio(16f / 9.5f)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Color(0xFF0F172A))
                                                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                                                    .clickable { viewModel.captureScreen() }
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
                                                }

                                                // Green OCR Boundary Overlay
                                                OcrBoundaryOverlay(modifier = Modifier.fillMaxSize())

                                                // Center Floating Buttons: Live-OCR & Einzelbild
                                                Row(
                                                    modifier = Modifier
                                                        .align(Alignment.Center)
                                                        .background(Color.Black.copy(alpha = 0.65f), shape = RoundedCornerShape(20.dp))
                                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    if (viewModel.isLiveStreamSupported) {
                                                        Row(
                                                            modifier = Modifier
                                                                .clip(RoundedCornerShape(12.dp))
                                                                .background(if (isLiveCaptureActive) Color(0xFFEF4444) else Color(0xFF1E293B))
                                                                .clickable { viewModel.toggleLiveCapture() }
                                                                .padding(horizontal = 10.dp, vertical = 6.dp),
                                                            verticalAlignment = Alignment.CenterVertically
                                                        ) {
                                                            Box(
                                                                modifier = Modifier
                                                                    .size(8.dp)
                                                                    .background(if (isLiveCaptureActive) Color.White else Color(0xFF10B981), CircleShape)
                                                            )
                                                            Spacer(modifier = Modifier.width(6.dp))
                                                            Text(
                                                                text = if (isLiveCaptureActive) "Live Stopp" else "Live-OCR",
                                                                color = Color.White,
                                                                fontSize = 11.sp,
                                                                fontWeight = FontWeight.Bold
                                                            )
                                                        }
                                                    }

                                                    Row(
                                                        modifier = Modifier
                                                            .clip(RoundedCornerShape(12.dp))
                                                            .background(Color(0xFF1E293B))
                                                            .clickable { viewModel.captureScreen() }
                                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        CameraIcon(tint = Color.White, size = 12.dp)
                                                        Spacer(modifier = Modifier.width(6.dp))
                                                        Text(
                                                            text = if (capturedScreen != null && !isLiveCaptureActive) "Erneut erfassen" else "Einzelbild",
                                                            color = Color.White,
                                                            fontSize = 11.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }

                                                // Bottom Overlay Controls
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

                                            // Collapsible OcrResultsCard (Problem 2 - Option B)
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(Color(0xFF141A23))
                                                    .clickable { isOcrCardExpanded = !isOcrCardExpanded }
                                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = "OCR Erkennung Details",
                                                    color = Color.Gray,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Icon(
                                                    imageVector = if (isOcrCardExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                                    contentDescription = "Toggle OCR",
                                                    tint = Color.Gray,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                            }

                                            AnimatedVisibility(visible = isOcrCardExpanded) {
                                                OcrResultsCard(
                                                    ocrResult = ocrResult,
                                                    contrast = ocrContrast,
                                                    onContrastChange = { viewModel.updateOcrContrast(it) },
                                                    brightness = ocrBrightness,
                                                    onBrightnessChange = { viewModel.updateOcrBrightness(it) },
                                                    threshold = ocrThreshold,
                                                    onThresholdChange = { viewModel.updateOcrThreshold(it) },
                                                    scale = ocrScale,
                                                    onScaleChange = { viewModel.updateOcrScale(it) }
                                                )
                                            }

                                            // Team Picks Selection Row (DEIN TEAM 2/5 & GEGNERTEAM 0/5)
                                            StitchesTeamSelectionRow(
                                                ownTeamPicks = ownPickedChamps,
                                                enemyTeamPicks = theirPickedChamps,
                                                onRemoveOwnPick = { idx -> viewModel.removePick(idx, TeamSide.OWN) },
                                                onRemoveEnemyPick = { idx -> viewModel.removePick(idx, TeamSide.THEIR) }
                                            )

                                            // Bans Summary Bar
                                            StitchesBansSummaryBar(
                                                ownBans = ownBans,
                                                enemyBans = theirsBans,
                                                onRemoveOwnBan = { idx -> viewModel.removeBan(idx, TeamSide.BANNEDOWN) },
                                                onRemoveEnemyBan = { idx -> viewModel.removeBan(idx, TeamSide.BANNEDTHEIR) }
                                            )

                                            // Stats Summary Bar (Synergie, Konter, Vorteil)
                                            val (synergyScore, counterScore, advantageScore) = rememberDraftStats(ownPickedChamps, theirPickedChamps)
                                            val advantageColor = when {
                                                advantageScore.startsWith("+") -> Color(0xFF4CAF50)
                                                advantageScore.startsWith("-") -> Color(0xFFE57373)
                                                else -> Color(0xFFA333FF)
                                            }
                                            StitchesStatsSummaryBar(
                                                synergyText = synergyScore,
                                                counterText = counterScore,
                                                advantageText = advantageScore,
                                                advantageColor = advantageColor
                                            )
                                        }

                                        // Right Column: Filter Chips + Top Recommendation + Alternatives + Floating Tactical Bar (58% width)
                                        Box(
                                            modifier = Modifier
                                                .weight(0.58f)
                                                .fillMaxHeight()
                                        ) {
                                            Column(
                                                modifier = Modifier.fillMaxSize(),
                                                verticalArrangement = Arrangement.spacedBy(10.dp)
                                            ) {
                                                // Role Filter Chips & Search Bar
                                                val favFilter by viewModel.favFilter.collectAsState(false)
                                                StitchesSearchAndFilterRowForChampsSmall(
                                                    searchQueryOwnTChamps = searchQueryOwnTChamps,
                                                    roleFilter = roleFilter,
                                                    favFilter = favFilter,
                                                    setRoleFilter = { role -> viewModel.setRoleFilter(role) },
                                                    updateChampSearchQuery = { query -> viewModel.updateChampSearchQuery(query) },
                                                    toggleFavFilter = { viewModel.toggleFavFilter() }
                                                )

                                                val topPick = chosableChampList.firstOrNull()
                                                val alternativePicks = chosableChampList.drop(1)

                                                LazyColumn(
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .fillMaxWidth(),
                                                    verticalArrangement = Arrangement.spacedBy(12.dp),
                                                    contentPadding = PaddingValues(bottom = 76.dp)
                                                ) {
                                                    item {
                                                        if (topPick != null) {
                                                            StitchesTopRecommendationCard(
                                                                champ = topPick,
                                                                sortState = sortState,
                                                                ownPicks = ownPickedChamps,
                                                                theirPicks = theirPickedChamps,
                                                                onLockInOwn = {
                                                                    val idx = chosableChampList.indexOfFirst { it.ChampName == topPick.ChampName }
                                                                    if (idx != -1) {
                                                                        if (sortState == SortState.THEIRPOINTS) {
                                                                            viewModel.setBansPerTeam(idx, TeamSide.BANNEDOWN)
                                                                        } else {
                                                                            viewModel.pickChampForTeam(idx, TeamSide.OWN)
                                                                        }
                                                                    }
                                                                },
                                                                onLockInEnemy = {
                                                                    val idx = chosableChampList.indexOfFirst { it.ChampName == topPick.ChampName }
                                                                    if (idx != -1) {
                                                                        if (sortState == SortState.THEIRPOINTS) {
                                                                            viewModel.setBansPerTeam(idx, TeamSide.BANNEDTHEIR)
                                                                        } else {
                                                                            viewModel.pickChampForTeam(idx, TeamSide.THEIR)
                                                                        }
                                                                    }
                                                                },
                                                                onToggleFavorite = {
                                                                    viewModel.toggleFavoriteStatus(topPick.ChampName)
                                                                }
                                                            )
                                                        }
                                                    }

                                                    if (alternativePicks.isNotEmpty()) {
                                                        item {
                                                            Text(
                                                                text = "ALTERNATIVE TAKTISCHE OPTIONEN",
                                                                color = Color.Gray,
                                                                fontSize = 11.sp,
                                                                fontWeight = FontWeight.Bold,
                                                                modifier = Modifier.padding(vertical = 4.dp)
                                                            )
                                                        }
                                                        items(alternativePicks) { champ ->
                                                            StitchesAlternativeOptionItem(
                                                                champ = champ,
                                                                sortState = sortState,
                                                                onSelectOwn = {
                                                                    val idx = chosableChampList.indexOfFirst { it.ChampName == champ.ChampName }
                                                                    if (idx != -1) {
                                                                        if (sortState == SortState.THEIRPOINTS) {
                                                                            viewModel.setBansPerTeam(idx, TeamSide.BANNEDOWN)
                                                                        } else {
                                                                            viewModel.pickChampForTeam(idx, TeamSide.OWN)
                                                                        }
                                                                    }
                                                                },
                                                                onSelectEnemy = {
                                                                    val idx = chosableChampList.indexOfFirst { it.ChampName == champ.ChampName }
                                                                    if (idx != -1) {
                                                                        if (sortState == SortState.THEIRPOINTS) {
                                                                            viewModel.setBansPerTeam(idx, TeamSide.BANNEDTHEIR)
                                                                        } else {
                                                                            viewModel.pickChampForTeam(idx, TeamSide.THEIR)
                                                                        }
                                                                    }
                                                                },
                                                                onToggleFavorite = {
                                                                    viewModel.toggleFavoriteStatus(champ.ChampName)
                                                                }
                                                            )
                                                        }
                                                    }
                                                }
                                            }

                                            // Floating Tactical Segmented Bar at bottom right
                                            Box(
                                                modifier = Modifier
                                                    .align(Alignment.BottomCenter)
                                                    .fillMaxWidth()
                                                    .padding(bottom = 4.dp)
                                            ) {
                                                StitchesAiTacticalPicksSection(
                                                    sortState = sortState,
                                                    setSortState = { viewModel.setSortState(it) }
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
                                ImpressumComposable(onClose = { viewModel.toggleLegalNotice() })
                            }
                        }
                    }
                }
            } else {
                CookiesBannerComposable(onClose = { viewModel.toggleCookieBanner() })
            }
        }
    }
}
