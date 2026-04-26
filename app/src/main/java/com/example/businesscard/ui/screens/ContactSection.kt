package com.example.businesscard.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactSection() {

    Column(
        modifier = Modifier.padding(bottom = 40.dp)
    ) {

        ContactItem(Icons.Default.Call, "01062636286")
        ContactItem(Icons.Default.Share, "@AndroidDev")
        ContactItem(Icons.Default.Email, "badrahmed935@gmail.com")

    }
}