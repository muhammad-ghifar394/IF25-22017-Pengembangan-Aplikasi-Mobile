package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import org.koin.compose.koinInject

import com.itera.pam.p9.di.GreetingRepository

@Composable
fun Handson3Screen() {

    // Mengambil dependency dari Koin
    val repository: GreetingRepository = koinInject()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 3: Dependency Injection")

        Text(
            text = repository.greeting()
        )
    }
}