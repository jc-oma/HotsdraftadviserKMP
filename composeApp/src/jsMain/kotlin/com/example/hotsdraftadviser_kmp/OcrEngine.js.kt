package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult
import com.example.hotsdraftadviser_kmp.dataclasses.RecognizedTextBlock
import kotlinx.coroutines.await
import kotlin.js.Promise

actual object OcrEngine {
    actual suspend fun recognizeText(bitmap: ImageBitmap?): OcrResult {
        if (bitmap == null) return OcrResult()
        val width = bitmap.width.toFloat()
        val height = bitmap.height.toFloat()

        return try {
            val windowObj = js("window")
            val dataUrl = windowObj._lastCapturedDataUrl as? String
            if (dataUrl.isNullOrEmpty() || windowObj._hotsRunOcr == null) {
                return OcrProcessor.processTextBlocks(emptyList(), width, height)
            }
            val promise = js("window._hotsRunOcr(dataUrl)") as Promise<dynamic>
            val rawBlocks = promise.await() as Array<dynamic>
            val blocks = mutableListOf<RecognizedTextBlock>()
            val len = js("rawBlocks.length") as Int
            for (i in 0 until len) {
                val item = rawBlocks[i]
                val text = item.text as? String ?: ""
                val left = (item.left as? Number)?.toFloat() ?: 0f
                val top = (item.top as? Number)?.toFloat() ?: 0f
                val right = (item.right as? Number)?.toFloat() ?: 0f
                val bottom = (item.bottom as? Number)?.toFloat() ?: 0f
                if (text.isNotEmpty()) {
                    blocks.add(RecognizedTextBlock(text, left, top, right, bottom))
                }
            }
            OcrProcessor.processTextBlocks(blocks, width, height)
        } catch (e: Throwable) {
            e.printStackTrace()
            OcrProcessor.processTextBlocks(emptyList(), width, height)
        }
    }

    actual fun setContrast(contrast: Float) {
        try {
            val windowObj = js("window")
            windowObj._hotsOcrContrast = contrast
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    actual fun setBrightness(brightness: Float) {
        try {
            val windowObj = js("window")
            windowObj._hotsOcrBrightness = brightness
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    actual fun setThreshold(threshold: Float) {
        try {
            val windowObj = js("window")
            windowObj._hotsOcrThreshold = threshold
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    actual fun setScale(scale: Float) {
        try {
            val windowObj = js("window")
            windowObj._hotsOcrScale = scale
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }
}
