package com.onbinary.finder.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import com.onbinary.finder.data.model.JobDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class FirestoreDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    fun getJobsByCategory(category: String): Flow<Result<List<JobDto>>> = callbackFlow {
        val subscription = firestore.collection("jobs")
            .document(category)
            .collection("jobs")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val jobs = snapshot.toObjects(JobDto::class.java)
                    trySend(Result.success(jobs))
                }
            }
        awaitClose { subscription.remove() }
    }

    fun getJobById(jobId: String, category: String): Flow<Result<JobDto>> = callbackFlow {
        val subscription = firestore.collection("jobs")
            .document(category)
            .collection("jobs")
            .document(jobId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val job = snapshot.toObject(JobDto::class.java)
                    if (job != null) {
                        trySend(Result.success(job))
                    } else {
                        trySend(Result.failure(Exception("Job not found")))
                    }
                }
            }
        awaitClose { subscription.remove() }
    }
}
