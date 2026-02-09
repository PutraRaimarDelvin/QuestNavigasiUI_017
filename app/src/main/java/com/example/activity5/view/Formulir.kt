package com.example.activity5.view

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FormIsian(
    OnSubmitBtnClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Form Isian", color = Color.White) }
            )
        }
    ) {}
}
