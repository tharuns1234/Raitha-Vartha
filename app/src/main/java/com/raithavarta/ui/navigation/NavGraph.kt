package com.raithavarta.ui.navigation

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.raithavarta.ui.screens.*
import com.raithavarta.viewmodel.FarmingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(viewModel: FarmingViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBars = currentDestination?.route != Screen.Splash.route && 
                   currentDestination?.route?.startsWith("tip_detail") != true &&
                   currentDestination?.route?.startsWith("category_detail") != true

    Scaffold(
        topBar = {
            if (showBars) {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = stringResource(com.raithavarta.R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                    },
                    actions = {
                        IconButton(onClick = {
                            val currentLocales = AppCompatDelegate.getApplicationLocales()
                            val currentLocale = if (!currentLocales.isEmpty) currentLocales[0]?.language else "en"
                            val nextLocale = if (currentLocale == "kn") "en" else "kn"
                            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(nextLocale))
                        }) {
                            Icon(Icons.Default.Language, contentDescription = "Switch Language")
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        },
        bottomBar = {
            if (showBars) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { screen.icon?.let { Icon(it, contentDescription = null) } },
                            label = { Text(stringResource(screen.titleResId)) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) { SplashScreen(navController) }
            composable(Screen.Home.route) { HomeScreen(navController, viewModel) }
            composable(Screen.Categories.route) { CategoriesScreen(navController, viewModel) }
            composable(Screen.SuccessStories.route) { SuccessStoriesScreen(viewModel) }
            composable(Screen.ExpertAsk.route) { ExpertAskScreen() }
            composable(
                route = Screen.TipDetail.route,
                arguments = listOf(navArgument("tipId") { type = NavType.IntType })
            ) { backStackEntry ->
                val tipId = backStackEntry.arguments?.getInt("tipId") ?: 0
                TipDetailScreen(navController, viewModel, tipId)
            }
            composable(
                route = Screen.CategoryDetail.route,
                arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
            ) { backStackEntry ->
                val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
                CategoryDetailScreen(navController, viewModel, categoryName)
            }
        }
    }
}
