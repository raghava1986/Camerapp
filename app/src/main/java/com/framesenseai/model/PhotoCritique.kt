package com.framesenseai.model

data class PhotoCritique(
    val score: Int,
    val goodPoints: List<String>,
    val corrections: List<String>,
    val editingSuggestions: List<String>
)
