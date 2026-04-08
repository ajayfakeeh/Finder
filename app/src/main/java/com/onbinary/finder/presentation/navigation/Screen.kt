package com.onbinary.finder.presentation.navigation

sealed class Screen(val route: String) {
    object Categories : Screen("categories")
    object JobList : Screen("job_list/{category}") {
        fun createRoute(category: String) = "job_list/$category"
    }
    object JobDetail : Screen("job_detail/{jobId}/{category}") {
        fun createRoute(jobId: String, category: String) = "job_detail/$jobId/$category"
    }
    object Bookmarks : Screen("bookmarks")
    object Search : Screen("search/{category}") {
        fun createRoute(category: String) = "search/$category"
    }
}
