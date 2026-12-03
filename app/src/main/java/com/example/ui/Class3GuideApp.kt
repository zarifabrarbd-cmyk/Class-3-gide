package com.example.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.CurriculumRepository
import com.example.model.SubjectId
import com.example.ui.components.LiquidGlassBackdrop
import com.example.ui.components.LiquidGlassSurface
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.theme.Class3GuideTheme

private object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val SAVED = "saved"
    const val PRACTICE = "practice"
    const val SUBJECT = "subject/{subjectId}"
    const val CHAPTER = "chapter/{chapterId}?tab={tab}"

    fun subject(subjectId: SubjectId) = "subject/${subjectId.name}"
    fun chapter(chapterId: String, tab: Int = 0) = "chapter/$chapterId?tab=$tab"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = Routes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.AutoMirrored.Rounded.MenuBook,
        unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
        testTag = "nav_home"
    ),
    TopLevelDestination(
        route = Routes.SEARCH,
        labelRes = R.string.nav_search,
        selectedIcon = Icons.Rounded.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_search"
    ),
    TopLevelDestination(
        route = Routes.SAVED,
        labelRes = R.string.nav_saved,
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder,
        testTag = "nav_saved"
    ),
    TopLevelDestination(
        route = Routes.PRACTICE,
        labelRes = R.string.nav_quiz,
        selectedIcon = Icons.Rounded.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_practice"
    )
)

@Composable
fun Class3GuideApp(
    viewModel: StudyViewModel = viewModel()
) {
    val userState by viewModel.userState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchFilter by viewModel.searchSubjectFilter.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val arenaSession by viewModel.arenaSession.collectAsStateWithLifecycle()

    val isDark = userState.darkModeOverride ?: isSystemInDarkTheme()

    Class3GuideTheme(
        darkTheme = isDark,
        largeText = userState.largeReadingText
    ) {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        val currentRoute = currentDestination?.route
        val showTopLevelNav = currentRoute in setOf(
            Routes.HOME,
            Routes.SEARCH,
            Routes.SAVED,
            Routes.PRACTICE
        )

        fun navigateTopLevel(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            LiquidGlassBackdrop(isDark = isDark)

            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    if (showTopLevelNav && !useRail) {
                        LiquidGlassBottomBar(
                            isDark = isDark,
                            currentDestination = currentDestination,
                            onNavigate = ::navigateTopLevel
                        )
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .then(if (showTopLevelNav) Modifier.statusBarsPadding() else Modifier)
                        .padding(innerPadding)
                ) {
                    if (showTopLevelNav && useRail) {
                        LiquidGlassSideRail(
                            isDark = isDark,
                            currentDestination = currentDestination,
                            onNavigate = ::navigateTopLevel
                        )
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                userState = userState,
                                isDark = isDark,
                                onSubjectClick = { subject ->
                                    navController.navigate(Routes.subject(subject))
                                },
                                onChapterClick = { chapterId ->
                                    navController.navigate(Routes.chapter(chapterId))
                                },
                                onStartQuickQuiz = {
                                    viewModel.startArenaQuiz(subjectFilter = null, questionCount = 6)
                                    navigateTopLevel(Routes.PRACTICE)
                                }
                            )
                        }

                        composable(Routes.SEARCH) {
                            SearchScreen(
                                query = searchQuery,
                                selectedFilter = searchFilter,
                                results = searchResults,
                                userState = userState,
                                isDark = isDark,
                                onQueryChange = viewModel::updateSearchQuery,
                                onFilterChange = viewModel::updateSearchFilter,
                                onChapterClick = { chapterId ->
                                    navController.navigate(Routes.chapter(chapterId))
                                },
                                onToggleBookmark = viewModel::toggleBookmark
                            )
                        }

                        composable(Routes.SAVED) {
                            SavedScreen(
                                userState = userState,
                                isDark = isDark,
                                onChapterClick = { chapterId ->
                                    navController.navigate(Routes.chapter(chapterId))
                                },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onExploreSubjects = {
                                    navigateTopLevel(Routes.HOME)
                                }
                            )
                        }

                        composable(Routes.PRACTICE) {
                            PracticeScreen(
                                userState = userState,
                                arenaSession = arenaSession,
                                isDark = isDark,
                                onStartQuiz = viewModel::startArenaQuiz,
                                onSelectOption = viewModel::selectArenaOption,
                                onNextQuestion = viewModel::advanceArenaQuestion,
                                onCloseQuiz = viewModel::closeArenaQuiz,
                                onSetDarkMode = viewModel::setDarkMode,
                                onSetLargeText = viewModel::setLargeReadingText,
                                onSetHideAnswersDefault = viewModel::setHideAnswersByDefault,
                                onResetProgress = viewModel::resetProgress
                            )
                        }

                        composable(
                            route = Routes.SUBJECT,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val subjectName = backStackEntry.arguments?.getString("subjectId")
                            val subjectId = SubjectId.entries.firstOrNull { it.name == subjectName }
                                ?: SubjectId.ENGLISH
                            SubjectDetailScreen(
                                subjectId = subjectId,
                                userState = userState,
                                isDark = isDark,
                                onBack = { navController.popBackStack() },
                                onChapterClick = { chapterId ->
                                    navController.navigate(Routes.chapter(chapterId))
                                },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onPracticeSubjectQuiz = { subject ->
                                    viewModel.startArenaQuiz(subjectFilter = subject, questionCount = 5)
                                    navigateTopLevel(Routes.PRACTICE)
                                }
                            )
                        }

                        composable(
                            route = Routes.CHAPTER,
                            arguments = listOf(
                                navArgument("chapterId") { type = NavType.StringType },
                                navArgument("tab") {
                                    type = NavType.IntType
                                    defaultValue = 0
                                }
                            )
                        ) { backStackEntry ->
                            val chapterId = backStackEntry.arguments?.getString("chapterId").orEmpty()
                            val tab = backStackEntry.arguments?.getInt("tab") ?: 0
                            val chapter = CurriculumRepository.getChapterById(chapterId)
                            if (chapter != null) {
                                ChapterDetailScreen(
                                    chapter = chapter,
                                    initialTab = tab,
                                    userState = userState,
                                    isDark = isDark,
                                    onBack = { navController.popBackStack() },
                                    onChapterOpened = viewModel::onChapterOpened,
                                    onToggleBookmark = { viewModel.toggleBookmark(chapter.id) },
                                    onToggleComplete = { viewModel.toggleChapterComplete(chapter.id) },
                                    onQuizCompleted = { score, total ->
                                        viewModel.recordChapterQuizScore(chapter.id, score, total)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LiquidGlassBottomBar(
    isDark: Boolean,
    currentDestination: androidx.navigation.NavDestination?,
    onNavigate: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        LiquidGlassSurface(
            isDark = isDark,
            shape = RoundedCornerShape(30.dp),
            elevated = true,
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                topLevelDestinations.forEach { dest ->
                    val selected = currentDestination?.hierarchy?.any {
                        it.route == dest.route
                    } == true
                    val interactionSource = remember { MutableInteractionSource() }
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        label = "nav_color"
                    )

                    val pillBg = if (selected) {
                        Brush.horizontalGradient(
                            colors = if (isDark) {
                                listOf(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                                )
                            } else {
                                listOf(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                                    Color.White.copy(alpha = 0.65f)
                                )
                            }
                        )
                    } else {
                        Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(24.dp))
                            .background(pillBg)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(),
                                onClick = { onNavigate(dest.route) }
                            )
                            .padding(vertical = 8.dp, horizontal = 6.dp)
                            .testTag(dest.testTag),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                contentDescription = stringResource(dest.labelRes),
                                tint = contentColor,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = stringResource(dest.labelRes),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = contentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LiquidGlassSideRail(
    isDark: Boolean,
    currentDestination: androidx.navigation.NavDestination?,
    onNavigate: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .navigationBarsPadding()
            .padding(start = 12.dp, top = 12.dp, bottom = 12.dp)
    ) {
        LiquidGlassSurface(
            isDark = isDark,
            shape = RoundedCornerShape(28.dp),
            elevated = true,
            modifier = Modifier
                .width(88.dp)
                .fillMaxHeight()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 18.dp, horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                topLevelDestinations.forEach { dest ->
                    val selected = currentDestination?.hierarchy?.any {
                        it.route == dest.route
                    } == true
                    val interactionSource = remember { MutableInteractionSource() }
                    val contentColor = if (selected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                                else Color.Transparent
                            )
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(),
                                onClick = { onNavigate(dest.route) }
                            )
                            .padding(vertical = 10.dp)
                            .testTag(dest.testTag),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                contentDescription = stringResource(dest.labelRes),
                                tint = contentColor,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = stringResource(dest.labelRes),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = contentColor,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}
