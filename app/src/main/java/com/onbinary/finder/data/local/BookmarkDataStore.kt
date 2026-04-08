package com.onbinary.finder.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.onbinary.finder.domain.model.Job
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "bookmarks")

@Singleton
class BookmarkDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val BOOKMARKS_KEY = stringSetPreferencesKey("bookmarked_jobs")
    private val gson = Gson()

    val bookmarkedJobsFlow: Flow<List<Job>> = context.dataStore.data.map { preferences ->
        val jsonSet = preferences[BOOKMARKS_KEY] ?: emptySet()
        jsonSet.map { gson.fromJson(it, Job::class.java) }
    }

    suspend fun toggleBookmark(job: Job) {
        context.dataStore.edit { preferences ->
            val jsonSet = preferences[BOOKMARKS_KEY]?.toMutableSet() ?: mutableSetOf()
            val jobJson = gson.toJson(job)
            
            // Check if job exists by ID
            val existingJobJson = jsonSet.find {
                gson.fromJson(it, Job::class.java).id == job.id
            }

            if (existingJobJson != null) {
                jsonSet.remove(existingJobJson)
            } else {
                jsonSet.add(jobJson)
            }
            preferences[BOOKMARKS_KEY] = jsonSet
        }
    }

    fun isJobBookmarked(jobId: String): Flow<Boolean> = context.dataStore.data.map { preferences ->
        val jsonSet = preferences[BOOKMARKS_KEY] ?: emptySet()
        jsonSet.any { gson.fromJson(it, Job::class.java).id == jobId }
    }
}
