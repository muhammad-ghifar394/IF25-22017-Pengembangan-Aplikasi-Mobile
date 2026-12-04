package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p9.vibrate
import com.itera.pam.p9.getPlatformName

@Composable
fun Handson1Screen() {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 1: Getar Perangkat")

        Text("Platform: ${getPlatformName()}")

        Text(
            "Android dan iOS mendukung getar. Desktop hanya menampilkan log."
        )

        Button(
            onClick = {
                vibrate()
            }
        ) {
            Text("Getar!")
        }
    }
}