package com.raithavarta.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import com.raithavarta.R

sealed class Screen(val route: String, val titleResId: Int, val icon: ImageVector? = null) {
    object Splash : Screen("splash", R.string.app_name)
    object Home : Screen("home", R.string.home, Icons.Default.Home)
    object Categories : Screen("categories", R.string.categories, Icons.AutoMirrored.Filled.List)
    object SuccessStories : Screen("stories", R.string.stories, Icons.Default.Star)
    object ExpertAsk : Screen("expert", R.string.expert_ask, Icons.Default.Search)
    object TipDetail : Screen("tip_detail/{tipId}", R.string.app_name) {
        fun createRoute(tipId: Int) = "tip_detail/$tipId"
    }
    object CategoryDetail : Screen("category_detail/{categoryName}", R.string.app_name) {
        fun createRoute(categoryName: String) = "category_detail/$categoryName"
    }
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Categories,
    Screen.SuccessStories,
    Screen.ExpertAsk,
)
