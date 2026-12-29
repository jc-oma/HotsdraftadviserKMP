package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.awt.GraphicsEnvironment
import java.awt.Robot

actual object ScreenCapturer {
    private var liveStreamJob: Job? = null

    actual val isLiveStreamSupported: Boolean = true

    actual suspend fun captureScreen(): ImageBitmap? {
        return try {
            val ge = GraphicsEnvironment.getLocalGraphicsEnvironment()
            val screenDevices = ge.screenDevices
            if (screenDevices.isNotEmpty()) {
                val robot = Robot(screenDevices[0])
                val bounds = screenDevices[0].defaultConfiguration.bounds
                val bufferedImage = robot.createScreenCapture(bounds)
                bufferedImage.toComposeImageBitmap()
            } else null
        } catch (e: Throwable) {
            e.printStackTrace()
            null
        }
    }

    actual fun startLiveStream(
        onFrame: (ImageBitmap) -> Unit,
        onStopped: (() -> Unit)?
    ): Boolean {
        stopLiveStream()
        liveStreamJob = CoroutineScope(Dispatchers.Default).launch {
            while (isActive) {
                val bitmap = captureScreen()
                if (bitmap != null) {
                    onFrame(bitmap)
                }
                delay(800)
            }
        }
        return true
    }

    actual fun stopLiveStream() {
        liveStreamJob?.cancel()
        liveStreamJob = null
    }
}
