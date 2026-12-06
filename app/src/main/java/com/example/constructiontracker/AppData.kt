package com.example.constructiontracker




import android.content.Context
import java.io.File

object AppData {

    lateinit var placedMarks: PMMemory
        private set

    fun initialize(context: Context) {
        val file = File(
            context.filesDir,
            "place_list.json"
        )

        placedMarks = PMMemory(file)
    }
}
