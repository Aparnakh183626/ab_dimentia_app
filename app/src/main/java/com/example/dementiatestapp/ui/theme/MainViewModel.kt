package com.example.dementiatestapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.dementiatestapp.data.QuestionRepository
import com.example.dementiatestapp.model.Question
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = QuestionRepository(application.applicationContext)

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions

    private val _answers = MutableStateFlow<List<Answer>>(emptyList())
    val answers: StateFlow<List<Answer>> = _answers

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex

    init {
        viewModelScope.launch {
            _questions.value = repo.loadQuestions()
        }
    }

    fun setIndex(i: Int) {
        _currentIndex.value = i.coerceIn(0, (_questions.value.size - 1))
    }

    fun next() {
        setIndex(_currentIndex.value + 1)
    }

    fun prev() {
        setIndex(_currentIndex.value - 1)
    }

    fun recordAnswer(ans: Answer) {
        val list = _answers.value.toMutableList()
        val idx = list.indexOfFirst { it.questionId == ans.questionId }
        if (idx >= 0) list[idx] = ans else list.add(ans)
        _answers.value = list
    }

    fun computeScorePercent(): Int {
        val total = _questions.value.size.takeIf { it > 0 } ?: 1
        val answered = _answers.value.count { it.textAnswer?.isNotBlank() == true || it.audioPath != null || it.drawingPath != null }
        return (answered * 100) / total
    }




    fun resetAnswers() {
        _answers.value = emptyList()
    }

}
