package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {

    // Membuat repository
    val repository = remember(database) {
        CatatanRepository(database)
    }

    // Mengamati perubahan data database
    val catatanList by repository
        .getAll()
        .collectAsState(initial = emptyList())

    // State untuk input
    var judul by remember {
        mutableStateOf("")
    }

    var isi by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text("Hands-on 3: Offline Notes")

        // Input judul
        OutlinedTextField(
            value = judul,
            onValueChange = {
                judul = it
            },
            label = {
                Text("Judul catatan")
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Input isi catatan
        OutlinedTextField(
            value = isi,
            onValueChange = {
                isi = it
            },
            label = {
                Text("Isi catatan")
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Tombol tambah
        Button(
            onClick = {

                if (judul.isNotBlank() && isi.isNotBlank()) {

                    repository.tambah(
                        judul.trim(),
                        isi.trim()
                    )

                    judul = ""
                    isi = ""
                }
            },

            enabled = judul.isNotBlank() && isi.isNotBlank()
        ) {

            Text("Tambah Catatan")
        }

        Text("Daftar Catatan: ${catatanList.size}")

        if (catatanList.isEmpty()) {
            Text("Belum ada catatan.")
        }

        // Menampilkan daftar catatan
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = catatanList,
                key = { it.id }
            ) { catatan ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                    ) {

                        Text("Judul: ${catatan.judul}")

                        Text("Isi: ${catatan.isi}")
                    }

                    Button(
                        onClick = {
                            repository.hapus(catatan.id)
                        }
                    ) {

                        Text("Hapus")
                    }
                }
            }
        }
    }
}