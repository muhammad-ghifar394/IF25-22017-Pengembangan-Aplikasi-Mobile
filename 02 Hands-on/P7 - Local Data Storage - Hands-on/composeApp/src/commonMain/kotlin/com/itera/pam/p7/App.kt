package com.itera.pam.p7

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

import com.itera.pam.p7.db.AppDatabase

import com.itera.pam.p7.latihan.Handson1Screen
import com.itera.pam.p7.latihan.Handson2Screen
import com.itera.pam.p7.latihan.Handson3Screen

private enum class Screen(val label: String) {

    Menu("Menu"),

    Latihan1("Latihan 1 - Preferensi"),

    Latihan2("Latihan 2 - Repository"),

    Latihan3("Latihan 3 - Offline Notes")
}

@Composable
fun App(database: AppDatabase) {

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

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {

                    when (screen) {

                        Screen.Menu -> {

                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {

                                Text("Hands-on Pertemuan 7")

                                Text("Local Data Persistence")

                                Screen.entries
                                    .filter { it != Screen.Menu }
                                    .forEach { item ->

                                        Button(
                                            onClick = {
                                                screen = item
                                            }
                                        ) {

                                            Text(item.label)
                                        }
                                    }
                            }
                        }

                        Screen.Latihan1 -> {
                            Handson1Screen(database)
                        }

                        Screen.Latihan2 -> {
                            Handson2Screen(database)
                        }

                        Screen.Latihan3 -> {
                            Handson3Screen(database)
                        }
                    }
                }
            }
        }
    }
}