package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult

actual object OcrEngine {
    actual suspend fun recognizeText(bitmap: ImageBitmap?): OcrResult {
        if (bitmap == null) return OcrResult()
        return OcrProcessor.processTextBlocks(emptyList(), bitmap.width.toFloat(), bitmap.height.toFloat())
    }
}
