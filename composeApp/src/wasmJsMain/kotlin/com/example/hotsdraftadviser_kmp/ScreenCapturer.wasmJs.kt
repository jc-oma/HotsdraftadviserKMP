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
                    const rawCanvas = document.createElement('canvas');
                    rawCanvas.width = video.videoWidth || 1280;
                    rawCanvas.height = video.videoHeight || 720;
                    const ctx = rawCanvas.getContext('2d');
                    ctx.drawImage(video, 0, 0, rawCanvas.width, rawCanvas.height);
                    
                    stream.getTracks().forEach(track => track.stop());
                    
                    const processedCanvas = window._hotsApplyMaskAndEnhance ? window._hotsApplyMaskAndEnhance(rawCanvas) : rawCanvas;
                    const dataUrl = processedCanvas.toDataURL('image/png');
                    window._lastCapturedDataUrl = dataUrl;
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

@JsFun("""
(onFrame, onStopped, onError) => {
    if (!navigator.mediaDevices || !navigator.mediaDevices.getDisplayMedia) {
        onError("getDisplayMedia not available in this browser context.");
        return;
    }
    if (window._hotsLiveStreamInterval) {
        clearInterval(window._hotsLiveStreamInterval);
        window._hotsLiveStreamInterval = null;
    }
    if (window._hotsLiveStreamMediaStream) {
        try { window._hotsLiveStreamMediaStream.getTracks().forEach(t => t.stop()); } catch(e){}
    }

    navigator.mediaDevices.getDisplayMedia({ video: { cursor: "always" } })
        .then((stream) => {
            const video = document.createElement('video');
            video.autoplay = true;
            video.muted = true;
            video.playsInline = true;
            video.srcObject = stream;

            window._hotsLiveStreamVideo = video;
            window._hotsLiveStreamMediaStream = stream;
            window._hotsLiveStreamOnStopped = onStopped;

            const grabFrame = () => {
                if (!video.videoWidth || !video.videoHeight) return;
                try {
                    const rawCanvas = document.createElement('canvas');
                    rawCanvas.width = video.videoWidth;
                    rawCanvas.height = video.videoHeight;
                    const ctx = rawCanvas.getContext('2d');
                    ctx.drawImage(video, 0, 0, rawCanvas.width, rawCanvas.height);
                    
                    const processedCanvas = window._hotsApplyMaskAndEnhance ? window._hotsApplyMaskAndEnhance(rawCanvas) : rawCanvas;
                    const dataUrl = processedCanvas.toDataURL('image/png');
                    window._lastCapturedDataUrl = dataUrl;
                    onFrame(dataUrl);
                } catch (e) {
                    console.error("Live frame capture error", e);
                }
            };

            const track = stream.getVideoTracks()[0];
            if (track) {
                track.onended = () => {
                    if (window._hotsLiveStreamInterval) {
                        clearInterval(window._hotsLiveStreamInterval);
                        window._hotsLiveStreamInterval = null;
                    }
                    if (window._hotsLiveStreamOnStopped) {
                        window._hotsLiveStreamOnStopped();
                        window._hotsLiveStreamOnStopped = null;
                    }
                };
            }

            video.play().then(() => {
                grabFrame();
                window._hotsLiveStreamInterval = setInterval(grabFrame, 800);
            }).catch((err) => {
                if (window._hotsLiveStreamOnStopped) {
                    window._hotsLiveStreamOnStopped();
                    window._hotsLiveStreamOnStopped = null;
                }
                onError(err.toString());
            });
        })
        .catch((err) => {
            if (window._hotsLiveStreamOnStopped) {
                window._hotsLiveStreamOnStopped();
                window._hotsLiveStreamOnStopped = null;
            }
            onError(err.toString());
        });
}
""")
private external fun jsStartLiveDisplayMedia(
    onFrame: (String) -> Unit,
    onStopped: () -> Unit,
    onError: (String) -> Unit
)

@JsFun("""
() => {
    if (window._hotsLiveStreamInterval) {
        clearInterval(window._hotsLiveStreamInterval);
        window._hotsLiveStreamInterval = null;
    }
    if (window._hotsLiveStreamMediaStream) {
        try { window._hotsLiveStreamMediaStream.getTracks().forEach(track => track.stop()); } catch(e){}
        window._hotsLiveStreamMediaStream = null;
    }
    if (window._hotsLiveStreamVideo) {
        window._hotsLiveStreamVideo.srcObject = null;
        window._hotsLiveStreamVideo = null;
    }
    if (window._hotsLiveStreamOnStopped) {
        window._hotsLiveStreamOnStopped();
        window._hotsLiveStreamOnStopped = null;
    }
}
""")
private external fun jsStopLiveDisplayMedia()

actual object ScreenCapturer {
    actual val isLiveStreamSupported: Boolean = true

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

        return decodeDataUrlToBitmap(dataUrl)
    }

    actual fun startLiveStream(
        onFrame: (ImageBitmap) -> Unit,
        onStopped: (() -> Unit)?
    ): Boolean {
        try {
            jsStartLiveDisplayMedia(
                onFrame = { dataUrl ->
                    val bitmap = decodeDataUrlToBitmap(dataUrl)
                    if (bitmap != null) {
                        onFrame(bitmap)
                    }
                },
                onStopped = {
                    onStopped?.invoke()
                },
                onError = { err ->
                    println("WASM Live capture error: $err")
                    onStopped?.invoke()
                }
            )
            return true
        } catch (e: Throwable) {
            e.printStackTrace()
            onStopped?.invoke()
            return false
        }
    }

    actual fun stopLiveStream() {
        try {
            jsStopLiveDisplayMedia()
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    private fun decodeDataUrlToBitmap(dataUrl: String): ImageBitmap? {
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
