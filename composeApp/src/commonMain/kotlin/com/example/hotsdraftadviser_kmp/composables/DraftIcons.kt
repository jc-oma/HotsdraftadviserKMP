package com.example.hotsdraftadviser_kmp.composables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun CameraIcon(
    tint: Color = Color.White,
    size: Dp = 14.dp
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = size.toPx()
        val h = size.toPx()

        // Camera top notch
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.35f, h * 0.1f),
            size = Size(w * 0.3f, h * 0.2f),
            cornerRadius = CornerRadius(2f, 2f)
        )

        // Camera body
        drawRoundRect(
            color = tint,
            topLeft = Offset(0f, h * 0.25f),
            size = Size(w, h * 0.7f),
            cornerRadius = CornerRadius(4f, 4f),
            style = Stroke(width = 2.dp.toPx())
        )

        // Lens circle
        drawCircle(
            color = tint,
            radius = w * 0.2f,
            center = Offset(w * 0.5f, h * 0.6f),
            style = Stroke(width = 2.dp.toPx())
        )
    }
}

@Composable
fun SpeakerMuteIcon(
    tint: Color = Color.White,
    size: Dp = 12.dp
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = size.toPx()
        val h = size.toPx()

        // Speaker body
        val path = Path().apply {
            moveTo(w * 0.1f, h * 0.35f)
            lineTo(w * 0.35f, h * 0.35f)
            lineTo(w * 0.65f, h * 0.15f)
            lineTo(w * 0.65f, h * 0.85f)
            lineTo(w * 0.35f, h * 0.65f)
            lineTo(w * 0.1f, h * 0.65f)
            close()
        }
        drawPath(path = path, color = tint)

        // Mute X line 1
        drawLine(
            color = tint,
            start = Offset(w * 0.75f, h * 0.35f),
            end = Offset(w * 0.95f, h * 0.65f),
            strokeWidth = 1.5.dp.toPx()
        )
        // Mute X line 2
        drawLine(
            color = tint,
            start = Offset(w * 0.95f, h * 0.35f),
            end = Offset(w * 0.75f, h * 0.65f),
            strokeWidth = 1.5.dp.toPx()
        )
    }
}

@Composable
fun ExpandFrameIcon(
    tint: Color = Color.White,
    size: Dp = 12.dp
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = size.toPx()
        val h = size.toPx()
        val len = w * 0.3f
        val stroke = 1.5.dp.toPx()

        // Top-left corner
        drawLine(color = tint, start = Offset(0f, 0f), end = Offset(len, 0f), strokeWidth = stroke)
        drawLine(color = tint, start = Offset(0f, 0f), end = Offset(0f, len), strokeWidth = stroke)

        // Top-right corner
        drawLine(color = tint, start = Offset(w - len, 0f), end = Offset(w, 0f), strokeWidth = stroke)
        drawLine(color = tint, start = Offset(w, 0f), end = Offset(w, len), strokeWidth = stroke)

        // Bottom-left corner
        drawLine(color = tint, start = Offset(0f, h - len), end = Offset(0f, h), strokeWidth = stroke)
        drawLine(color = tint, start = Offset(0f, h), end = Offset(len, h), strokeWidth = stroke)

        // Bottom-right corner
        drawLine(color = tint, start = Offset(w - len, h), end = Offset(w, h), strokeWidth = stroke)
        drawLine(color = tint, start = Offset(w, h - len), end = Offset(w, h), strokeWidth = stroke)
    }
}
