package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {

    // 1. Membuat state holder
    val holder = remember {
        UserListStateHolder()
    }

    // 2. Mengamati perubahan state
    val state by holder.state.collectAsState()

    // 3. Membuat coroutine scope
    val scope = rememberCoroutineScope()

    // 4. Mengambil data ketika layar pertama kali dibuka
    LaunchedEffect(Unit) {
        holder.load()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Hands-on 3: User List")

        when (val currentState = state) {

            // Keadaan Loading
            is UiState.Loading -> {

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    CircularProgressIndicator()

                    Text("Memuat data user...")
                }
            }

            // Keadaan Success
            is UiState.Success -> {

                Text(
                    "Berhasil mengambil ${currentState.users.size} user"
                )

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(
                        items = currentState.users,
                        key = { it.id }
                    ) { user ->

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {

                            Text(
                                text = user.name
                            )

                            Text(
                                text = user.email
                            )
                        }
                    }
                }
            }

            // Keadaan Error
            is UiState.Error -> {

                Text(
                    text = currentState.message
                )

                Button(
                    onClick = {
                        scope.launch {
                            holder.load()
                        }
                    }
                ) {

                    Text("Coba Lagi")
                }
            }
        }
    }
}