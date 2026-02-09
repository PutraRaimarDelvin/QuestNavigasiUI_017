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
    val dividerColor = Color(0xFFB3E5FC)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tampilan Data", color = Color.White) },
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

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("NAMA LENGKAP")
                Text("Contoh Nama")
                HorizontalDivider(color = dividerColor)

                Text("JENIS KELAMIN")
                Text("Laki-laki")
                HorizontalDivider(color = dividerColor)

                Text("ALAMAT")
                Text("Yogyakarta")
            }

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
