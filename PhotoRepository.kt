package com.example.lab6

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

suspend fun fetchPhotos(query: String, page: Int): List<Photo> = withContext(Dispatchers.IO) {
    try {
        val photos = RetrofitBuilder.api.searchPhotos(query, page).photos.map { it.toPhoto() }
        PhotoCache.putAll(photos)
        photos
    } catch (e: HttpException) {
        Log.e("Repo", "HTTP ${e.code()}", e); emptyList()
    } catch (e: IOException) {
        Log.e("Repo", "Network error", e); emptyList()
    } catch (e: Exception) {
        Log.e("Repo", "Unexpected", e); emptyList()
    }
}
