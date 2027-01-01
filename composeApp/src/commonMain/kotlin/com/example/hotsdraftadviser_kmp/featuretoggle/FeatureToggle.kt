package com.example.hotsdraftadviser_kmp.featuretoggle

enum class FeatureToggle {
    STREAMING_MODE
}

object FeatureToggles {
    fun isEnabled(toggle: FeatureToggle): Boolean = true
}
