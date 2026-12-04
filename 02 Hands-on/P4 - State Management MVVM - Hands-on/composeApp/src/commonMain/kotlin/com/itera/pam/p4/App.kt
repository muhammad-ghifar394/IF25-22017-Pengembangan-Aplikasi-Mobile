package com.itera.pam.p4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p4.latihan.Handson1Screen
import com.itera.pam.p4.latihan.Handson2Screen
import com.itera.pam.p4.latihan.Handson3Screen

private enum class Screen {
    Menu,
    Latihan1,
    Latihan2,
    Latihan3
}

@Composable
fun App() {

    MaterialTheme {

        var screen by remember {
            mutableStateOf(Screen.Menu)
        }

        Surface(
            modifier = Modifier.fillMaxSize()
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                if (screen != Screen.Menu) {

                    Button(
                        onClick = {
                            screen = Screen.Menu
                        }
                    ) {
                        Text("< Kembali ke Menu")
                    }
                }

                when (screen) {

                    Screen.Menu -> {

                        Text("Hands-on Pertemuan 4")
                        Text("State Management (MVVM)")

                        Button(
                            onClick = {
                                screen = Screen.Latihan1
                            }
                        ) {
                            Text("Latihan 1 - Counter App")
                        }

                        Button(
                            onClick = {
                                screen = Screen.Latihan2
                            }
                        ) {
                            Text("Latihan 2 - Registration Form")
                        }

                        Button(
                            onClick = {
                                screen = Screen.Latihan3
                            }
                        ) {
                            Text("Latihan 3 - Todo App MVVM")
                        }
                    }

                    Screen.Latihan1 -> {
                        Handson1Screen()
                    }

                    Screen.Latihan2 -> {
                        Handson2Screen()
                    }

                    Screen.Latihan3 -> {
                        Handson3Screen()
                    }
                }
            }
        }
    }
}