package com.example.constructiontracker

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import java.io.File
import java.util.concurrent.atomic.AtomicLong

class PMMemory(private val file: File) {
    private val placemarks = ArrayList<PMConstructionData>()
    private val lastId = AtomicLong(0L)

    private val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()

    fun findAll(): List<PMConstructionData> {
        return placemarks
    }

    fun create(placemark: PMConstructionData) {
        placemark.validate()
        placemark.id = lastId.incrementAndGet()
        placemarks.add(placemark)
        save()
    }

    fun update(placemark: PMConstructionData): Boolean {
        placemark.validate()
        val foundPlacemark = findOne(placemark.id)
        return if (foundPlacemark != null) {
            foundPlacemark.title = placemark.title
            foundPlacemark.desc = placemark.desc
            foundPlacemark.eircode = placemark.eircode
            foundPlacemark.x = placemark.x
            foundPlacemark.y = placemark.y
            foundPlacemark.imageUri = placemark.imageUri
            save()
            true
        } else {
            false
        }
    }

    fun delete(id: Long): Boolean {
        val foundPlacemark = findOne(id)
        return if (foundPlacemark != null) {
            placemarks.remove(foundPlacemark)
            save()
            true
        } else {
            false
        }
    }

    fun findOne(id: Long): PMConstructionData? {
        return placemarks.find { p -> p.id == id }
    }

    private fun load() {
        if (!file.exists()) return

        val type = object : TypeToken<ArrayList<PMConstructionData>>() {}.type

        val loaded: ArrayList<PMConstructionData> =
            gson.fromJson(file.readText(), type) ?: arrayListOf()

        placemarks.clear()
        placemarks.addAll(loaded)

        lastId.set(placemarks.maxOfOrNull { it.id } ?: 0L)
    }

    init {
        load()
    }

    private fun save() {
        file.parentFile?.mkdirs()
        file.writeText(gson.toJson(placemarks))
    }
}