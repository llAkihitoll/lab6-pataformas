package com.example.lab6

import retrofit2.http.GET
import retrofit2.http.Query

interface PhotoApi {
    @GET("search")
    suspend fun searchPhotos(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 20
    ): PhotoResponse
}