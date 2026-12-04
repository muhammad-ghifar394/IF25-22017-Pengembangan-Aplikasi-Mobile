package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {

    var hasPermission by remember {
        mutableStateOf(hasCameraPermission())
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 2: Permission Check")

        Text(
            text = if (hasPermission) {
                "Status izin kamera: DIBERIKAN"
            } else {
                "Status izin kamera: BELUM DIBERIKAN"
            }
        )

        Text(
            text = if (hasPermission) {
                "Aplikasi memiliki akses ke kamera."
            } else {
                "Aplikasi belum memiliki akses ke kamera."
            }
        )

        Button(
            onClick = {
                hasPermission = hasCameraPermission()
            }
        ) {
            Text("Periksa Izin Lagi")
        }
    }
}