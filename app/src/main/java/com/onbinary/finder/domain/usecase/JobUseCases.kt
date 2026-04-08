package com.onbinary.finder.domain.usecase

import com.onbinary.finder.domain.repository.JobRepository
import javax.inject.Inject

class GetJobsByCategoryUseCase @Inject constructor(
    private val repository: JobRepository
) {
    operator fun invoke(category: String) = repository.getJobsByCategory(category)
}

class GetJobDetailsUseCase @Inject constructor(
    private val repository: JobRepository
) {
    operator fun invoke(jobId: String, category: String) = repository.getJobById(jobId, category)
}

class SearchJobsUseCase @Inject constructor(
    private val repository: JobRepository
) {
    operator fun invoke(query: String, category: String) = repository.searchJobs(query, category)
}

class GetBookmarkedJobsUseCase @Inject constructor(
    private val repository: JobRepository
) {
    operator fun invoke() = repository.getBookmarkedJobs()
}

class ToggleBookmarkUseCase @Inject constructor(
    private val repository: JobRepository
) {
    suspend operator fun invoke(job: com.onbinary.finder.domain.model.Job) = repository.toggleBookmark(job)
}
