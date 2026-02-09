package com.example.activity5.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FormIsian(
    OnSubmitBtnClick: () -> Unit
) {
    val biruMuda = Color(0xFF4FC3F7)
    val abuButton = Color(0xFFB0BEC5)

    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var jk by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Form Isian", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(biruMuda)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") })
            Spacer(Modifier.height(16.dp))
            Row {
                listOf("Laki-laki","Perempuan").forEach {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = jk == it, onClick = { jk = it })
                        Text(it)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = alamat, onValueChange = { alamat = it }, label = { Text("Alamat") })
            Spacer(Modifier.height(24.dp))
            Button(
                colors = ButtonDefaults.buttonColors(abuButton),
                onClick = OnSubmitBtnClick
            ) { Text("Submit", color = Color.Black) }
        }
    }
}
