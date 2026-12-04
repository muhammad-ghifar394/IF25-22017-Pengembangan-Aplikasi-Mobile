package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 1. Model
data class Todo(
    val id: Int,
    val text: String,
    val done: Boolean
)

// 2. UI State
data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

// 3. ViewModel
class TodoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())

    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update {
            it.copy(input = text)
        }
    }

    fun addTodo() {

        _uiState.update { current ->

            val text = current.input.trim()

            if (text.isBlank()) {
                current
            } else {

                val nextId =
                    (current.todos.maxOfOrNull { it.id } ?: 0) + 1

                val newTodo = Todo(
                    id = nextId,
                    text = text,
                    done = false
                )

                current.copy(
                    todos = current.todos + newTodo,
                    input = ""
                )
            }
        }
    }

    fun toggleTodo(id: Int) {

        _uiState.update { current ->

            current.copy(
                todos = current.todos.map { todo ->
                    if (todo.id == id) {
                        todo.copy(done = !todo.done)
                    } else {
                        todo
                    }
                }
            )
        }
    }
}

// 4. Compose UI
@Composable
fun Handson3Screen(
    viewModel: TodoViewModel = viewModel {
        TodoViewModel()
    }
) {

    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text("Latihan 3: Todo App dengan ViewModel")

        OutlinedTextField(
            value = uiState.input,
            onValueChange = viewModel::onInputChange,
            label = {
                Text("Masukkan tugas")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                viewModel.addTodo()
            },
            enabled = uiState.input.isNotBlank()
        ) {
            Text("Tambah")
        }

        Text("Daftar Tugas: ${uiState.todos.size}")

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            items(
                items = uiState.todos,
                key = { it.id }
            ) { todo ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = {
                            viewModel.toggleTodo(todo.id)
                        }
                    )

                    Text(
                        text = todo.text
                    )
                }
            }
        }
    }
}