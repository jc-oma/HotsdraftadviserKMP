package com.example.hotsdraftadviser_kmp.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult
import kotlin.math.roundToInt

@Composable
fun OcrResultsCard(
    ocrResult: OcrResult,
    modifier: Modifier = Modifier,
    contrast: Float = 1.4f,
    onContrastChange: (Float) -> Unit = {},
    brightness: Float = 0f,
    onBrightnessChange: (Float) -> Unit = {},
    threshold: Float = 0f,
    onThresholdChange: (Float) -> Unit = {},
    scale: Float = 1.0f,
    onScaleChange: (Float) -> Unit = {}
) {
    var localContrast by remember(contrast) { mutableStateOf(contrast) }
    var localBrightness by remember(brightness) { mutableStateOf(brightness) }
    var localThreshold by remember(threshold) { mutableStateOf(threshold) }
    var localScale by remember(scale) { mutableStateOf(scale) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF131B2A))
            .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF10B981), shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "OCR Image Processing & Recognition",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 1. Contrast Slider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Kontrast: ${((localContrast * 10f).roundToInt() / 10f)}",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Slider(
                    value = localContrast,
                    onValueChange = { newValue ->
                        localContrast = newValue
                        onContrastChange(newValue)
                    },
                    valueRange = 0.5f..3.0f,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF38BDF8),
                        activeTrackColor = Color(0xFF38BDF8),
                        inactiveTrackColor = Color(0xFF1E293B)
                    )
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 2. Brightness Slider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Helligkeit: ${localBrightness.roundToInt()}",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Slider(
                    value = localBrightness,
                    onValueChange = { newValue ->
                        localBrightness = newValue
                        onBrightnessChange(newValue)
                    },
                    valueRange = -100f..100f,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF38BDF8),
                        activeTrackColor = Color(0xFF38BDF8),
                        inactiveTrackColor = Color(0xFF1E293B)
                    )
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 3. Threshold Slider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Schwelle: ${if (localThreshold <= 0f) "Aus" else localThreshold.roundToInt().toString()}",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Slider(
                    value = localThreshold,
                    onValueChange = { newValue ->
                        localThreshold = newValue
                        onThresholdChange(newValue)
                    },
                    valueRange = 0f..255f,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF38BDF8),
                        activeTrackColor = Color(0xFF38BDF8),
                        inactiveTrackColor = Color(0xFF1E293B)
                    )
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 4. Scale Slider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Skalierung: ${((localScale * 10f).roundToInt() / 10f)}x",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(100.dp)
                )
                Slider(
                    value = localScale,
                    onValueChange = { newValue ->
                        localScale = newValue
                        onScaleChange(newValue)
                    },
                    valueRange = 1.0f..3.0f,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF38BDF8),
                        activeTrackColor = Color(0xFF38BDF8),
                        inactiveTrackColor = Color(0xFF1E293B)
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Detected Map
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Karte: ",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (ocrResult.mapTexts.isNotEmpty()) ocrResult.mapTexts.joinToString(" ") else "Keine erkannt",
                    color = Color(0xFF38BDF8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Two Columns for Own Team vs Their Team Picks
            Row(modifier = Modifier.fillMaxWidth()) {
                // Own Team Column
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "OWN TEAM PICKS",
                        color = Color(0xFF60A5FA),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    ocrResult.ownTeamPickTexts.forEachIndexed { i, texts ->
                        Text(
                            text = "Pick ${i + 1}: ${if (texts.isNotEmpty()) texts.joinToString(" ") else "-"}",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Their Team Column
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "THEIR TEAM PICKS",
                        color = Color(0xFFF87171),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    ocrResult.theirTeamPickTexts.forEachIndexed { i, texts ->
                        Text(
                            text = "Pick ${i + 1}: ${if (texts.isNotEmpty()) texts.joinToString(" ") else "-"}",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}
