package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StudyUserState
import com.example.model.Chapter
import com.example.model.GuideQuestion
import com.example.ui.components.InteractiveQuizQuestionCard
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.SubjectBadge
import com.example.ui.components.containerColor
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapter: Chapter,
    initialTab: Int,
    userState: StudyUserState,
    isDark: Boolean,
    onBack: () -> Unit,
    onChapterOpened: (String) -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleComplete: () -> Unit,
    onQuizCompleted: (score: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(chapter.id) {
        onChapterOpened(chapter.id)
    }

    var selectedTab by remember(chapter.id, initialTab) {
        mutableIntStateOf(initialTab.coerceIn(0, 2))
    }
    val isBookmarked = userState.bookmarkedChapterIds.contains(chapter.id)
    val isCompleted = userState.completedChapterIds.contains(chapter.id)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Chapter ${chapter.number}",
                            style = MaterialTheme.typography.labelMedium,
                            color = chapter.subjectId.accentColor
                        )
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("chapter_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("bookmark_chapter_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark chapter",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding()
        ) {
            val tabTitles = listOf(
                stringResource(R.string.tab_summary),
                stringResource(R.string.tab_qa),
                stringResource(R.string.tab_quiz)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(24.dp),
                    elevated = true,
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(5.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        tabTitles.forEachIndexed { index, title ->
                            val selected = selectedTab == index
                            val interactionSource = remember { MutableInteractionSource() }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(
                                        if (selected) chapter.subjectId.accentColor
                                        else Color.Transparent
                                    )
                                    .clickable(
                                        interactionSource = interactionSource,
                                        indication = ripple(),
                                        onClick = { selectedTab = index }
                                    )
                                    .padding(vertical = 10.dp)
                                    .testTag("chapter_tab_$index"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                when (selectedTab) {
                    0 -> SummaryTabContent(
                        chapter = chapter,
                        isCompleted = isCompleted,
                        isDark = isDark,
                        onToggleComplete = onToggleComplete,
                        onGoToQa = { selectedTab = 1 },
                        modifier = Modifier.widthIn(max = 820.dp)
                    )
                    1 -> QaGuideTabContent(
                        chapter = chapter,
                        hideAnswersByDefault = userState.hideAnswersByDefault,
                        isDark = isDark,
                        onGoToQuiz = { selectedTab = 2 },
                        modifier = Modifier.widthIn(max = 820.dp)
                    )
                    2 -> ChapterQuizTabContent(
                        chapter = chapter,
                        isDark = isDark,
                        bestScore = userState.quizBestScores[chapter.id],
                        onQuizCompleted = onQuizCompleted,
                        modifier = Modifier.widthIn(max = 820.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryTabContent(
    chapter: Chapter,
    isCompleted: Boolean,
    isDark: Boolean,
    onToggleComplete: () -> Unit,
    onGoToQa: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            LiquidGlassSurface(
                isDark = isDark,
                shape = RoundedCornerShape(26.dp),
                tintColor = chapter.subjectId.accentColor,
                elevated = true,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SubjectBadge(subjectId = chapter.subjectId, isDark = isDark)
                        Text(
                            text = "${chapter.readMinutes} min study",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = chapter.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = chapter.summary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            Text(
                text = "Key Concepts",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        itemsIndexed(chapter.keyConcepts) { index, concept ->
            LiquidGlassSurface(
                isDark = isDark,
                shape = RoundedCornerShape(22.dp),
                tintColor = chapter.subjectId.accentColor,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(chapter.subjectId.accentColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${index + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White
                            )
                        }
                        Text(
                            text = concept.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = concept.explanation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        color = chapter.subjectId.containerColor(isDark).copy(alpha = 0.72f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Example",
                                style = MaterialTheme.typography.labelSmall,
                                color = chapter.subjectId.accentColor,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = concept.example,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        item {
            LiquidGlassSurface(
                isDark = isDark,
                shape = RoundedCornerShape(20.dp),
                tintColor = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Column {
                        Text(
                            text = "Remember!",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = chapter.rememberTip,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        if (chapter.referenceRows.isNotEmpty()) {
            item {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = chapter.referenceTitle ?: "Quick Reference",
                            style = MaterialTheme.typography.titleMedium,
                            color = chapter.subjectId.accentColor
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        chapter.referenceRows.forEachIndexed { idx, (label, detail) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(0.38f)
                                )
                                Text(
                                    text = detail,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(0.62f)
                                )
                            }
                            if (idx < chapter.referenceRows.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.28f))
                            }
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleComplete,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("mark_complete_button")
                ) {
                    Icon(
                        imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isCompleted) stringResource(R.string.completed_badge) else "Mark Done",
                        maxLines = 1
                    )
                }
                Button(
                    onClick = onGoToQa,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("go_to_qa_button")
                ) {
                    Text(text = "Study Q&As")
                }
            }
        }
    }
}

@Composable
private fun QaGuideTabContent(
    chapter: Chapter,
    hideAnswersByDefault: Boolean,
    isDark: Boolean,
    onGoToQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selfTestMode by remember(chapter.id, hideAnswersByDefault) {
        mutableStateOf(hideAnswersByDefault)
    }
    val revealedMap = remember(chapter.id, selfTestMode) {
        mutableStateMapOf<String, Boolean>()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LiquidGlassSurface(
                isDark = isDark,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.practice_mode_hide),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Try answering out loud before peeking!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = selfTestMode,
                        onCheckedChange = { selfTestMode = it },
                        modifier = Modifier.testTag("self_test_switch")
                    )
                }
            }
        }

        itemsIndexed(chapter.guideQuestions, key = { _, item -> item.id }) { idx, item ->
            val isRevealed = if (!selfTestMode) true else (revealedMap[item.id] == true)
            GuideQuestionCard(
                number = idx + 1,
                question = item,
                isRevealed = isRevealed,
                showToggleButton = selfTestMode,
                isDark = isDark,
                accentColor = chapter.subjectId.accentColor,
                containerColor = chapter.subjectId.containerColor(isDark),
                onToggleReveal = {
                    revealedMap[item.id] = !(revealedMap[item.id] ?: false)
                }
            )
        }

        item {
            Button(
                onClick = onGoToQuiz,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .height(50.dp)
                    .testTag("qa_to_quiz_button")
            ) {
                Icon(imageVector = Icons.Rounded.AutoAwesome, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Take Chapter Quiz (${chapter.quizQuestions.size} Questions)")
            }
        }
    }
}

@Composable
private fun GuideQuestionCard(
    number: Int,
    question: GuideQuestion,
    isRevealed: Boolean,
    showToggleButton: Boolean,
    isDark: Boolean,
    accentColor: Color,
    containerColor: Color,
    onToggleReveal: () -> Unit
) {
    LiquidGlassSurface(
        isDark = isDark,
        shape = RoundedCornerShape(22.dp),
        tintColor = accentColor,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = containerColor.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Q$number • ${question.type.badgeLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            question.tip?.let { tipText ->
                Text(
                    text = "Hint: $tipText",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            AnimatedVisibility(visible = isRevealed) {
                Surface(
                    color = containerColor.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Answer",
                            style = MaterialTheme.typography.labelSmall,
                            color = accentColor,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = question.answer,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            if (showToggleButton) {
                TextButton(
                    onClick = onToggleReveal,
                    modifier = Modifier.testTag("reveal_answer_${question.id}")
                ) {
                    Icon(
                        imageVector = if (isRevealed) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isRevealed) stringResource(R.string.hide_answer) else stringResource(R.string.reveal_answer)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChapterQuizTabContent(
    chapter: Chapter,
    isDark: Boolean,
    bestScore: Int?,
    onQuizCompleted: (score: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var currentIndex by remember(chapter.id) { mutableIntStateOf(0) }
    var selectedOption by remember(chapter.id) { mutableStateOf<Int?>(null) }
    var score by remember(chapter.id) { mutableIntStateOf(0) }
    var isFinished by remember(chapter.id) { mutableStateOf(false) }

    val questions = chapter.quizQuestions

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (!isFinished && questions.isNotEmpty()) {
            item {
                InteractiveQuizQuestionCard(
                    question = questions[currentIndex],
                    questionNumber = currentIndex + 1,
                    totalQuestions = questions.size,
                    selectedOptionIndex = selectedOption,
                    isDark = isDark,
                    accentColor = chapter.subjectId.accentColor,
                    onSelectOption = { idx ->
                        selectedOption = idx
                        if (idx == questions[currentIndex].correctIndex) {
                            score++
                        }
                    },
                    onNext = {
                        if (currentIndex + 1 < questions.size) {
                            currentIndex++
                            selectedOption = null
                        } else {
                            isFinished = true
                            onQuizCompleted(score, questions.size)
                        }
                    },
                    isLastQuestion = currentIndex == questions.lastIndex
                )
            }
        } else {
            item {
                val total = questions.size.coerceAtLeast(1)
                val passed = score * 2 >= total
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(26.dp),
                    tintColor = chapter.subjectId.accentColor,
                    elevated = true,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            repeat(3) { starIdx ->
                                val earned = when (starIdx) {
                                    0 -> score >= 1
                                    1 -> score * 2 >= total
                                    else -> score == total
                                }
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = null,
                                    tint = if (earned) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        }
                        Text(
                            text = if (score == total) "Perfect Score!" else if (passed) "Great Job!" else "Keep Practicing!",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "You scored $score out of $total",
                            style = MaterialTheme.typography.titleLarge,
                            color = chapter.subjectId.accentColor
                        )
                        if (bestScore != null) {
                            Text(
                                text = "Personal Best: $bestScore / $total",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Button(
                            onClick = {
                                currentIndex = 0
                                selectedOption = null
                                score = 0
                                isFinished = false
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = chapter.subjectId.accentColor,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("retry_chapter_quiz_button")
                        ) {
                            Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Try Quiz Again")
                        }
                    }
                }
            }
        }
    }
}
