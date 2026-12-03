package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.StudyUserState
import com.example.model.SubjectId
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.components.SubjectBadge
import com.example.ui.components.containerColor
import com.example.ui.components.icon

@Composable
fun HomeScreen(
    userState: StudyUserState,
    isDark: Boolean,
    onSubjectClick: (SubjectId) -> Unit,
    onChapterClick: (String) -> Unit,
    onStartQuickQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allChapters = remember { CurriculumRepository.allChapters }
    val subjects = remember { CurriculumRepository.getSubjects() }
    val totalStars = remember(userState.quizBestScores) {
        userState.quizBestScores.values.sum()
    }
    val completedCount = userState.completedChapterIds.size
    val lastChapter = remember(userState.lastReadChapterId) {
        userState.lastReadChapterId?.let { CurriculumRepository.getChapterById(it) }
    }
    val tipIndex = remember(completedCount) {
        completedCount % CurriculumRepository.dailyTips.size
    }

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val columns = if (maxWidth >= 600.dp) 3 else 2

        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HeroBannerCard(
                    completedCount = completedCount,
                    totalChapters = allChapters.size,
                    totalStars = totalStars,
                    onStartQuickQuiz = onStartQuickQuiz
                )
            }

            if (lastChapter != null) {
                item {
                    ContinueReadingCard(
                        chapterTitle = lastChapter.title,
                        chapterSubtitle = "Chapter ${lastChapter.number} • ${lastChapter.readMinutes} min read",
                        subjectId = lastChapter.subjectId,
                        isDark = isDark,
                        onClick = { onChapterClick(lastChapter.id) }
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.all_subjects),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    LiquidGlassSurface(
                        isDark = isDark,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "${subjects.size} Core Books",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            val rows = subjects.chunked(columns)
            items(rows.size) { rowIdx ->
                val rowSubjects = rows[rowIdx]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowSubjects.forEach { subject ->
                        val subjectChapters = remember(subject) {
                            CurriculumRepository.getChaptersForSubject(subject)
                        }
                        val subjectDone = subjectChapters.count {
                            userState.completedChapterIds.contains(it.id)
                        }
                        SubjectGridCard(
                            subjectId = subject,
                            completedCount = subjectDone,
                            totalCount = subjectChapters.size,
                            isDark = isDark,
                            onClick = { onSubjectClick(subject) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowSubjects.size < columns) {
                        repeat(columns - rowSubjects.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            item {
                DailyTipCard(tip = CurriculumRepository.dailyTips[tipIndex], isDark = isDark)
            }
        }
    }
}

@Composable
private fun HeroBannerCard(
    completedCount: Int,
    totalChapters: Int,
    totalStars: Int,
    onStartQuickQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(
            width = 1.25.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.72f),
                    Color.White.copy(alpha = 0.18f)
                )
            )
        ),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_study_hero),
                contentDescription = "Class 3 study desk illustration",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(215.dp)
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xBD13264F),
                                Color(0xE013264F)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.2f),
                    border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = stringResource(R.string.hero_badge),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Text(
                    text = stringResource(R.string.hero_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )

                Text(
                    text = stringResource(R.string.hero_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatChip(
                        icon = Icons.Rounded.CheckCircle,
                        label = "$completedCount/$totalChapters Done",
                        tint = Color(0xFF6EE7B7)
                    )
                    StatChip(
                        icon = Icons.Filled.Star,
                        label = "$totalStars Stars",
                        tint = Color(0xFFFCD34D)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Button(
                        onClick = onStartQuickQuiz,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFBBF24),
                            contentColor = Color(0xFF1B2234)
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("hero_quick_quiz_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Quiz",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color
) {
    Surface(
        color = Color.White.copy(alpha = 0.16f),
        border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}

@Composable
private fun ContinueReadingCard(
    chapterTitle: String,
    chapterSubtitle: String,
    subjectId: SubjectId,
    isDark: Boolean,
    onClick: () -> Unit
) {
    LiquidGlassSurface(
        isDark = isDark,
        shape = RoundedCornerShape(22.dp),
        tintColor = subjectId.accentColor,
        elevated = true,
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("continue_reading_card")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(subjectId.containerColor(isDark).copy(alpha = 0.85f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoStories,
                    contentDescription = null,
                    tint = subjectId.accentColor
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.continue_reading),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    SubjectBadge(subjectId = subjectId, isDark = isDark)
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = chapterTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chapterSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Resume chapter",
                tint = subjectId.accentColor
            )
        }
    }
}

@Composable
private fun SubjectGridCard(
    subjectId: SubjectId,
    completedCount: Int,
    totalCount: Int,
    isDark: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f
    LiquidGlassSurface(
        isDark = isDark,
        shape = RoundedCornerShape(24.dp),
        tintColor = subjectId.accentColor,
        elevated = true,
        onClick = onClick,
        modifier = modifier.testTag("subject_card_${subjectId.name}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(subjectId.containerColor(isDark).copy(alpha = 0.85f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = subjectId.icon(),
                        contentDescription = null,
                        tint = subjectId.accentColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Surface(
                    color = subjectId.containerColor(isDark).copy(alpha = 0.85f),
                    border = BorderStroke(0.8.dp, subjectId.accentColor.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$totalCount Ch",
                        style = MaterialTheme.typography.labelSmall,
                        color = subjectId.accentColor,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }

            Column {
                Text(
                    text = subjectId.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subjectId.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = subjectId.accentColor,
                    trackColor = subjectId.containerColor(isDark).copy(alpha = 0.55f)
                )
                Text(
                    text = "$completedCount of $totalCount completed",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun DailyTipCard(tip: String, isDark: Boolean) {
    LiquidGlassSurface(
        isDark = isDark,
        shape = RoundedCornerShape(20.dp),
        tintColor = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Study Tip",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = tip,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
