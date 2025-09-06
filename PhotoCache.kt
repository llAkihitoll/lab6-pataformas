package com.example.lab6

import java.util.concurrent.ConcurrentHashMap

object PhotoCache {
    private val map = ConcurrentHashMap<String, Photo>()
    fun putAll(list: List<Photo>) { list.forEach { if (it.id.isNotEmpty()) map[it.id] = it } }
    fun get(id: String): Photo? = map[id]
    fun clear() = map.clear()
}
