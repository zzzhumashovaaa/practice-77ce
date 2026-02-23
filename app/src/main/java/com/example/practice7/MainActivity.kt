package com.example.practice7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.practice7.data.local.AppDatabase
import com.example.practice7.data.repository.NoteRepository
import com.example.practice7.ui.NoteScreen
import com.example.practice7.ui.viewmodel.NoteViewModel
import com.example.practice7.ui.viewmodel.NoteViewModelFactory
import com.example.practice7.ui.theme.Practice7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.get(this)
        val repo = NoteRepository(db.noteDao())
        val vm = ViewModelProvider(this, NoteViewModelFactory(repo))[NoteViewModel::class.java]

        setContent {
            Practice7Theme {
                NoteScreen(vm)
            }
        }
    }
}