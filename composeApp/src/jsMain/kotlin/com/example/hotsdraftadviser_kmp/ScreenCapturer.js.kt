package com.example.hotsdraftadviser_kmp

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import kotlinx.coroutines.suspendCancellableCoroutine
import org.jetbrains.skia.Image
import kotlin.coroutines.resume

private fun decodeBase64ToBytes(base64Data: String): ByteArray {
    val cleanBase64 = if (base64Data.contains(",")) base64Data.substringAfter(",") else base64Data
    val binaryStr = js("atob(cleanBase64)") as String
    val bytes = ByteArray(binaryStr.length)
    for (i in 0 until binaryStr.length) {
        bytes[i] = binaryStr[i].code.toByte()
    }
    return bytes
}

actual object ScreenCapturer {
    actual val isLiveStreamSupported: Boolean = true

    actual suspend fun captureScreen(): ImageBitmap? {
        val dataUrl = suspendCancellableCoroutine<String?> { cont ->
            try {
                val nav = js("navigator")
                if (nav.mediaDevices && nav.mediaDevices.getDisplayMedia) {
                    nav.mediaDevices.getDisplayMedia(js("({ video: { cursor: 'always' } })"))
                        .then { stream: dynamic ->
                            val video = js("document.createElement('video')")
                            video.autoplay = true
                            video.muted = true
                            video.playsInline = true
                            video.srcObject = stream

                            var captured = false
                            val doCapture: () -> Unit = {
                                if (!captured) {
                                    captured = true
                                    js("setTimeout")({
                                        try {
                                            val rawCanvas = js("document.createElement('canvas')")
                                            rawCanvas.width = video.videoWidth ?: 1280
                                            rawCanvas.height = video.videoHeight ?: 720
                                            val ctx = rawCanvas.getContext("2d")
                                            ctx.drawImage(video, 0, 0, rawCanvas.width, rawCanvas.height)

                                            val tracks = stream.getTracks()
                                            for (i in 0 until tracks.length) {
                                                tracks[i].stop()
                                            }

                                            val windowObj = js("window")
                                            val processedCanvas = if (windowObj._hotsApplyMaskAndEnhance != null) {
                                                js("window._hotsApplyMaskAndEnhance(rawCanvas)")
                                            } else rawCanvas

                                            val url = processedCanvas.toDataURL("image/png") as String
                                            windowObj._lastCapturedDataUrl = url
                                            if (cont.isActive) cont.resume(url)
                                        } catch (_: Throwable) {
                                            if (cont.isActive) cont.resume(null)
                                        }
                                    }, 250)
                                }
                            }

                            video.onloadedmetadata = doCapture
                            video.onloadeddata = doCapture
                            video.play().then(doCapture).catch { doCapture() }
                            js("setTimeout")(doCapture, 1000)
                        }
                        .catch { _: Throwable ->
                            if (cont.isActive) cont.resume(null)
                        }
                } else {
                    if (cont.isActive) cont.resume(null)
                }
            } catch (_: Throwable) {
                if (cont.isActive) cont.resume(null)
            }
        } ?: return null

        return try {
            val bytes = decodeBase64ToBytes(dataUrl)
            Image.makeFromEncoded(bytes).toComposeImageBitmap()
        } catch (e: Throwable) {
            e.printStackTrace()
            null
        }
    }

    actual fun startLiveStream(
        onFrame: (ImageBitmap) -> Unit,
        onStopped: (() -> Unit)?
    ): Boolean {
        try {
            val windowObj = js("window")
            val nav = js("navigator")
            if (!nav.mediaDevices || !nav.mediaDevices.getDisplayMedia) return false

            stopLiveStream()

            nav.mediaDevices.getDisplayMedia(js("({ video: { cursor: 'always' } })"))
                .then { stream: dynamic ->
                    val video = js("document.createElement('video')")
                    video.autoplay = true
                    video.muted = true
                    video.playsInline = true
                    video.srcObject = stream

                    windowObj._hotsLiveStreamVideo = video
                    windowObj._hotsLiveStreamMediaStream = stream
                    windowObj._hotsLiveStreamOnStopped = onStopped

                    val grabFrame: () -> Unit = {
                        try {
                            val vW = video.videoWidth ?: 0
                            val vH = video.videoHeight ?: 0
                            if (vW > 0 && vH > 0) {
                                val rawCanvas = js("document.createElement('canvas')")
                                rawCanvas.width = vW
                                rawCanvas.height = vH
                                val ctx = rawCanvas.getContext("2d")
                                ctx.drawImage(video, 0, 0, vW, vH)

                                val processedCanvas = if (windowObj._hotsApplyMaskAndEnhance != null) {
                                    js("window._hotsApplyMaskAndEnhance(rawCanvas)")
                                } else rawCanvas

                                val url = processedCanvas.toDataURL("image/png") as String
                                windowObj._lastCapturedDataUrl = url
                                val bytes = decodeBase64ToBytes(url)
                                val bitmap = Image.makeFromEncoded(bytes).toComposeImageBitmap()
                                onFrame(bitmap)
                            }
                        } catch (e: Throwable) {
                            e.printStackTrace()
                        }
                    }

                    val tracks = stream.getVideoTracks()
                    if (tracks.length > 0) {
                        tracks[0].onended = {
                            stopLiveStream()
                        }
                    }

                    video.play().then {
                        grabFrame()
                        windowObj._hotsLiveStreamInterval = js("setInterval")(grabFrame, 800)
                    }
                }
                .catch { _: Throwable ->
                    stopLiveStream()
                }
            return true
        } catch (e: Throwable) {
            e.printStackTrace()
            return false
        }
    }

    actual fun stopLiveStream() {
        try {
            val windowObj = js("window")
            if (windowObj._hotsLiveStreamInterval) {
                js("clearInterval")(windowObj._hotsLiveStreamInterval)
                windowObj._hotsLiveStreamInterval = null
            }
            if (windowObj._hotsLiveStreamMediaStream) {
                val tracks = windowObj._hotsLiveStreamMediaStream.getTracks()
                for (i in 0 until tracks.length) {
                    tracks[i].stop()
                }
                windowObj._hotsLiveStreamMediaStream = null
            }
            if (windowObj._hotsLiveStreamVideo) {
                windowObj._hotsLiveStreamVideo.srcObject = null
                windowObj._hotsLiveStreamVideo = null
            }
            val onStopped = windowObj._hotsLiveStreamOnStopped as? (() -> Unit)
            windowObj._hotsLiveStreamOnStopped = null
            onStopped?.invoke()
        } catch (_: Throwable) {}
    }
}
