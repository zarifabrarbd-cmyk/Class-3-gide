package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.StudyUserState
import com.example.model.SubjectId
import com.example.ui.ArenaQuizSession
import com.example.ui.components.InteractiveQuizQuestionCard
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.SubjectBadge
import com.example.ui.components.containerColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeScreen(
    userState: StudyUserState,
    arenaSession: ArenaQuizSession?,
    isDark: Boolean,
    onStartQuiz: (SubjectId?, Int) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onCloseQuiz: () -> Unit,
    onSetDarkMode: (Boolean) -> Unit,
    onSetLargeText: (Boolean) -> Unit,
    onSetHideAnswersDefault: (Boolean) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (arenaSession != null) {
        BackHandler { onCloseQuiz() }
        ArenaQuizRunner(
            session = arenaSession,
            isDark = isDark,
            onSelectOption = onSelectOption,
            onNextQuestion = onNextQuestion,
            onRetry = { onStartQuiz(arenaSession.subjectFilter, arenaSession.questions.size) },
            onClose = onCloseQuiz,
            modifier = modifier
        )
        return
    }

    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }
    var selectedCount by remember { mutableIntStateOf(6) }
    var showResetDialog by remember { mutableStateOf(false) }

    val totalStars = remember(userState.quizBestScores) { userState.quizBestScores.values.sum() }
    val totalChapters = remember { CurriculumRepository.allChapters.size }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    border = BorderStroke(
                        1.25.dp,
                        Brush.linearGradient(
                            listOf(
                                Color.White.copy(alpha = 0.7f),
                                Color.White.copy(alpha = 0.16f)
                            )
                        )
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_quiz_trophy),
                            contentDescription = "Golden trophy illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(165.dp)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xD91A1638),
                                            Color(0x991A1638)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Quiz Practice Arena",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "Mix questions across subjects or focus on one book at a time.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Surface(
                                    color = Color.White.copy(alpha = 0.18f),
                                    border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.35f)),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Star,
                                            contentDescription = null,
                                            tint = Color(0xFFFCD34D),
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "$totalStars Total Stars",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = Color.White
                                        )
                                    }
                                }
                                Surface(
                                    color = Color.White.copy(alpha = 0.18f),
                                    border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.35f)),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${userState.completedChapterIds.size}/$totalChapters Chapters Done",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(26.dp),
                    elevated = true,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Build a Custom Quiz",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Choose Subject",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedSubject == null,
                                onClick = { selectedSubject = null },
                                label = { Text("All Subjects") },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                                ),
                                modifier = Modifier.testTag("arena_subject_all")
                            )
                            SubjectId.entries.forEach { subject ->
                                FilterChip(
                                    selected = selectedSubject == subject,
                                    onClick = { selectedSubject = subject },
                                    label = { Text(subject.displayName) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                                    ),
                                    modifier = Modifier.testTag("arena_subject_${subject.name}")
                                )
                            }
                        }

                        Text(
                            text = "Number of Questions",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf(5, 8, 12).forEach { count ->
                                FilterChip(
                                    selected = selectedCount == count,
                                    onClick = { selectedCount = count },
                                    label = { Text("$count Questions") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                                    ),
                                    modifier = Modifier.testTag("arena_count_$count")
                                )
                            }
                        }

                        Button(
                            onClick = { onStartQuiz(selectedSubject, selectedCount) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("start_arena_quiz_btn")
                        ) {
                            Icon(imageVector = Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Start Practice Quiz",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }

            item {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(26.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Subject Mastery",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        SubjectId.entries.forEach { subject ->
                            val chapters = CurriculumRepository.getChaptersForSubject(subject)
                            val done = chapters.count { userState.completedChapterIds.contains(it.id) }
                            val ratio = if (chapters.isNotEmpty()) done.toFloat() / chapters.size else 0f
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = subject.displayName,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "$done / ${chapters.size} chapters",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = subject.accentColor
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { ratio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = subject.accentColor,
                                    trackColor = subject.containerColor(isDark).copy(alpha = 0.55f)
                                )
                            }
                        }
                    }
                }
            }

            item {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(26.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.study_settings),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        PreferenceSwitchRow(
                            title = stringResource(R.string.dark_mode_label),
                            subtitle = "Easier on the eyes during evening study",
                            checked = isDark,
                            onCheckedChange = onSetDarkMode,
                            testTag = "setting_dark_mode_switch"
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                        PreferenceSwitchRow(
                            title = stringResource(R.string.large_text_label),
                            subtitle = "Boost reading size across chapters and Q&As",
                            checked = userState.largeReadingText,
                            onCheckedChange = onSetLargeText,
                            testTag = "setting_large_text_switch"
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                        PreferenceSwitchRow(
                            title = "Self-Test Mode by Default",
                            subtitle = "Hide answers in Q&A Guide until you tap Reveal",
                            checked = userState.hideAnswersByDefault,
                            onCheckedChange = onSetHideAnswersDefault,
                            testTag = "setting_hide_answers_switch"
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                        OutlinedButton(
                            onClick = { showResetDialog = true },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reset_progress_btn")
                        ) {
                            Text(text = stringResource(R.string.reset_progress_label))
                        }
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Study Progress?") },
            text = {
                Text("This clears your completed chapters, bookmarks, and quiz stars on this device.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun PreferenceSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}

@Composable
private fun ArenaQuizRunner(
    session: ArenaQuizSession,
    isDark: Boolean,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRetry: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.testTag("arena_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Exit quiz"
                            )
                        }
                        Text(
                            text = session.subjectFilter?.displayName?.let { "$it Quiz" } ?: "Mixed Class 3 Quiz",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                    LiquidGlassSurface(
                        isDark = isDark,
                        shape = RoundedCornerShape(50),
                        tintColor = MaterialTheme.colorScheme.secondary
                    ) {
                        Text(
                            text = "Score: ${session.score}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            if (!session.isFinished && session.questions.isNotEmpty()) {
                val (chapter, question) = session.questions[session.currentIndex]
                item {
                    SubjectBadge(subjectId = chapter.subjectId, isDark = isDark)
                }
                item {
                    InteractiveQuizQuestionCard(
                        question = question,
                        questionNumber = session.currentIndex + 1,
                        totalQuestions = session.questions.size,
                        selectedOptionIndex = session.selectedOptionIndex,
                        isDark = isDark,
                        accentColor = chapter.subjectId.accentColor,
                        onSelectOption = onSelectOption,
                        onNext = onNextQuestion,
                        isLastQuestion = session.currentIndex == session.questions.lastIndex
                    )
                }
            } else {
                item {
                    val total = session.questions.size.coerceAtLeast(1)
                    LiquidGlassSurface(
                        isDark = isDark,
                        shape = RoundedCornerShape(26.dp),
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
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(56.dp)
                            )
                            Text(
                                text = if (session.score == total) "Champion Effort!" else "Quiz Complete!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "You answered ${session.score} out of $total correctly",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = onRetry,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("arena_retry_btn")
                            ) {
                                Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Play New Set")
                            }
                            OutlinedButton(
                                onClick = onClose,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("arena_done_btn")
                            ) {
                                Text("Back to Practice Hub")
                            }
                        }
                    }
                }
            }
        }
    }
}
