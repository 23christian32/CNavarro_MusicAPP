package com.example.cnavarro_musicapp

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Album(
    @SerializedName("id", alternate = ["_id"])
    val id: String,
    val title: String,
    val artist: String,
    val image: String,
    val description: String? = null
)

@Serializable
data class AlbumDetail(
    @SerializedName("id", alternate = ["_id"])
    val id: String,
    val title: String,
    val artist: String,
    val image: String,
    val description: String
)
