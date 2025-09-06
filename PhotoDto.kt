package com.example.lab6

import com.google.gson.annotations.SerializedName

data class PhotoResponse(
    @SerializedName("photos") val photos: List<PhotoDto> = emptyList()
)

data class PhotoDto(
    @SerializedName("id") val id: Long? = null,
    @SerializedName("src") val src: Src? = null,
    @SerializedName("photographer") val photographer: String? = null,
    @SerializedName("width") val width: Int? = null,
    @SerializedName("height") val height: Int? = null,
    @SerializedName("liked") val liked: Boolean? = null
)

data class Src(
    @SerializedName("medium") val medium: String? = null,
    @SerializedName("large") val large: String? = null
)

fun PhotoDto.toPhoto(): Photo = Photo(
    id = (id ?: 0L).toString(),
    url = src?.medium ?: src?.large ?: "",
    author = photographer ?: "—",
    size = "${width ?: 0}x${height ?: 0}",
    likes = if (liked == true) 1 else 0
)
