package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Repository
class UserRepository {

    suspend fun getUsers(): List<RemoteUser> {
        return fetchUsers()
    }
}

// UI State menggunakan sealed interface
sealed interface UiState {

    data object Loading : UiState

    data class Success(
        val users: List<RemoteUser>
    ) : UiState

    data class Error(
        val message: String
    ) : UiState
}

// Mengubah exception menjadi pesan yang mudah dimengerti
fun pesanUntuk(e: Throwable): String {

    return when (e) {

        is HttpRequestTimeoutException ->
            "Server terlalu lama menjawab. Coba lagi."

        is ClientRequestException -> {

            if (e.response.status.value == 404) {
                "Laporan tidak ditemukan."
            } else {
                "Permintaan ditolak server."
            }
        }

        is ServerResponseException ->
            "Server sedang bermasalah. Coba lagi nanti."

        else ->
            "Tidak bisa terhubung. Periksa internet."
    }
}

// State Holder
class UserListStateHolder(
    private val repository: UserRepository = UserRepository()
) {

    private val _state =
        MutableStateFlow<UiState>(UiState.Loading)

    val state: StateFlow<UiState> =
        _state.asStateFlow()

    suspend fun load() {

        // 1. Tampilkan loading
        _state.value = UiState.Loading

        try {

            // 2. Ambil data dari repository
            val users = repository.getUsers()

            // 3. Jika berhasil
            _state.value = UiState.Success(users)

        } catch (e: Exception) {

            // 4. Jika gagal
            _state.value = UiState.Error(
                pesanUntuk(e)
            )
        }
    }
}

@Composable
fun Handson2Screen() {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 2: Repository Pattern")
        Text("UserRepository dan UserListStateHolder sudah diimplementasikan.")
        Text("Tiga keadaan: Loading, Success, dan Error.")
    }
}