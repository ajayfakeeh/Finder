package com.onbinary.finder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onbinary.finder.domain.model.Job
import com.onbinary.finder.domain.usecase.GetJobsByCategoryUseCase
import com.onbinary.finder.presentation.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JobListViewModel @Inject constructor(
    private val getJobsByCategoryUseCase: GetJobsByCategoryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Job>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Job>>> = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun loadJobs(category: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            getJobsByCategoryUseCase(category).collect { result ->
                result.onSuccess { jobs ->
                    _uiState.value = UiState.Success(jobs)
                }.onFailure { error ->
                    _uiState.value = UiState.Error(error.message ?: "Unknown error")
                }
                _isRefreshing.value = false
            }
        }
    }

    fun refresh(category: String) {
        _isRefreshing.value = true
        loadJobs(category)
    }
}
