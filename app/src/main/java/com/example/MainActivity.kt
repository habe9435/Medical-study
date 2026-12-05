package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ai.configureAppCheck
import com.example.ui.components.ApiKeyValidationDialog
import com.example.ui.screens.ClinicalToolsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.QBankScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.theme.MedMasteryTheme
import com.example.viewmodel.MedViewModel

const val ROUTE_DASHBOARD = "dashboard"
const val ROUTE_QBANK = "qbank"
const val ROUTE_FLASHCARDS = "flashcards"
const val ROUTE_TOOLS = "tools"
const val ROUTE_TUTOR = "tutor"

private data class NavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val appNavTabs = listOf(
    NavTab(ROUTE_DASHBOARD, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    NavTab(ROUTE_QBANK, "Q-Bank", Icons.Rounded.Quiz, Icons.Outlined.Quiz),
    NavTab(ROUTE_FLASHCARDS, "Cards", Icons.Rounded.Style, Icons.Outlined.Style),
    NavTab(ROUTE_TOOLS, "Tools", Icons.Rounded.MedicalServices, Icons.Outlined.MedicalServices),
    NavTab(ROUTE_TUTOR, "Tutor", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI or ViewModel creation.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            MedMasteryTheme {
                MedMasteryApp()
            }
        }
    }
}

@Composable
fun MedMasteryApp(
    viewModel: MedViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    var showApiKeyDialog by remember { mutableStateOf(false) }

    val openApiKeyDialog: () -> Unit = {
        viewModel.resetApiKeyValidationFeedback()
        showApiKeyDialog = true
    }

    if (showApiKeyDialog) {
        ApiKeyValidationDialog(
            currentKey = state.customApiKey,
            validationState = state.apiKeyValidationState,
            onValidateAndSave = viewModel::validateAndSaveApiKey,
            onClearKey = viewModel::clearCustomApiKey,
            onDismiss = { showApiKeyDialog = false }
        )
    }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 700.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar {
                        appNavTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("nav_${tab.route}")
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
                if (useNavRail) {
                    NavigationRail {
                        appNavTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("rail_${tab.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_DASHBOARD,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_DASHBOARD) {
                        DashboardScreen(
                            state = state,
                            onSelectTrack = viewModel::selectExamTrack,
                            onLaunchQBank = { subject, mode ->
                                viewModel.startQBankSession(subject, mode)
                                navigateToTab(ROUTE_QBANK)
                            },
                            onOpenFlashcards = { navigateToTab(ROUTE_FLASHCARDS) },
                            onOpenTutor = { navigateToTab(ROUTE_TUTOR) },
                            onOpenApiKeyDialog = openApiKeyDialog,
                            onResetProgress = viewModel::resetStudyProgress
                        )
                    }

                    composable(ROUTE_QBANK) {
                        QBankScreen(
                            state = state,
                            onSelectTrack = viewModel::selectExamTrack,
                            onStartSession = viewModel::startQBankSession,
                            onSelectAnswer = viewModel::selectAnswer,
                            onTagErrorType = viewModel::tagErrorType,
                            onToggleProbeHint = viewModel::toggleProbeHint,
                            onNextQuestion = viewModel::nextQuestion,
                            onPreviousQuestion = viewModel::previousQuestion,
                            onFinishTimedExam = viewModel::finishTimedExam,
                            onExitSession = viewModel::exitQBankSession,
                            onGenerateSimilar = viewModel::generateSimilarConcept,
                            onDismissSimilarError = viewModel::dismissSimilarState,
                            onOpenApiKeyDialog = openApiKeyDialog,
                            computeTimedSummary = viewModel::computeTimedExamSummary
                        )
                    }

                    composable(ROUTE_FLASHCARDS) {
                        val filteredCards = viewModel.getFilteredFlashcards()
                        FlashcardsScreen(
                            state = state,
                            filteredCards = filteredCards,
                            onFilterChange = viewModel::setFlashcardFilter,
                            onFlipCard = viewModel::flipFlashcard,
                            onRateCard = viewModel::rateFlashcard,
                            onStepCard = viewModel::stepFlashcard
                        )
                    }

                    composable(ROUTE_TOOLS) {
                        ClinicalToolsScreen()
                    }

                    composable(ROUTE_TUTOR) {
                        TutorScreen(
                            state = state,
                            onSendMessage = viewModel::sendTutorMessage,
                            onClearChat = viewModel::clearTutorChat,
                            onOpenApiKeyDialog = openApiKeyDialog
                        )
                    }
                }
            }
        }
    }
}
