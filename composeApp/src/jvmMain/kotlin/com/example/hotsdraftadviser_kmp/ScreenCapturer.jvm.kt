package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import java.awt.GraphicsEnvironment
import java.awt.Robot

actual object ScreenCapturer {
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
}
