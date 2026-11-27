package fr.esgi.campus.data

data class Event (
    val id: Int,
    val title: String,
    val category: String,
    val location: String?,
    val capacity: Int,
    val description: String = "",
)