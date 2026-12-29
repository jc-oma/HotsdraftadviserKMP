@file:OptIn(ExperimentalWasmJsInterop::class)

package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult
import com.example.hotsdraftadviser_kmp.dataclasses.RecognizedTextBlock
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.coroutines.resume
import kotlin.js.ExperimentalWasmJsInterop

@JsFun("""
(onSuccess, onError) => {
    const dataUrl = window._lastCapturedDataUrl;
    if (!dataUrl) {
        onSuccess("[]");
        return;
    }
    if (!window._hotsRunOcr) {
        onError("_hotsRunOcr not available");
        return;
    }
    window._hotsRunOcr(dataUrl)
        .then(blocks => {
            onSuccess(JSON.stringify(blocks));
        })
        .catch(err => {
            onError(err.toString());
        });
}
""")
private external fun jsRunOcr(
    onSuccess: (String) -> Unit,
    onError: (String) -> Unit
)

@Serializable
private data class RecognizedBlockDto(
    val text: String = "",
    val left: Float = 0f,
    val top: Float = 0f,
    val right: Float = 0f,
    val bottom: Float = 0f
)

actual object OcrEngine {
    private val json = Json { ignoreUnknownKeys = true }

    actual suspend fun recognizeText(bitmap: ImageBitmap?): OcrResult {
        if (bitmap == null) return OcrResult()
        val width = bitmap.width.toFloat()
        val height = bitmap.height.toFloat()

        val jsonStr = suspendCancellableCoroutine<String> { cont ->
            jsRunOcr(
                onSuccess = { str -> if (cont.isActive) cont.resume(str) },
                onError = { err ->
                    println("WASM OCR error: $err")
                    if (cont.isActive) cont.resume("[]")
                }
            )
        }

        val blocks = try {
            val dtos = json.decodeFromString<List<RecognizedBlockDto>>(jsonStr)
            dtos.map { RecognizedTextBlock(it.text, it.left, it.top, it.right, it.bottom) }
        } catch (_: Throwable) {
            emptyList()
        }

        return OcrProcessor.processTextBlocks(blocks, width, height)
    }
}
