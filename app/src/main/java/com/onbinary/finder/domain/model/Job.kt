package com.onbinary.finder.domain.model

data class Job(
    val id: String = "",
    val title: String = "",
    val company: String = "",
    val location: String = "",
    val lastDate: String = "",
    val description: String = "",
    val applyLink: String = "",
    val postedDate: String = "",
    val category: String = "",
    val isBookmarked: Boolean = false
)
