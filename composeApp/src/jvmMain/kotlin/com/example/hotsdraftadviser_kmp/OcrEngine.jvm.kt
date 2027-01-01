package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult

actual object OcrEngine {
    actual suspend fun recognizeText(bitmap: ImageBitmap?): OcrResult {
        if (bitmap == null) return OcrResult()
        val width = bitmap.width.toFloat()
        val height = bitmap.height.toFloat()
        // Process bounding boxes according to the exact boundary logic
        return OcrProcessor.processTextBlocks(emptyList(), width, height)
    }

    actual fun setContrast(contrast: Float) {
        // no-op
    }

    actual fun setBrightness(brightness: Float) {
        // no-op
    }

    actual fun setThreshold(threshold: Float) {
        // no-op
    }

    actual fun setScale(scale: Float) {
        // no-op
    }
}
