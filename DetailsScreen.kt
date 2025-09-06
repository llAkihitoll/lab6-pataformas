@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun DetailsScreen(photoId: String) {
    val photo = remember(photoId) { PhotoCache.get(photoId) }
    Scaffold(topBar = { TopAppBar(title = { Text("Detalles") }) }) { inner ->
        if (photo == null) {
            Box(Modifier.padding(inner).padding(16.dp)) { Text("Foto no disponible") }
        } else {
            Column(Modifier.padding(inner).padding(16.dp)) {
                AsyncImage(
                    model = photo.url,
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().aspectRatio(1f),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(8.dp))
                Text("Autor: ${photo.author}")
                Text("Tamaño: ${photo.size}")
                Text("Likes: ${photo.likes}")
            }
        }
    }
}
