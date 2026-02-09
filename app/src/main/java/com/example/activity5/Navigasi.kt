package com.example.activity5.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData(
    onBackBtnClick: () -> Unit
) {
    val dividerColor = Color(0xFFB3E5FC)
    val abuButton = Color(0xFFB0BEC5)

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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("NAMA LENGKAP", fontSize = 14.sp, color = Color.Gray)
                Text("Contoh Nama", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                HorizontalDivider(color = dividerColor)

                Text("JENIS KELAMIN", fontSize = 14.sp, color = Color.Gray)
                Text("Laki-laki", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                HorizontalDivider(color = dividerColor)

                Text("ALAMAT", fontSize = 14.sp, color = Color.Gray)
                Text("Yogyakarta", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = abuButton
                ),
                onClick = onBackBtnClick
            ) {
                Text("Back", color = Color.Black)
            }
        }
    }
}
