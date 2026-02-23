package com.example.practice7.data.repository

import com.example.practice7.data.local.NoteDao
import com.example.practice7.data.local.NoteEntity
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: NoteDao) {

    fun observeAll(): Flow<List<NoteEntity>> = dao.observeAll()

    suspend fun add(title: String, description: String) {
        dao.insert(NoteEntity(title = title, description = description))
    }

    suspend fun update(note: NoteEntity) = dao.update(note)

    suspend fun delete(note: NoteEntity) = dao.delete(note)
}