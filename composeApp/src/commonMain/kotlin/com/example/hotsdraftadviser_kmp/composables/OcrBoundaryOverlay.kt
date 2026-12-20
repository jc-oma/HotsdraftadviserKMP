package com.example.hotsdraftadviser_kmp.composables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun OcrBoundaryOverlay(
    modifier: Modifier = Modifier,
    isVisible: Boolean = true
) {
    if (!isVisible) return

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val greenColor = Color(0xFF10B981) // Green border color
            val greenFill = Color(0x2210B981)  // Light green fill
            val cyanColor = Color(0xFF38BDF8)   // Cyan border for map
            val cyanFill = Color(0x2238BDF8)    // Light cyan fill
            val strokeWidth = 1.5.dp.toPx()

            val mapBoundaryY = h * 0.1f
            val pick1Y = h * 0.25f
            val pick2Y = h * 0.415f
            val pick3Y = h * 0.572f
            val pick4Y = h * 0.73f
            val centerX = w * 0.5f

            // 1. Draw Map Region (Top 10%)
            drawRect(
                color = cyanFill,
                topLeft = Offset(0f, 0f),
                size = Size(w, mapBoundaryY)
            )
            drawRect(
                color = cyanColor,
                topLeft = Offset(0f, 0f),
                size = Size(w, mapBoundaryY),
                style = Stroke(width = strokeWidth)
            )

            // 2. Draw Center Dividing Line
            drawLine(
                color = greenColor,
                start = Offset(centerX, mapBoundaryY),
                end = Offset(centerX, h),
                strokeWidth = strokeWidth
            )

            val yBounds = listOf(mapBoundaryY, pick1Y, pick2Y, pick3Y, pick4Y, h)

            // 3. Draw 5 Pick Rectangles for Left (Own) and Right (Their)
            for (i in 0 until 5) {
                val topY = yBounds[i]
                val bottomY = yBounds[i + 1]
                val boxHeight = bottomY - topY

                // Left Box (Own Team)
                drawRect(
                    color = greenFill,
                    topLeft = Offset(0f, topY),
                    size = Size(centerX, boxHeight)
                )
                drawRect(
                    color = greenColor,
                    topLeft = Offset(0f, topY),
                    size = Size(centerX, boxHeight),
                    style = Stroke(width = strokeWidth)
                )

                // Right Box (Their Team)
                drawRect(
                    color = greenFill,
                    topLeft = Offset(centerX, topY),
                    size = Size(centerX, boxHeight)
                )
                drawRect(
                    color = greenColor,
                    topLeft = Offset(centerX, topY),
                    size = Size(centerX, boxHeight),
                    style = Stroke(width = strokeWidth)
                )
            }
        }
    }
}
