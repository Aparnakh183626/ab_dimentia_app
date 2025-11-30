package com.example.dementiatestapp.data

import android.content.Context
import com.example.dementiatestapp.model.Question
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

class QuestionRepository(private val context: Context) {
    fun loadQuestions(): List<Question> {
        val json = context.assets.open("questions.json").bufferedReader().use { it.readText() }
        return Json { ignoreUnknownKeys = true }.decodeFromString(json)
    }
}
