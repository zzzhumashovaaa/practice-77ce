package com.example.practice7.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.practice7.data.remote.PostDto
import com.example.practice7.ui.viewmodel.PostViewModel
import com.example.practice7.ui.viewmodel.UiState

@Composable
fun PostScreen(vm: PostViewModel) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadPosts()
    }

    when (state) {
        is UiState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is UiState.Error -> {
            val msg = (state as UiState.Error).message
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Қате: $msg")
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { vm.loadPosts() }) {
                        Text("Retry")
                    }
                }
            }
        }

        is UiState.Success -> {
            val posts = (state as UiState.Success<List<PostDto>>).data
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(posts) { post ->
                    PostItem(post)
                }
            }
        }
    }
}

@Composable
private fun PostItem(p: PostDto) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(p.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(p.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}