package com.technortal.dailyhome.json

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsDetail(
    val title: String,
    val content: String,
    @SerialName("breaking_news")
    val breakingNews: Boolean,
    @SerialName("image")
    val newsImage: String,
    val header: String?
)


// serialization
// de serialization

// Kotlin code format ------> XML , JSON , ByteStream ,..


// Serialization
// kotlin code ----> json format

// DeSerialization
// json format-------> Kotlin code

// Kotlin serialization library