@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.flow.*
import android.util.Log

@Composable
fun HomeScreen(navController: NavController) {
    val query = rememberSaveable { mutableStateOf("") }
    val photos = remember { mutableStateListOf<Photo>() }
    val page = rememberSaveable { mutableStateOf(1) }
    val gridState = rememberLazyGridState()

    val isLoading = remember { mutableStateOf(false) }
    val snackbarHost = remember { SnackbarHostState() }

    // Búsqueda con debounce
    LaunchedEffect(query.value) {
        snapshotFlow { query.value }
            .map { it.trim() }
            .distinctUntilChanged()
            .debounce(500)
            .collectLatest { q ->
                photos.clear(); PhotoCache.clear(); page.value = 1
                if (q.isNotEmpty()) {
                    try {
                        isLoading.value = true
                        photos.addAll(fetchPhotos(q, page.value))
                    } catch (e: Exception) {
                        Log.e("HomeScreen", "search failed", e)
                        snackbarHost.showSnackbar("Error buscando fotos")
                    } finally {
                        isLoading.value = false
                    }
                }
            }
    }

    // Cargar más al acercarse al final
    val shouldLoadMore by remember {
        derivedStateOf {
            val last = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            photos.isNotEmpty() && last >= photos.lastIndex - 4 && !isLoading.value
        }
    }
    LaunchedEffect(shouldLoadMore, query.value) {
        if (shouldLoadMore && query.value.isNotBlank()) {
            try {
                isLoading.value = true
                page.value++
                photos.addAll(fetchPhotos(query.value, page.value))
            } catch (e: Exception) {
                Log.e("HomeScreen", "pagination failed", e)
                snackbarHost.showSnackbar("Error cargando más")
            } finally {
                isLoading.value = false
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fotos") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Filled.AccountCircle, contentDescription = "Perfil")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHost) }
    ) { inner ->
        Column(Modifier.padding(inner)) {
            TextField(
                value = query.value,
                onValueChange = { query.value = it },
                modifier = Modifier
                    .fillMaxWidth()            // <- importante, NO fillMaxSize
                    .padding(8.dp),
                placeholder = { Text("Buscar fotos...") }
            )

            Box(Modifier.fillMaxSize()) {
                when {
                    isLoading.value && photos.isEmpty() -> {
                        CircularProgressIndicator(Modifier.align(Alignment.Center))
                    }
                    photos.isEmpty() && query.value.isNotBlank() -> {
                        Text(
                            "Sin resultados o error de red",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    else -> {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            state = gridState,
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(8.dp)
                        ) {
                            items(photos, key = { it.id }) { photo ->
                                PhotoCard(photo) {
                                    if (photo.id.isNotEmpty())
                                        navController.navigate(Screen.Details.createRoute(photo.id))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
