@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.TopAppBar


@Composable
fun ProfileScreen() {
    val isDark = rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Perfil") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Avatar",
                modifier = Modifier.size(80.dp)
            )
            Text("Nombre: Usuario")
            Text("Email: usuario@correo.com")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Tema Oscuro")
                Switch(checked = isDark.value, onCheckedChange = { isDark.value = it })
            }
        }
    }
}
