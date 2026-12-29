package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap

actual object ScreenCapturer {
    actual val isLiveStreamSupported: Boolean = false

    actual suspend fun captureScreen(): ImageBitmap? {
        return null
    }

    actual fun startLiveStream(
        onFrame: (ImageBitmap) -> Unit,
        onStopped: (() -> Unit)?
    ): Boolean {
        return false
    }

    actual fun stopLiveStream() {}
}
