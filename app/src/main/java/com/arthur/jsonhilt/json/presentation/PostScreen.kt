package com.arthur.jsonhilt.presentation.post

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel


@Composable
fun PostScreen(
    viewModel: PostViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()

    when {
        state.isLoading -> {
            Box(Modifier.fillMaxSize()) {
                CircularProgressIndicator()
            }
        }

        state.error != null -> {
            Text(text = state.error ?: "Error")
        }

        else -> {
            LazyColumn {
                items(state.posts) { post ->
                    Column(Modifier.padding(16.dp)) {
                        Text(text = post.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = post.body)
                    }
                }
            }
        }
    }
}
