package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.BilingualStrings
import com.example.model.AppDestination
import com.example.model.PracticeTab
import com.example.ui.components.HistoLabTopBar
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.MicroscopeScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.theme.HistoLabTheme
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import com.example.viewmodel.HistoLabViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel: HistoLabViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HistoLabTheme {
                HistoLabApp(viewModel = viewModel)
            }
        }
    }
}

private data class NavItem(
    val destination: AppDestination,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun HistoLabApp(viewModel: HistoLabViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val strings = BilingualStrings.of(state.language)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navItems = listOf(
        NavItem(AppDestination.HOME, strings.navHome, Icons.Filled.Home, Icons.Outlined.Home),
        NavItem(AppDestination.LEARN, strings.navLearn, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
        NavItem(AppDestination.MICROSCOPE, strings.navScope, Icons.Filled.Biotech, Icons.Outlined.Biotech),
        NavItem(AppDestination.PRACTICE, strings.navPractice, Icons.Filled.Quiz, Icons.Outlined.Quiz),
        NavItem(AppDestination.PROGRESS, strings.navProgress, Icons.Filled.Analytics, Icons.Outlined.Analytics)
    )

    val activeNavDestination = if (state.destination == AppDestination.TOPIC_DETAIL) {
        AppDestination.LEARN
    } else state.destination

    // Close drawer first on system Back press
    if (drawerState.isOpen) {
        BackHandler {
            scope.launch { drawerState.close() }
        }
    } else if (state.destination != AppDestination.HOME && state.destination != AppDestination.TOPIC_DETAIL) {
        BackHandler {
            viewModel.navigateTo(AppDestination.HOME)
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerContainerColor = HistoWarmWhite) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = "HistoLab",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                        color = HistoNavy
                    )
                    Text(
                        text = strings.brandTagline,
                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                        color = HistoTealDark
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = HistoSoftGray)
                    Spacer(modifier = Modifier.height(10.dp))

                    NavigationDrawerItem(
                        label = { Text(strings.navHome) },
                        selected = state.destination == AppDestination.HOME,
                        onClick = {
                            viewModel.navigateTo(AppDestination.HOME)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.Home, contentDescription = null) }
                    )
                    NavigationDrawerItem(
                        label = { Text(strings.navLearn) },
                        selected = activeNavDestination == AppDestination.LEARN,
                        onClick = {
                            viewModel.navigateTo(AppDestination.LEARN)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.MenuBook, contentDescription = null) }
                    )
                    NavigationDrawerItem(
                        label = { Text(strings.navScope) },
                        selected = state.destination == AppDestination.MICROSCOPE,
                        onClick = {
                            viewModel.navigateTo(AppDestination.MICROSCOPE)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.Biotech, contentDescription = null) }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    HorizontalDivider(color = HistoSoftGray)
                    Spacer(modifier = Modifier.height(6.dp))
                    NavigationDrawerItem(
                        label = { Text(strings.identifyTitle) },
                        selected = state.destination == AppDestination.PRACTICE && state.practiceTab == PracticeTab.IDENTIFY,
                        onClick = {
                            viewModel.openPractice(PracticeTab.IDENTIFY)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.Search, contentDescription = null) }
                    )
                    NavigationDrawerItem(
                        label = { Text(strings.labelTitle) },
                        selected = state.destination == AppDestination.PRACTICE && state.practiceTab == PracticeTab.LABEL,
                        onClick = {
                            viewModel.openPractice(PracticeTab.LABEL)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.CenterFocusStrong, contentDescription = null) }
                    )
                    NavigationDrawerItem(
                        label = { Text(strings.quizTitle) },
                        selected = state.destination == AppDestination.PRACTICE && state.practiceTab == PracticeTab.QUIZ,
                        onClick = {
                            viewModel.openPractice(PracticeTab.QUIZ)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.Quiz, contentDescription = null) }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    HorizontalDivider(color = HistoSoftGray)
                    Spacer(modifier = Modifier.height(6.dp))
                    NavigationDrawerItem(
                        label = { Text(strings.navProgress) },
                        selected = state.destination == AppDestination.PROGRESS,
                        onClick = {
                            viewModel.navigateTo(AppDestination.PROGRESS)
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(Icons.Outlined.Analytics, contentDescription = null) }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = strings.localStorageNote,
                        style = MaterialTheme.typography.labelSmall,
                        color = HistoMutedText,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }
            }
        }
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = HistoWarmWhite,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    HistoLabTopBar(
                        language = state.language,
                        onLanguageSelected = viewModel::setLanguage,
                        showBackButton = state.destination == AppDestination.TOPIC_DETAIL,
                        onBackClick = viewModel::navigateBack,
                        onMenuClick = { scope.launch { drawerState.open() } }
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = Color.White,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            navItems.forEach { item ->
                                val selected = activeNavDestination == item.destination
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.navigateTo(item.destination) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            item.label,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = HistoTealDark,
                                        selectedTextColor = HistoNavy,
                                        indicatorColor = HistoTealSoft,
                                        unselectedIconColor = HistoMutedText,
                                        unselectedTextColor = HistoMutedText
                                    ),
                                    modifier = Modifier.testTag("nav_${item.destination.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = Color.White,
                            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            Column(
                                modifier = Modifier.verticalScroll(rememberScrollState())
                            ) {
                                Spacer(modifier = Modifier.height(12.dp))
                                navItems.forEach { item ->
                                    val selected = activeNavDestination == item.destination
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { viewModel.navigateTo(item.destination) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        },
                                        label = {
                                            Text(
                                                item.label,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        },
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = HistoTealDark,
                                            selectedTextColor = HistoNavy,
                                            indicatorColor = HistoTealSoft,
                                            unselectedIconColor = HistoMutedText,
                                            unselectedTextColor = HistoMutedText
                                        ),
                                        modifier = Modifier.testTag("nav_${item.destination.name.lowercase()}")
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                        when (state.destination) {
                            AppDestination.HOME -> HomeScreen(
                                language = state.language,
                                completedTopicIds = state.progress.completedTopicIds,
                                onStartLearning = { viewModel.navigateTo(AppDestination.LEARN) },
                                onExploreMicroscope = { viewModel.navigateTo(AppDestination.MICROSCOPE) },
                                onOpenTopic = viewModel::openTopic,
                                onOpenSpecimen = viewModel::openSpecimen,
                                onOpenPractice = viewModel::openPractice,
                                onOpenProgress = { viewModel.navigateTo(AppDestination.PROGRESS) }
                            )
                            AppDestination.LEARN -> LearnScreen(
                                language = state.language,
                                query = state.learnQuery,
                                completedTopicIds = state.progress.completedTopicIds,
                                onQueryChange = viewModel::updateLearnQuery,
                                onSelectCategory = viewModel::openTopic
                            )
                            AppDestination.TOPIC_DETAIL -> TopicDetailScreen(
                                language = state.language,
                                category = state.selectedCategory,
                                isCompleted = state.progress.completedTopicIds.contains(state.selectedCategory.id),
                                onToggleComplete = { viewModel.toggleTopicCompleted(state.selectedCategory.id) },
                                onOpenMicroscope = viewModel::openSpecimen,
                                onBack = viewModel::navigateBack
                            )
                            AppDestination.MICROSCOPE -> MicroscopeScreen(
                                language = state.language,
                                selectedSpecimenId = state.selectedSpecimenId,
                                onSelectSpecimen = viewModel::selectSpecimenInScope
                            )
                            AppDestination.PRACTICE -> PracticeHubScreen(
                                state = state,
                                onSelectTab = viewModel::setPracticeTab,
                                onIdentifyCompleted = viewModel::recordIdentifyCompleted,
                                onLabelCompleted = viewModel::recordLabelCompleted,
                                onQuizCategoryFilter = viewModel::setQuizCategoryFilter,
                                onQuizDifficultyFilter = viewModel::setQuizDifficultyFilter,
                                onStartQuiz = viewModel::startQuiz,
                                onSelectQuizOption = viewModel::answerQuizQuestion,
                                onNextQuizQuestion = viewModel::nextQuizQuestion,
                                onRestartQuiz = viewModel::resetQuizToSetup,
                                onReviewLibrary = { viewModel.navigateTo(AppDestination.LEARN) }
                            )
                            AppDestination.PROGRESS -> ProgressScreen(
                                language = state.language,
                                progress = state.progress,
                                onOpenTopic = viewModel::openTopic,
                                onOpenSpecimen = viewModel::openSpecimen,
                                onOpenPractice = viewModel::openPractice,
                                onResetProgress = viewModel::resetAllProgress
                            )
                        }
                    }
                }
            }
        }
    }
}
