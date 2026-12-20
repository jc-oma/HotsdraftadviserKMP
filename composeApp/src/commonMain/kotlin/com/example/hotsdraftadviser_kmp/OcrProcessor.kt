package com.example.hotsdraftadviser_kmp

import com.example.hotsdraftadviser_kmp.dataclasses.OcrResult
import com.example.hotsdraftadviser_kmp.dataclasses.RecognizedTextBlock

object OcrProcessor {
    fun processTextBlocks(
        blocks: List<RecognizedTextBlock>,
        width: Float,
        height: Float
    ): OcrResult {
        if (blocks.isEmpty() || width <= 0f || height <= 0f) {
            return OcrResult()
        }

        val imageCenterX = width / 2f
        val mapBoundaryY = height * 0.1f

        val pick0BoundaryY = mapBoundaryY
        val pick1BoundaryY = height * 0.25f
        val pick2BoundaryY = height * 0.415f
        val pick3BoundaryY = height * 0.572f
        val pick4BoundaryY = height * 0.73f

        val ownFirstChampTexts = mutableListOf<String>()
        val ownSecChampTexts = mutableListOf<String>()
        val ownThirdChampTexts = mutableListOf<String>()
        val ownFourthChampTexts = mutableListOf<String>()
        val ownFifthChampTexts = mutableListOf<String>()

        val theirFirstChampTexts = mutableListOf<String>()
        val theirSecChampTexts = mutableListOf<String>()
        val theirThirdChampTexts = mutableListOf<String>()
        val theirFourthChampTexts = mutableListOf<String>()
        val theirFifthChampTexts = mutableListOf<String>()

        val mapTexts = mutableListOf<String>()

        for (block in blocks) {
            val centerY = block.centerY
            val centerX = block.centerX

            if (centerY <= mapBoundaryY) {
                mapTexts.add(block.text)
            } else {
                val isInBetweenFirstPick = centerY in pick0BoundaryY..pick1BoundaryY
                val isInBetweenSecPick = centerY in pick1BoundaryY..pick2BoundaryY
                val isInBetweenThirdPick = centerY in pick2BoundaryY..pick3BoundaryY
                val isInBetweenFourthPick = centerY in pick3BoundaryY..pick4BoundaryY
                val isInBetweenFifthPick = centerY > pick4BoundaryY

                if (centerX < imageCenterX) {
                    when {
                        isInBetweenFirstPick -> ownFirstChampTexts.add(block.text)
                        isInBetweenSecPick -> ownSecChampTexts.add(block.text)
                        isInBetweenThirdPick -> ownThirdChampTexts.add(block.text)
                        isInBetweenFourthPick -> ownFourthChampTexts.add(block.text)
                        isInBetweenFifthPick -> ownFifthChampTexts.add(block.text)
                    }
                } else if (centerX > imageCenterX) {
                    when {
                        isInBetweenFirstPick -> theirFirstChampTexts.add(block.text)
                        isInBetweenSecPick -> theirSecChampTexts.add(block.text)
                        isInBetweenThirdPick -> theirThirdChampTexts.add(block.text)
                        isInBetweenFourthPick -> theirFourthChampTexts.add(block.text)
                        isInBetweenFifthPick -> theirFifthChampTexts.add(block.text)
                    }
                }
            }
        }

        return OcrResult(
            mapTexts = mapTexts,
            ownTeamPickTexts = listOf(
                ownFirstChampTexts,
                ownSecChampTexts,
                ownThirdChampTexts,
                ownFourthChampTexts,
                ownFifthChampTexts
            ),
            theirTeamPickTexts = listOf(
                theirFirstChampTexts,
                theirSecChampTexts,
                theirThirdChampTexts,
                theirFourthChampTexts,
                theirFifthChampTexts
            )
        )
    }
}
