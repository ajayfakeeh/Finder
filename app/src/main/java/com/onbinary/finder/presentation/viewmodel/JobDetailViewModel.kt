package com.onbinary.finder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onbinary.finder.domain.model.Job
import com.onbinary.finder.domain.usecase.GetJobDetailsUseCase
import com.onbinary.finder.domain.usecase.ToggleBookmarkUseCase
import com.onbinary.finder.domain.repository.JobRepository
import com.onbinary.finder.presentation.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JobDetailViewModel @Inject constructor(
    private val getJobDetailsUseCase: GetJobDetailsUseCase,
    private val toggleBookmarkUseCase: ToggleBookmarkUseCase,
    private val repository: JobRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Job>>(UiState.Loading)
    val uiState: StateFlow<UiState<Job>> = _uiState.asStateFlow()

    private val _isBookmarked = MutableStateFlow(false)
    val isBookmarked: StateFlow<Boolean> = _isBookmarked.asStateFlow()

    fun loadJobDetails(jobId: String, category: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            getJobDetailsUseCase(jobId, category).collect { result ->
                result.onSuccess { job ->
                    _uiState.value = UiState.Success(job)
                    checkBookmarkStatus(job.id)
                }.onFailure { error ->
                    _uiState.value = UiState.Error(error.message ?: "Unknown error")
                }
            }
        }
    }

    private fun checkBookmarkStatus(jobId: String) {
        viewModelScope.launch {
            repository.isJobBookmarked(jobId).collect {
                _isBookmarked.value = it
            }
        }
    }

    fun toggleBookmark(job: Job) {
        viewModelScope.launch {
            toggleBookmarkUseCase(job)
        }
    }
}
