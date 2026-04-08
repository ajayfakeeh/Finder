package com.onbinary.finder.data.di

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.onbinary.finder.data.local.BookmarkDataStore
import com.onbinary.finder.data.remote.FirestoreDataSource
import com.onbinary.finder.data.repository.JobRepositoryImpl
import com.onbinary.finder.domain.repository.JobRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = Firebase.firestore

    @Provides
    @Singleton
    fun provideFirestoreDataSource(firestore: FirebaseFirestore): FirestoreDataSource {
        return FirestoreDataSource(firestore)
    }

    @Provides
    @Singleton
    fun provideJobRepository(
        remoteDataSource: FirestoreDataSource,
        localDataSource: BookmarkDataStore
    ): JobRepository {
        return JobRepositoryImpl(remoteDataSource, localDataSource)
    }
}
