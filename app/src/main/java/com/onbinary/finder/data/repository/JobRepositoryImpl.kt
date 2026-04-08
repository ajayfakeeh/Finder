package com.onbinary.finder.data.repository

import com.onbinary.finder.data.local.BookmarkDataStore
import com.onbinary.finder.data.model.toDomain
import com.onbinary.finder.data.remote.FirestoreDataSource
import com.onbinary.finder.domain.model.Job
import com.onbinary.finder.domain.repository.JobRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class JobRepositoryImpl @Inject constructor(
    private val remoteDataSource: FirestoreDataSource,
    private val localDataSource: BookmarkDataStore
) : JobRepository {

    override fun getJobsByCategory(category: String): Flow<Result<List<Job>>> {
        return remoteDataSource.getJobsByCategory(category).map { result ->
            result.map { list -> list.map { it.toDomain() } }
        }
    }

    override fun getJobById(jobId: String, category: String): Flow<Result<Job>> {
        return remoteDataSource.getJobById(jobId, category).map { result ->
            result.map { it.toDomain() }
        }
    }

    override fun searchJobs(query: String, category: String): Flow<Result<List<Job>>> {
        return remoteDataSource.getJobsByCategory(category).map { result ->
            result.map { list ->
                list.filter { 
                    it.title.contains(query, ignoreCase = true) || 
                    it.company.contains(query, ignoreCase = true) 
                }.map { it.toDomain() }
            }
        }
    }

    override fun getBookmarkedJobs(): Flow<List<Job>> {
        return localDataSource.bookmarkedJobsFlow
    }

    override fun isJobBookmarked(jobId: String): Flow<Boolean> {
        return localDataSource.isJobBookmarked(jobId)
    }

    override suspend fun toggleBookmark(job: Job) {
        localDataSource.toggleBookmark(job)
    }
}
