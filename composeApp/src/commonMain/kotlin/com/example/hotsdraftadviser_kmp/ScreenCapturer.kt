package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap

expect object ScreenCapturer {
    val isLiveStreamSupported: Boolean
    suspend fun captureScreen(): ImageBitmap?
    fun startLiveStream(
        onFrame: (ImageBitmap) -> Unit,
        onStopped: (() -> Unit)? = null
    ): Boolean
    fun stopLiveStream()
}
