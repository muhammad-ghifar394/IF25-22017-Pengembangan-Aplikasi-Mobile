package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p10.MockAiRepository

import kotlinx.coroutines.launch

// Model pesan chat
data class ChatMessage(
    val isUser: Boolean,
    val text: String
)

@Composable
fun Handson3Screen() {

    // 1. State daftar pesan
    var messages by remember {
        mutableStateOf(listOf<ChatMessage>())
    }

    // 2. State input
    var input by remember {
        mutableStateOf("")
    }

    // 3. State loading
    var isLoading by remember {
        mutableStateOf(false)
    }

    // 4. Repository AI palsu
    val repository = remember {
        MockAiRepository()
    }

    // Coroutine scope
    val scope = rememberCoroutineScope()

    // Scroll state
    val listState = rememberLazyListState()

    // Otomatis scroll ke pesan terbaru
    LaunchedEffect(messages.size) {

        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(
                messages.lastIndex
            )
        }
    }

    // Fungsi mengirim pesan
    fun sendMessage() {

        val question = input.trim()

        if (question.isBlank() || isLoading) {
            return
        }

        // Menambahkan pesan pengguna
        messages = messages + ChatMessage(
            isUser = true,
            text = question
        )

        // Mengosongkan input
        input = ""

        // Menampilkan loading
        isLoading = true

        scope.launch {

            // Memanggil AI Repository
            val answer = repository.ask(question).fold(

                onSuccess = {
                    it
                },

                onFailure = {
                    "Gagal mendapatkan jawaban: ${it.message}"
                }
            )

            // Menambahkan jawaban AI
            messages = messages + ChatMessage(
                isUser = false,
                text = answer
            )

            // Menghilangkan loading
            isLoading = false
        }
    }

    // UI Chat
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = "AI Assistant Chat",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "Tanyakan sesuatu kepada AI."
        )

        // Daftar pesan
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),

            state = listState,

            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(messages) { message ->

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = if (message.isUser) {
                        Arrangement.End
                    } else {
                        Arrangement.Start
                    }
                ) {

                    Surface(
                        color = if (message.isUser) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer
                        },

                        shape = RoundedCornerShape(12.dp)
                    ) {

                        Text(
                            text = message.text,

                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // Indikator loading
        if (isLoading) {

            Row(
                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                CircularProgressIndicator()

                Text("AI sedang berpikir...")
            }
        }

        // Input dan tombol kirim
        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.spacedBy(8.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = input,

                onValueChange = {
                    input = it
                },

                label = {
                    Text("Tulis pesan...")
                },

                modifier = Modifier.weight(1f),

                singleLine = true,

                enabled = !isLoading
            )

            Button(
                onClick = {
                    sendMessage()
                },

                enabled = input.isNotBlank() && !isLoading
            ) {

                Text("Kirim")
            }
        }
    }
}