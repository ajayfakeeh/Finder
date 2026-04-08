package com.onbinary.finder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onbinary.finder.domain.model.Job
import com.onbinary.finder.domain.usecase.GetBookmarkedJobsUseCase
import com.onbinary.finder.domain.usecase.SearchJobsUseCase
import com.onbinary.finder.presentation.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
    private val getBookmarkedJobsUseCase: GetBookmarkedJobsUseCase
) : ViewModel() {

    private val _bookmarkedJobs = MutableStateFlow<List<Job>>(emptyList())
    val bookmarkedJobs: StateFlow<List<Job>> = _bookmarkedJobs.asStateFlow()

    init {
        loadBookmarks()
    }

    private fun loadBookmarks() {
        viewModelScope.launch {
            getBookmarkedJobsUseCase().collect {
                _bookmarkedJobs.value = it
            }
        }
    }
}

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchJobsUseCase: SearchJobsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Job>>>(UiState.Success(emptyList()))
    val uiState: StateFlow<UiState<List<Job>>> = _uiState.asStateFlow()

    fun search(query: String, category: String) {
        if (query.isEmpty()) {
            _uiState.value = UiState.Success(emptyList())
            return
        }
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            searchJobsUseCase(query, category).collect { result ->
                result.onSuccess {
                    _uiState.value = UiState.Success(it)
                }.onFailure {
                    _uiState.value = UiState.Error(it.message ?: "Search failed")
                }
            }
        }
    }
}
