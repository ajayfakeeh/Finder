package com.onbinary.finder.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.onbinary.finder.presentation.screens.*
import com.onbinary.finder.presentation.viewmodel.BookmarkViewModel
import com.onbinary.finder.presentation.viewmodel.JobDetailViewModel
import com.onbinary.finder.presentation.viewmodel.JobListViewModel
import com.onbinary.finder.presentation.viewmodel.SearchViewModel

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Categories.route
    ) {
        composable(Screen.Categories.route) {
            CategoryScreen(
                onCategoryClick = { category ->
                    navController.navigate(Screen.JobList.createRoute(category))
                },
                onBookmarkClick = {
                    navController.navigate(Screen.Bookmarks.route)
                }
            )
        }

        composable(
            route = Screen.JobList.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val viewModel: JobListViewModel = hiltViewModel()
            JobListScreen(
                category = category,
                viewModel = viewModel,
                onJobClick = { jobId ->
                    navController.navigate(Screen.JobDetail.createRoute(jobId, category))
                },
                onBackClick = { navController.popBackStack() },
                onSearchClick = {
                    navController.navigate(Screen.Search.createRoute(category))
                }
            )
        }

        composable(
            route = Screen.JobDetail.route,
            arguments = listOf(
                navArgument("jobId") { type = NavType.StringType },
                navArgument("category") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val jobId = backStackEntry.arguments?.getString("jobId") ?: ""
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val viewModel: JobDetailViewModel = hiltViewModel()
            JobDetailScreen(
                jobId = jobId,
                category = category,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Search.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val viewModel: SearchViewModel = hiltViewModel()
            SearchScreen(
                category = category,
                viewModel = viewModel,
                onJobClick = { jobId ->
                    navController.navigate(Screen.JobDetail.createRoute(jobId, category))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Bookmarks.route) {
            val viewModel: BookmarkViewModel = hiltViewModel()
            BookmarkScreen(
                viewModel = viewModel,
                onJobClick = { jobId, category ->
                    navController.navigate(Screen.JobDetail.createRoute(jobId, category))
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
