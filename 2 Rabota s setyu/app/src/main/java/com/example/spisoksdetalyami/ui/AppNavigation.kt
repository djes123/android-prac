package com.example.spisoksdetalyami.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.spisoksdetalyami.domain.model.Repo

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val sharedViewModel: RepoListViewModel = viewModel()

    val bottomNavItems = listOf(
        BottomNavItem("Repos", Icons.Default.Home, "repos"),
        BottomNavItem("Favorites", Icons.Default.Favorite, "favorites"),
        BottomNavItem("Profile", Icons.Default.Person, "profile"),
    )

    var selectedRepo by remember { mutableStateOf<Repo?>(null) }

    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute?.startsWith("detail") == false) {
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
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "repos",
            modifier = Modifier.padding(padding)
        ) {
            composable("repos") {
                RepoListScreen(
                    viewModel = sharedViewModel,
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
            composable("profile") { ProfileScreen() }
        }
    }
}
