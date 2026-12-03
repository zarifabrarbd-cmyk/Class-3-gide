package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.Chapter
import com.example.model.QuizQuestion
import com.example.model.SubjectId
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralContainer
import com.example.ui.theme.ErrorCoralDarkContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SuccessGreenDarkContainer

fun SubjectId.icon(): ImageVector = when (this) {
    SubjectId.ENGLISH -> Icons.AutoMirrored.Rounded.MenuBook
    SubjectId.MATH -> Icons.Rounded.Calculate
    SubjectId.SCIENCE -> Icons.Rounded.Science
    SubjectId.SOCIAL -> Icons.Rounded.Public
    SubjectId.GK -> Icons.Rounded.Computer
}

@Composable
fun SubjectId.containerColor(isDark: Boolean = isSystemInDarkTheme()): Color =
    if (isDark) containerDark else containerLight

@Composable
fun SubjectBadge(
    subjectId: SubjectId,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = subjectId.containerColor(isDark).copy(alpha = if (isDark) 0.78f else 0.85f),
        border = BorderStroke(0.8.dp, subjectId.accentColor.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = subjectId.icon(),
                contentDescription = null,
                tint = subjectId.accentColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = subjectId.displayName,
                style = MaterialTheme.typography.labelSmall,
                color = subjectId.accentColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ChapterListCard(
    chapter: Chapter,
    isCompleted: Boolean,
    isBookmarked: Boolean,
    bestScore: Int?,
    isDark: Boolean,
    showSubjectBadge: Boolean = false,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    LiquidGlassSurface(
        isDark = isDark,
        shape = RoundedCornerShape(22.dp),
        tintColor = if (isCompleted) SuccessGreen else chapter.subjectId.accentColor,
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("chapter_card_${chapter.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(chapter.subjectId.containerColor(isDark).copy(alpha = 0.85f)),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Chapter completed",
                        tint = SuccessGreen,
                        modifier = Modifier.size(26.dp)
                    )
                } else {
                    Text(
                        text = "${chapter.number}",
                        style = MaterialTheme.typography.titleLarge,
                        color = chapter.subjectId.accentColor
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                if (showSubjectBadge) {
                    SubjectBadge(
                        subjectId = chapter.subjectId,
                        isDark = isDark,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${chapter.readMinutes} min",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "${chapter.guideQuestions.size} Q&As",
                        style = MaterialTheme.typography.labelSmall,
                        color = chapter.subjectId.accentColor
                    )
                    if (bestScore != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "$bestScore/${chapter.quizQuestions.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }

            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("bookmark_btn_${chapter.id}")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark chapter",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun InteractiveQuizQuestionCard(
    question: QuizQuestion,
    questionNumber: Int,
    totalQuestions: Int,
    selectedOptionIndex: Int?,
    isDark: Boolean,
    accentColor: Color,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    isLastQuestion: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Question $questionNumber of $totalQuestions",
                style = MaterialTheme.typography.labelLarge,
                color = accentColor
            )
            Text(
                text = "${((questionNumber.toFloat() / totalQuestions.coerceAtLeast(1)) * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        LinearProgressIndicator(
            progress = { questionNumber.toFloat() / totalQuestions.coerceAtLeast(1) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = accentColor,
            trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
        )

        LiquidGlassSurface(
            isDark = isDark,
            shape = RoundedCornerShape(24.dp),
            tintColor = accentColor,
            elevated = true,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(20.dp)
            )
        }

        question.options.forEachIndexed { index, optionText ->
            val hasAnswered = selectedOptionIndex != null
            val isSelected = selectedOptionIndex == index
            val isCorrectOption = index == question.correctIndex

            val containerColor by animateColorAsState(
                targetValue = when {
                    !hasAnswered -> if (isDark) Color(0xA61D263E) else Color(0xCCFFFFFF)
                    isCorrectOption -> if (isDark) SuccessGreenDarkContainer.copy(alpha = 0.9f) else SuccessGreenContainer.copy(alpha = 0.9f)
                    isSelected -> if (isDark) ErrorCoralDarkContainer.copy(alpha = 0.9f) else ErrorCoralContainer.copy(alpha = 0.9f)
                    else -> if (isDark) Color(0x88182034) else Color(0x99FFFFFF)
                },
                label = "option_bg"
            )

            val borderColor by animateColorAsState(
                targetValue = when {
                    !hasAnswered -> if (isDark) Color.White.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.85f)
                    isCorrectOption -> SuccessGreen
                    isSelected -> ErrorCoral
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                },
                label = "option_border"
            )

            val optionLetters = listOf("A", "B", "C", "D")
            Card(
                onClick = { if (!hasAnswered) onSelectOption(index) },
                enabled = !hasAnswered,
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = containerColor,
                    disabledContainerColor = containerColor
                ),
                border = BorderStroke(if (hasAnswered && (isCorrectOption || isSelected)) 2.dp else 1.2.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quiz_option_$index")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    hasAnswered && isCorrectOption -> SuccessGreen
                                    hasAnswered && isSelected -> ErrorCoral
                                    else -> accentColor.copy(alpha = 0.16f)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = optionLetters.getOrElse(index) { "${index + 1}" },
                            style = MaterialTheme.typography.labelLarge,
                            color = if (hasAnswered && (isCorrectOption || isSelected)) Color.White else accentColor
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (hasAnswered && isCorrectOption) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Correct answer",
                            tint = SuccessGreen
                        )
                    } else if (hasAnswered && isSelected) {
                        Icon(
                            imageVector = Icons.Rounded.Cancel,
                            contentDescription = "Incorrect answer",
                            tint = ErrorCoral
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = selectedOptionIndex != null) {
            val isCorrect = selectedOptionIndex == question.correctIndex
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LiquidGlassSurface(
                    isDark = isDark,
                    shape = RoundedCornerShape(18.dp),
                    tintColor = if (isCorrect) SuccessGreen else ErrorCoral,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (isCorrect) "Awesome! Correct!" else "Good try! Here's why:",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (isCorrect) SuccessGreen else ErrorCoral
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Button(
                    onClick = onNext,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_next_button"),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(
                        text = if (isLastQuestion) "See Final Score" else "Next Question",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}
