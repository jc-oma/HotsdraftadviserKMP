@file:OptIn(ExperimentalWasmJsInterop::class)

package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import kotlinx.coroutines.suspendCancellableCoroutine
import org.jetbrains.skia.Image
import kotlin.coroutines.resume
import kotlin.js.ExperimentalWasmJsInterop

@JsFun("(str) => atob(str)")
private external fun jsAtob(str: String): String

@JsFun("""
(onSuccess, onError) => {
    if (!navigator.mediaDevices || !navigator.mediaDevices.getDisplayMedia) {
        onError("getDisplayMedia not available in this browser context.");
        return;
    }
    navigator.mediaDevices.getDisplayMedia({ video: { cursor: "always" } })
        .then((stream) => {
            const video = document.createElement('video');
            video.autoplay = true;
            video.muted = true;
            video.playsInline = true;
            video.srcObject = stream;

            const capture = () => {
                try {
                    const canvas = document.createElement('canvas');
                    canvas.width = video.videoWidth || 1280;
                    canvas.height = video.videoHeight || 720;
                    const ctx = canvas.getContext('2d');
                    ctx.drawImage(video, 0, 0, canvas.width, canvas.height);
                    
                    stream.getTracks().forEach(track => track.stop());
                    
                    const dataUrl = canvas.toDataURL('image/png');
                    onSuccess(dataUrl);
                } catch (e) {
                    stream.getTracks().forEach(track => track.stop());
                    onError(e.toString());
                }
            };

            let captured = false;
            const doCapture = () => {
                if (captured) return;
                captured = true;
                setTimeout(capture, 250);
            };

            video.onloadedmetadata = doCapture;
            video.onloadeddata = doCapture;
            video.play().then(doCapture).catch(() => {});
            setTimeout(doCapture, 1000);
        })
        .catch((err) => {
            onError(err.toString());
        });
}
""")
private external fun jsCaptureDisplayMedia(
    onSuccess: (String) -> Unit,
    onError: (String) -> Unit
)

actual object ScreenCapturer {
    actual suspend fun captureScreen(): ImageBitmap? {
        val dataUrl = suspendCancellableCoroutine<String?> { cont ->
            jsCaptureDisplayMedia(
                onSuccess = { dataUrl ->
                    if (cont.isActive) cont.resume(dataUrl)
                },
                onError = { err ->
                    println("WASM Screen capture error: $err")
                    if (cont.isActive) cont.resume(null)
                }
            )
        } ?: return null

        return try {
            val cleanBase64 = if (dataUrl.contains(",")) dataUrl.substringAfter(",") else dataUrl
            val binaryStr = jsAtob(cleanBase64)
            val bytes = ByteArray(binaryStr.length)
            for (i in 0 until binaryStr.length) {
                bytes[i] = binaryStr[i].code.toByte()
            }
            Image.makeFromEncoded(bytes).toComposeImageBitmap()
        } catch (e: Throwable) {
            e.printStackTrace()
            null
        }
    }
}
