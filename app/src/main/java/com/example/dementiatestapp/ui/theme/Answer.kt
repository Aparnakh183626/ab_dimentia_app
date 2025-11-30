package com.example.dementiatestapp.ui

data class Answer(
    val questionId: Int,
    val type: String,
    val textAnswer: String? = null,
    val audioPath: String? = null,
    val drawingPath: String? = null
)
