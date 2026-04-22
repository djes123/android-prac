package com.example.spisoksdetalyami.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.core.model.Repo
import com.example.feature_profile.EditProfileScreen
import com.example.feature_profile.ProfileScreen
import org.koin.androidx.compose.koinViewModel

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun AppNavigation(startDestination: String = "list") {
    val navController = rememberNavController()
    val listViewModel: RepoListViewModel = koinViewModel()
    val hasActiveFilters by listViewModel.hasActiveFilters.collectAsState()

    val initialRoute = when (startDestination) {
        "profile" -> "profile"
        else -> "repos"
    }

    val bottomNavItems = listOf(
        BottomNavItem("Repos", Icons.Default.Home, "repos"),
        BottomNavItem("Favorites", Icons.Default.Favorite, "favorites"),
        BottomNavItem("Filter", Icons.Default.Settings, "filter"),
        BottomNavItem("Profile", Icons.Default.Person, "profile"),
    )

    var selectedRepo by remember { mutableStateOf<Repo?>(null) }
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute?.startsWith("detail") == false &&
                currentRoute?.startsWith("edit_profile") == false
            ) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo("repos") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                if (item.route == "filter" && hasActiveFilters) {
                                    BadgedBox(badge = { Badge() }) {
                                        Icon(item.icon, contentDescription = item.label)
                                    }
                                } else {
                                    Icon(item.icon, contentDescription = item.label)
                                }
                            },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = initialRoute,
            modifier = Modifier.padding(padding)
        ) {
            composable("repos") {
                RepoListScreen(
                    viewModel = listViewModel,
                    onRepoClick = { repo ->
                        selectedRepo = repo
                        navController.navigate("detail/${repo.id}")
                    }
                )
            }
            composable(
                route = "detail/{repoId}",
                arguments = listOf(navArgument("repoId") { type = NavType.IntType })
            ) {
                selectedRepo?.let { repo ->
                    RepoDetailScreen(repo = repo, onBack = { navController.popBackStack() })
                }
            }
            composable("favorites") { FavoritesScreen() }
            composable("filter") { FilterScreen(onBack = { navController.popBackStack() }) }
            composable("profile") {
                ProfileScreen(onEditClick = { navController.navigate("edit_profile") })
            }
            composable("edit_profile") {
                EditProfileScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}