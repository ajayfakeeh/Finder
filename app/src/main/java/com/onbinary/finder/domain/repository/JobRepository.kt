package com.onbinary.finder.domain.repository

import com.onbinary.finder.domain.model.Job
import kotlinx.coroutines.flow.Flow

interface JobRepository {
    fun getJobsByCategory(category: String): Flow<Result<List<Job>>>
    fun getJobById(jobId: String, category: String): Flow<Result<Job>>
    fun searchJobs(query: String, category: String): Flow<Result<List<Job>>>
    fun getBookmarkedJobs(): Flow<List<Job>>
    suspend fun toggleBookmark(job: Job)
    fun isJobBookmarked(jobId: String): Flow<Boolean>
}
