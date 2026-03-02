package com.example.practice7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.practice7.data.local.AppDatabase
import com.example.practice7.data.repository.NoteRepository
import com.example.practice7.data.repository.PostRepository
import com.example.practice7.ui.NoteScreen
import com.example.practice7.ui.PostScreen
import com.example.practice7.ui.theme.Practice7Theme
import com.example.practice7.ui.viewmodel.NoteViewModel
import com.example.practice7.ui.viewmodel.NoteViewModelFactory
import com.example.practice7.ui.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.get(this)
        val noteRepo = NoteRepository(db.noteDao())
        val noteVm = ViewModelProvider(this, NoteViewModelFactory(noteRepo))[NoteViewModel::class.java]

        val postVm = PostViewModel(PostRepository())

        setContent {
            Practice7Theme {
                // 1) Notes
//                NoteScreen(noteVm)

                // 2) Posts (Practice 9)
                 PostScreen(postVm)
            }
        }
    }
}