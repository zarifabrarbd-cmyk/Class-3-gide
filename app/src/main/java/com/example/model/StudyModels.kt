package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.EnglishAccent
import com.example.ui.theme.EnglishTintDark
import com.example.ui.theme.EnglishTintLight
import com.example.ui.theme.GkAccent
import com.example.ui.theme.GkTintDark
import com.example.ui.theme.GkTintLight
import com.example.ui.theme.MathAccent
import com.example.ui.theme.MathTintDark
import com.example.ui.theme.MathTintLight
import com.example.ui.theme.ScienceAccent
import com.example.ui.theme.ScienceTintDark
import com.example.ui.theme.ScienceTintLight
import com.example.ui.theme.SocialAccent
import com.example.ui.theme.SocialTintDark
import com.example.ui.theme.SocialTintLight

enum class SubjectId(
    val displayName: String,
    val subtitle: String,
    val accentColor: Color,
    val containerLight: Color,
    val containerDark: Color
) {
    ENGLISH(
        displayName = "English",
        subtitle = "Grammar, Reading & Writing",
        accentColor = EnglishAccent,
        containerLight = EnglishTintLight,
        containerDark = EnglishTintDark
    ),
    MATH(
        displayName = "Mathematics",
        subtitle = "Numbers, Tables & Shapes",
        accentColor = MathAccent,
        containerLight = MathTintLight,
        containerDark = MathTintDark
    ),
    SCIENCE(
        displayName = "Science",
        subtitle = "Plants, Animals & Nature",
        accentColor = ScienceAccent,
        containerLight = ScienceTintLight,
        containerDark = ScienceTintDark
    ),
    SOCIAL(
        displayName = "Social Studies",
        subtitle = "Community, Earth & Safety",
        accentColor = SocialAccent,
        containerLight = SocialTintLight,
        containerDark = SocialTintDark
    ),
    GK(
        displayName = "Computer & GK",
        subtitle = "Tech, Space & World Facts",
        accentColor = GkAccent,
        containerLight = GkTintLight,
        containerDark = GkTintDark
    )
}

enum class QuestionType(val badgeLabel: String) {
    SHORT_QA("Short Q&A"),
    FILL_BLANK("Fill in the Blank"),
    TRUE_FALSE("True / False"),
    WORD_PROBLEM("Step-by-Step Solution")
}

data class KeyConcept(
    val title: String,
    val explanation: String,
    val example: String
)

data class GuideQuestion(
    val id: String,
    val type: QuestionType,
    val prompt: String,
    val answer: String,
    val tip: String? = null
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Chapter(
    val id: String,
    val subjectId: SubjectId,
    val number: Int,
    val title: String,
    val subtitle: String,
    val readMinutes: Int,
    val summary: String,
    val keyConcepts: List<KeyConcept>,
    val rememberTip: String,
    val referenceTitle: String? = null,
    val referenceRows: List<Pair<String, String>> = emptyList(),
    val guideQuestions: List<GuideQuestion>,
    val quizQuestions: List<QuizQuestion>
)
