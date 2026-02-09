package com.example.activity5.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData(
    onBackBtnClick: () -> Unit
) {
    val biruMuda = Color(0xFF4FC3F7)
    val abuButton = Color(0xFFB0BEC5)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tampilan Data",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4FC3F7)
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // AREA DATA
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "NAMA LENGKAP")
                Text(text = "Contoh Nama")

                Text(text = "JENIS KELAMIN")
                Text(text = "Laki-laki")

                Text(text = "ALAMAT")
                Text(text = "Yogyakarta")
            }

            // TOMBOL KEMBALI
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                onClick = onBackBtnClick
            ) {
                Text("Back")
            }
        }
    }
}
