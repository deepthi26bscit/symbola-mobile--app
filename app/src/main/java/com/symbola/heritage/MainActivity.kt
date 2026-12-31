package com.symbola.heritage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.symbola.heritage.ui.screens.AdminDashboardScreen
import com.symbola.heritage.ui.screens.AdminLoginScreen
import com.symbola.heritage.ui.screens.CompareScreen
import com.symbola.heritage.ui.screens.DetailScreen
import com.symbola.heritage.ui.screens.EncyclopediaScreen
import com.symbola.heritage.ui.screens.ExploreScreen
import com.symbola.heritage.ui.screens.GlobalCultureScreen
import com.symbola.heritage.ui.screens.HomeScreen
import com.symbola.heritage.ui.screens.IndianCultureScreen
import com.symbola.heritage.ui.screens.LoginScreen
import com.symbola.heritage.ui.screens.OnboardingScreen
import com.symbola.heritage.ui.screens.QuizScreen
import com.symbola.heritage.ui.screens.RegisterScreen
import com.symbola.heritage.ui.screens.SavedScreen
import com.symbola.heritage.ui.screens.SearchScreen
import com.symbola.heritage.ui.screens.TamilNaduHeritageScreen
import com.symbola.heritage.ui.screens.TimelineScreen
import com.symbola.heritage.ui.screens.UserDashboardScreen
import com.symbola.heritage.ui.screens.WelcomeScreen
import com.symbola.heritage.ui.theme.SymbolaTheme
import com.symbola.heritage.viewmodel.SymbolaViewModel

private sealed class ScreenRoute(val route: String) {
    data object Welcome : ScreenRoute("welcome")
    data object Onboarding : ScreenRoute("onboarding")
    data object Login : ScreenRoute("login")
    data object Register : ScreenRoute("register")
    data object AdminLogin : ScreenRoute("admin_login")
    data object AdminDashboard : ScreenRoute("admin_dashboard")
    data object UserDashboard : ScreenRoute("user_dashboard")
    data object Encyclopedia : ScreenRoute("encyclopedia")
    data object TamilNadu : ScreenRoute("tamil_nadu")
    data object IndianCulture : ScreenRoute("indian_culture")
    data object GlobalCulture : ScreenRoute("global_culture")
    data object Search : ScreenRoute("search?q={q}") {
        fun createRoute(query: String = "") =
            "search?q=${android.net.Uri.encode(query)}"
    }
    data object Home : ScreenRoute("home")
    data object Explore : ScreenRoute("explore")
    data object Timeline : ScreenRoute("timeline")
    data object Quiz : ScreenRoute("quiz")
    data object Saved : ScreenRoute("saved")
    data object Compare : ScreenRoute("compare/{leftId}") {
        fun createRoute(leftId: String = "lotus") = "compare/$leftId"
    }
    data object Detail : ScreenRoute("detail/{itemId}") {
        fun createRoute(itemId: String) = "detail/$itemId"
    }
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomNavItems = listOf(
    BottomNavItem(ScreenRoute.Home.route, "Discover", Icons.Rounded.Home),
    BottomNavItem(ScreenRoute.Explore.route, "Atlas", Icons.Rounded.Explore),
    BottomNavItem(ScreenRoute.Timeline.route, "Timeline", Icons.Rounded.Timeline),
    BottomNavItem(ScreenRoute.Quiz.route, "Quiz", Icons.Rounded.Quiz),
    BottomNavItem(ScreenRoute.Saved.route, "Saved", Icons.Rounded.Bookmark)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SymbolaApp()
        }
    }
}

@Composable
fun SymbolaApp(viewModel: SymbolaViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showBottomBar = bottomNavItems.any { it.route == currentRoute }

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val openDetail: (String) -> Unit = { itemId ->
        navController.navigate(ScreenRoute.Detail.createRoute(itemId))
    }

    val navigateAfterAuth: (String, String) -> Unit = { targetRoute, fallbackPopRoute ->
        viewModel.completeOnboarding()
        val hasWelcome = runCatching {
            navController.getBackStackEntry(ScreenRoute.Welcome.route)
        }.isSuccess
        navController.navigate(targetRoute) {
            if (hasWelcome) {
                popUpTo(ScreenRoute.Welcome.route) { inclusive = true }
            } else {
                popUpTo(fallbackPopRoute) { inclusive = true }
            }
        }
    }

    SymbolaTheme(themeMode = uiState.themeMode) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        bottomNavItems.forEach { navItem ->
                            val selected = currentRoute == navItem.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(navItem.route) },
                                icon = {
                                    Icon(
                                        imageVector = navItem.icon,
                                        contentDescription = navItem.label
                                    )
                                },
                                label = { Text(navItem.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = if (uiState.isSignedIn || uiState.onboardingDone)
                    ScreenRoute.Home.route else ScreenRoute.Welcome.route,
                modifier = if (showBottomBar) Modifier.padding(innerPadding) else Modifier
            ) {
                composable(ScreenRoute.Welcome.route) {
                    WelcomeScreen(
                        onLoginClick = {
                            navController.navigate(ScreenRoute.Login.route)
                        },
                        onSignUpClick = {
                            navController.navigate(ScreenRoute.Register.route)
                        },
                        onContinueAsGuest = {
                            viewModel.completeOnboarding()
                            navController.navigate(ScreenRoute.Home.route) {
                                popUpTo(ScreenRoute.Welcome.route) { inclusive = true }
                            }
                        },
                        onOpenTour = {
                            navController.navigate(ScreenRoute.Onboarding.route)
                        }
                    )
                }

                composable(ScreenRoute.Onboarding.route) {
                    OnboardingScreen(
                        onFinish = {
                            val popped = navController.popBackStack(ScreenRoute.Welcome.route, inclusive = false)
                            if (!popped) {
                                navController.navigate(ScreenRoute.Welcome.route) {
                                    popUpTo(ScreenRoute.Onboarding.route) { inclusive = true }
                                }
                            }
                        }
                    )
                }

                composable(ScreenRoute.Login.route) {
                    val canGoBack = navController.previousBackStackEntry != null
                    LoginScreen(
                        canGoBack = canGoBack,
                        initialEmail = uiState.userEmail,
                        onBack = { navController.popBackStack() },
                        onSignIn = { email, password, rememberMe ->
                            val err = viewModel.signIn(email, password, rememberMe)
                            if (err == null) {
                                navigateAfterAuth(ScreenRoute.UserDashboard.route, ScreenRoute.Login.route)
                            }
                            err
                        },
                        onNavigateToRegister = {
                            val poppedToRegister = navController.popBackStack(ScreenRoute.Register.route, inclusive = false)
                            if (!poppedToRegister) {
                                navController.navigate(ScreenRoute.Register.route)
                            }
                        },
                        onNavigateToAdmin = {
                            if (uiState.isAdminSignedIn) {
                                navController.navigate(ScreenRoute.AdminDashboard.route)
                            } else {
                                navController.navigate(ScreenRoute.AdminLogin.route)
                            }
                        },
                        onRequestRecoveryOtp = viewModel::requestRecoveryOtp,
                        onVerifyRecoveryOtp = viewModel::verifyRecoveryOtp,
                        onResetPassword = viewModel::resetPassword,
                        onContinueAsGuest = {
                            navigateAfterAuth(ScreenRoute.Home.route, ScreenRoute.Login.route)
                        }
                    )
                }

                composable(ScreenRoute.Register.route) {
                    RegisterScreen(
                        onBack = { navController.popBackStack() },
                        onCreateAccount = { name, email, mobile, password, confirmPassword, rememberMe ->
                            val err = viewModel.createAccount(
                                name = name,
                                email = email,
                                mobileNumber = mobile,
                                password = password,
                                confirmPassword = confirmPassword,
                                rememberMe = rememberMe
                            )
                            if (err == null) {
                                navigateAfterAuth(ScreenRoute.UserDashboard.route, ScreenRoute.Register.route)
                            }
                            err
                        },
                        onNavigateToLogin = {
                            val poppedToLogin = navController.popBackStack(ScreenRoute.Login.route, inclusive = false)
                            if (!poppedToLogin) {
                                navController.navigate(ScreenRoute.Login.route) {
                                    popUpTo(ScreenRoute.Register.route) { inclusive = true }
                                }
                            }
                        },
                        onContinueAsGuest = {
                            navigateAfterAuth(ScreenRoute.Home.route, ScreenRoute.Register.route)
                        }
                    )
                }

                composable(ScreenRoute.AdminLogin.route) {
                    AdminLoginScreen(
                        isAdminConfigured = uiState.isAdminConfigured,
                        failedAttempts = uiState.adminFailedAttempts,
                        lockedUntilMs = uiState.adminLockedUntilMs,
                        onBack = { navController.popBackStack() },
                        onSetupAdmin = { email, password, confirmPassword ->
                            val err = viewModel.setupAdminAccount(email, password, confirmPassword)
                            if (err == null) {
                                navController.navigate(ScreenRoute.AdminDashboard.route) {
                                    popUpTo(ScreenRoute.AdminLogin.route) { inclusive = true }
                                }
                            }
                            err
                        },
                        onAuthenticateAdmin = { email, password ->
                            val err = viewModel.authenticateAdmin(email, password)
                            if (err == null) {
                                navController.navigate(ScreenRoute.AdminDashboard.route) {
                                    popUpTo(ScreenRoute.AdminLogin.route) { inclusive = true }
                                }
                            }
                            err
                        }
                    )
                }

                composable(ScreenRoute.AdminDashboard.route) {
                    AdminDashboardScreen(
                        uiState = uiState,
                        onBack = { navController.popBackStack() },
                        onOpenItem = openDetail,
                        onMarkReportReviewed = viewModel::markReportReviewed,
                        onResolveReport = viewModel::resolveReport,
                        onReopenReport = viewModel::reopenReport,
                        onAddReport = viewModel::addAdminReport,
                        onUpdateAdminProfile = viewModel::updateAdminProfile,
                        onChangeAdminPassword = viewModel::changeAdminPassword,
                        onSignOutAdmin = {
                            viewModel.signOutAdmin()
                            navController.navigate(ScreenRoute.AdminLogin.route) {
                                popUpTo(ScreenRoute.AdminDashboard.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(
                    route = ScreenRoute.Search.route,
                    arguments = listOf(navArgument("q") {
                        type = NavType.StringType
                        defaultValue = ""
                    })
                ) { entry ->
                    val initialQuery = entry.arguments?.getString("q") ?: ""
                    SearchScreen(
                        initialQuery = initialQuery,
                        bookmarkedIds = uiState.bookmarkedIds,
                        recentSearches = uiState.recentSearches,
                        onBack = { navController.popBackStack() },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark,
                        onRecordSearch = viewModel::recordRecentSearch,
                        onRemoveRecentSearch = viewModel::removeRecentSearch,
                        onClearRecentSearches = viewModel::clearRecentSearches
                    )
                }

                composable(ScreenRoute.GlobalCulture.route) {
                    GlobalCultureScreen(
                        bookmarkedIds = uiState.bookmarkedIds,
                        onBack = { navController.popBackStack() },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }

                composable(ScreenRoute.IndianCulture.route) {
                    IndianCultureScreen(
                        bookmarkedIds = uiState.bookmarkedIds,
                        onBack = { navController.popBackStack() },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }

                composable(ScreenRoute.TamilNadu.route) {
                    TamilNaduHeritageScreen(
                        bookmarkedIds = uiState.bookmarkedIds,
                        onBack = { navController.popBackStack() },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }

                composable(ScreenRoute.Encyclopedia.route) {
                    EncyclopediaScreen(
                        bookmarkedIds = uiState.bookmarkedIds,
                        onBack = { navController.popBackStack() },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }

                composable(ScreenRoute.UserDashboard.route) {
                    UserDashboardScreen(
                        uiState = uiState,
                        onBack = {
                            if (!navController.popBackStack()) {
                                navController.navigate(ScreenRoute.Home.route)
                            }
                        },
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark,
                        onClearRecentlyViewed = viewModel::clearRecentlyViewed,
                        onOpenCategory = { category ->
                            viewModel.updateSearchQuery("")
                            viewModel.selectRegion(null)
                            viewModel.selectCategory(category)
                            navigateToTab(ScreenRoute.Explore.route)
                        },
                        onOpenSearchInAtlas = { query ->
                            navController.navigate(ScreenRoute.Search.createRoute(query))
                        },
                        onOpenEncyclopedia = { navController.navigate(ScreenRoute.Encyclopedia.route) },
                        onOpenTamilNadu = { navController.navigate(ScreenRoute.TamilNadu.route) },
                        onOpenIndianCulture = { navController.navigate(ScreenRoute.IndianCulture.route) },
                        onOpenGlobalCulture = { navController.navigate(ScreenRoute.GlobalCulture.route) },
                        onOpenTimeline = { navigateToTab(ScreenRoute.Timeline.route) },
                        onOpenQuiz = { navigateToTab(ScreenRoute.Quiz.route) },
                        onOpenCompare = { navController.navigate(ScreenRoute.Compare.createRoute("lotus")) },
                        onOpenSaved = { navigateToTab(ScreenRoute.Saved.route) },
                        onCycleTheme = viewModel::cycleThemeMode
                    )
                }

                composable(ScreenRoute.Home.route) {
                    HomeScreen(
                        uiState = uiState,
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark,
                        onOpenExplore = { category, region ->
                            viewModel.updateSearchQuery("")
                            viewModel.selectCategory(category)
                            viewModel.selectRegion(region)
                            navigateToTab(ScreenRoute.Explore.route)
                        },
                        onOpenSearchWithQuery = { query ->
                            navController.navigate(ScreenRoute.Search.createRoute(query))
                        },
                        onOpenDashboard = { navController.navigate(ScreenRoute.UserDashboard.route) },
                        onOpenEncyclopedia = { navController.navigate(ScreenRoute.Encyclopedia.route) },
                        onOpenTamilNadu = { navController.navigate(ScreenRoute.TamilNadu.route) },
                        onOpenIndianCulture = { navController.navigate(ScreenRoute.IndianCulture.route) },
                        onOpenGlobalCulture = { navController.navigate(ScreenRoute.GlobalCulture.route) },
                        onOpenQuiz = { navigateToTab(ScreenRoute.Quiz.route) },
                        onOpenTimeline = { navigateToTab(ScreenRoute.Timeline.route) },
                        onOpenCompare = { navController.navigate(ScreenRoute.Compare.createRoute("lotus")) },
                        onCycleTheme = viewModel::cycleThemeMode,
                        onMarkNotificationRead = viewModel::markNotificationRead,
                        onMarkAllNotificationsRead = viewModel::markAllNotificationsRead
                    )
                }

                composable(ScreenRoute.Explore.route) {
                    ExploreScreen(
                        uiState = uiState,
                        onQueryChange = viewModel::updateSearchQuery,
                        onSelectCategory = viewModel::selectCategory,
                        onSelectRegion = viewModel::selectRegion,
                        onSetSortOrder = viewModel::setSortOrder,
                        onResetFilters = viewModel::resetFilters,
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }

                composable(ScreenRoute.Timeline.route) {
                    TimelineScreen(onItemClick = openDetail)
                }

                composable(ScreenRoute.Quiz.route) {
                    QuizScreen(
                        uiState = uiState,
                        onStartQuiz = viewModel::startQuiz,
                        onSubmitAnswer = viewModel::submitQuizAnswer,
                        onAdvance = viewModel::advanceQuiz,
                        onExitQuiz = viewModel::exitQuiz,
                        onItemClick = openDetail
                    )
                }

                composable(ScreenRoute.Saved.route) {
                    SavedScreen(
                        uiState = uiState,
                        onItemClick = openDetail,
                        onToggleBookmark = viewModel::toggleBookmark,
                        onToggleFavorite = viewModel::toggleFavorite,
                        onSaveNote = viewModel::savePersonalNote,
                        onClearBookmarks = viewModel::clearAllBookmarks,
                        onClearFavorites = viewModel::clearAllFavorites,
                        onSetThemeMode = viewModel::setThemeMode,
                        onResetProgress = viewModel::resetAllProgress,
                        onOpenExplore = { navigateToTab(ScreenRoute.Explore.route) },
                        onOpenDashboard = { navController.navigate(ScreenRoute.UserDashboard.route) },
                        onOpenEncyclopedia = { navController.navigate(ScreenRoute.Encyclopedia.route) },
                        onOpenTamilNadu = { navController.navigate(ScreenRoute.TamilNadu.route) },
                        onOpenIndianCulture = { navController.navigate(ScreenRoute.IndianCulture.route) },
                        onOpenGlobalCulture = { navController.navigate(ScreenRoute.GlobalCulture.route) },
                        onOpenLogin = { navController.navigate(ScreenRoute.Login.route) },
                        onOpenAdminPortal = {
                            if (uiState.isAdminSignedIn) {
                                navController.navigate(ScreenRoute.AdminDashboard.route)
                            } else {
                                navController.navigate(ScreenRoute.AdminLogin.route)
                            }
                        },
                        onSignOut = {
                            viewModel.signOut()
                            navController.navigate(ScreenRoute.Welcome.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                composable(
                    route = ScreenRoute.Detail.route,
                    arguments = listOf(navArgument("itemId") { type = NavType.StringType })
                ) { entry ->
                    val itemId = entry.arguments?.getString("itemId") ?: return@composable
                    DetailScreen(
                        itemId = itemId,
                        isBookmarked = itemId in uiState.bookmarkedIds,
                        isFavorite = itemId in uiState.favoriteIds,
                        personalNote = uiState.personalNotes[itemId].orEmpty(),
                        onBack = { navController.popBackStack() },
                        onToggleBookmark = { viewModel.toggleBookmark(itemId) },
                        onToggleFavorite = { viewModel.toggleFavorite(itemId) },
                        onSaveNote = { note -> viewModel.savePersonalNote(itemId, note) },
                        onMarkExplored = viewModel::markExplored,
                        onNavigateToItem = openDetail,
                        onCompareWith = { leftId ->
                            navController.navigate(ScreenRoute.Compare.createRoute(leftId))
                        }
                    )
                }

                composable(
                    route = ScreenRoute.Compare.route,
                    arguments = listOf(navArgument("leftId") { type = NavType.StringType })
                ) { entry ->
                    val leftId = entry.arguments?.getString("leftId")
                    CompareScreen(
                        initialLeftId = leftId,
                        onBack = { navController.popBackStack() },
                        onOpenDetail = openDetail
                    )
                }
            }
        }
    }
}
