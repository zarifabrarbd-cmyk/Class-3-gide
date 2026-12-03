package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumRepository
import com.example.data.StudyPreferencesRepository
import com.example.data.StudyUserState
import com.example.model.Chapter
import com.example.model.QuizQuestion
import com.example.model.SubjectId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ArenaQuizSession(
    val subjectFilter: SubjectId?,
    val questions: List<Pair<Chapter, QuizQuestion>>,
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val score: Int = 0,
    val isFinished: Boolean = false
)

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = StudyPreferencesRepository(application.applicationContext)

    val userState: StateFlow<StudyUserState> = prefsRepo.userState.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StudyUserState()
    )

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchSubjectFilter = MutableStateFlow<SubjectId?>(null)
    val searchSubjectFilter: StateFlow<SubjectId?> = _searchSubjectFilter.asStateFlow()

    val searchResults: StateFlow<List<Chapter>> = combine(
        _searchQuery,
        _searchSubjectFilter
    ) { query, filter ->
        CurriculumRepository.searchChapters(query, filter)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CurriculumRepository.allChapters
    )

    private val _arenaSession = MutableStateFlow<ArenaQuizSession?>(null)
    val arenaSession: StateFlow<ArenaQuizSession?> = _arenaSession.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSearchFilter(subjectId: SubjectId?) {
        _searchSubjectFilter.value = subjectId
    }

    fun onChapterOpened(chapterId: String) {
        viewModelScope.launch {
            prefsRepo.setLastReadChapter(chapterId)
        }
    }

    fun toggleBookmark(chapterId: String) {
        viewModelScope.launch {
            prefsRepo.toggleBookmark(chapterId)
        }
    }

    fun toggleChapterComplete(chapterId: String) {
        viewModelScope.launch {
            prefsRepo.toggleChapterComplete(chapterId)
        }
    }

    fun recordChapterQuizScore(chapterId: String, score: Int, total: Int) {
        viewModelScope.launch {
            prefsRepo.recordQuizScore(chapterId, score, total)
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setDarkMode(enabled)
        }
    }

    fun setLargeReadingText(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setLargeReadingText(enabled)
        }
    }

    fun setHideAnswersByDefault(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setHideAnswersByDefault(enabled)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            prefsRepo.resetProgress()
        }
    }

    fun startArenaQuiz(subjectFilter: SubjectId?, questionCount: Int = 6) {
        val items = CurriculumRepository.getPracticeQuiz(subjectFilter, count = questionCount)
        if (items.isNotEmpty()) {
            _arenaSession.value = ArenaQuizSession(
                subjectFilter = subjectFilter,
                questions = items
            )
        }
    }

    fun selectArenaOption(optionIndex: Int) {
        val current = _arenaSession.value ?: return
        if (current.selectedOptionIndex != null || current.isFinished) return
        val currentQuestion = current.questions[current.currentIndex].second
        val isCorrect = optionIndex == currentQuestion.correctIndex
        _arenaSession.value = current.copy(
            selectedOptionIndex = optionIndex,
            score = if (isCorrect) current.score + 1 else current.score
        )
    }

    fun advanceArenaQuestion() {
        val current = _arenaSession.value ?: return
        if (current.currentIndex + 1 < current.questions.size) {
            _arenaSession.value = current.copy(
                currentIndex = current.currentIndex + 1,
                selectedOptionIndex = null
            )
        } else {
            _arenaSession.value = current.copy(isFinished = true)
        }
    }

    fun closeArenaQuiz() {
        _arenaSession.value = null
    }
}
