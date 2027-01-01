package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult

expect object OcrEngine {
    suspend fun recognizeText(bitmap: ImageBitmap?): OcrResult
    fun setContrast(contrast: Float)
    fun setBrightness(brightness: Float)
    fun setThreshold(threshold: Float)
    fun setScale(scale: Float)
}
