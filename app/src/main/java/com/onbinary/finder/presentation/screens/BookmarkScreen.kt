package com.onbinary.finder.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.onbinary.finder.presentation.components.JobCard
import com.onbinary.finder.presentation.viewmodel.BookmarkViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen(
    viewModel: BookmarkViewModel,
    onJobClick: (String, String) -> Unit,
    onBackClick: () -> Unit
) {
    val bookmarkedJobs by viewModel.bookmarkedJobs.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Saved Jobs") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (bookmarkedJobs.isEmpty()) {
                Text(
                    text = "No saved jobs yet",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(bookmarkedJobs) { job ->
                        JobCard(job = job, onClick = { onJobClick(job.id, job.category) })
                    }
                }
            }
        }
    }
}
