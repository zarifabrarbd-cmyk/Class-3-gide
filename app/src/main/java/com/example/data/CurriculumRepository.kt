package com.example.data

import com.example.model.Chapter
import com.example.model.QuizQuestion
import com.example.model.SubjectId

object CurriculumRepository {

    val allChapters: List<Chapter> =
        englishChapters + mathChapters + scienceChapters + socialChapters + gkChapters

    fun getSubjects(): List<SubjectId> = SubjectId.entries

    fun getChaptersForSubject(subjectId: SubjectId): List<Chapter> =
        allChapters.filter { it.subjectId == subjectId }

    fun getChapterById(chapterId: String): Chapter? =
        allChapters.firstOrNull { it.id == chapterId }

    fun searchChapters(query: String, subjectFilter: SubjectId? = null): List<Chapter> {
        val trimmed = query.trim().lowercase()
        val base = if (subjectFilter == null) allChapters else getChaptersForSubject(subjectFilter)
        if (trimmed.isEmpty()) return base
        return base.filter { chapter ->
            chapter.title.lowercase().contains(trimmed) ||
                chapter.subtitle.lowercase().contains(trimmed) ||
                chapter.summary.lowercase().contains(trimmed) ||
                chapter.keyConcepts.any {
                    it.title.lowercase().contains(trimmed) ||
                        it.explanation.lowercase().contains(trimmed)
                } ||
                chapter.guideQuestions.any {
                    it.prompt.lowercase().contains(trimmed) ||
                        it.answer.lowercase().contains(trimmed)
                }
        }
    }

    fun getPracticeQuiz(subjectFilter: SubjectId?, count: Int = 8): List<Pair<Chapter, QuizQuestion>> {
        val sourceChapters = if (subjectFilter == null) allChapters else getChaptersForSubject(subjectFilter)
        return sourceChapters
            .flatMap { chapter -> chapter.quizQuestions.map { chapter to it } }
            .shuffled()
            .take(count)
    }

    val dailyTips: List<String> = listOf(
        "Read one chapter summary aloud—speaking helps your brain remember twice as fast!",
        "Try turning on 'Hide Answers' in the Q&A tab to test yourself before exams.",
        "Practice one multiplication table while brushing your teeth or walking to school.",
        "Bookmark tricky chapters so you can review them in seconds on test day!"
    )
}
