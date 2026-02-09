package com.example.activity5.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormIsian(
    OnSubmitBtnClick: () -> Unit
) {
    val biruMuda = Color(0xFF4FC3F7)
    val abuButton = Color(0xFFB0BEC5)

    var nama by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                singleLine = true,
                modifier = Modifier
                    .padding(top = 20.dp)
                    .width(250.dp),
                label = { Text("Nama Lengkap") }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row {
                listOf("Laki-laki", "Perempuan").forEach { item ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        RadioButton(
                            selected = jenisKelamin == item,
                            onClick = { jenisKelamin = item }
                        )
                        Text(text = item)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = alamat,
                onValueChange = { alamat = it },
                singleLine = true,
                modifier = Modifier.width(250.dp),
                label = { Text("Alamat") }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                modifier = Modifier.width(200.dp),
                onClick = OnSubmitBtnClick
            ) {
                Text("Submit")
            }
        }
    }
}
