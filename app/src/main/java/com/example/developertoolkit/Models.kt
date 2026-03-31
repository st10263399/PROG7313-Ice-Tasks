package com.example.developertoolkit

class Models {
    data class DevLink(
        val title: String,
        val url: String,
        val category: String
    )

    data class DevNote(
        val id: Int,
        val content: String
    )
}