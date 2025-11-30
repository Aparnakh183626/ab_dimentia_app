package com.example.dementiatestapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Question(
    val id: Int,
    val section: String,
    val task: String,
    val question: String,
    val type: String, // "text", "image", "audio", "drawing"
    val images: List<String>? = null
)
