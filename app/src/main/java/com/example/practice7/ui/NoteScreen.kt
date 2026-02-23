package com.example.practice7.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.practice7.data.local.NoteEntity
import com.example.practice7.ui.viewmodel.NoteViewModel

@Composable
fun NoteScreen(vm: NoteViewModel) {
    val notes by vm.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<NoteEntity?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = if (editing == null) "Добавить заметку" else "Редактировать заметку",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = desc,
            onValueChange = { desc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    if (title.isBlank()) return@Button

                    val e = editing
                    if (e == null) {
                        vm.add(title.trim(), desc.trim())
                    } else {
                        vm.update(e.copy(title = title.trim(), description = desc.trim()))
                    }

                    title = ""
                    desc = ""
                    editing = null
                }
            ) {
                Text(if (editing == null) "Add" else "Update")
            }

            if (editing != null) {
                OutlinedButton(onClick = {
                    title = ""
                    desc = ""
                    editing = null
                }) {
                    Text("Cancel")
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Divider()
        Spacer(Modifier.height(8.dp))

        LazyColumn(Modifier.fillMaxSize()) {
            items(notes, key = { it.id }) { note ->
                NoteItem(
                    note = note,
                    onClick = {
                        editing = note
                        title = note.title
                        desc = note.description
                    },
                    onDelete = { vm.delete(note) }
                )
            }
        }
    }
}

@Composable
private fun NoteItem(
    note: NoteEntity,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() }
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(note.title, style = MaterialTheme.typography.titleMedium)
            if (note.description.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(note.description, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onDelete) { Text("Delete") }
        }
    }
}