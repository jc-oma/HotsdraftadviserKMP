package com.example.hotsdraftadviser_kmp.dataclasses

data class RecognizedTextBlock(
    val text: String,
    val boundingBoxLeft: Float,
    val boundingBoxTop: Float,
    val boundingBoxRight: Float,
    val boundingBoxBottom: Float
) {
    val centerX: Float get() = (boundingBoxLeft + boundingBoxRight) / 2f
    val centerY: Float get() = (boundingBoxTop + boundingBoxBottom) / 2f
}

data class OcrResult(
    val mapTexts: List<String> = emptyList(),
    val ownTeamPickTexts: List<List<String>> = List(5) { emptyList() },
    val theirTeamPickTexts: List<List<String>> = List(5) { emptyList() }
) {
    val isEmpty: Boolean get() = mapTexts.isEmpty() && ownTeamPickTexts.all { it.isEmpty() } && theirTeamPickTexts.all { it.isEmpty() }
}
