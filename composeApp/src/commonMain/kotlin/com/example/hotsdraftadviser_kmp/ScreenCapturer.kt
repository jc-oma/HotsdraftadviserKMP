package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap

expect object ScreenCapturer {
    suspend fun captureScreen(): ImageBitmap?
}
