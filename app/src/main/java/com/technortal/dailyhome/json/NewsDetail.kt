package com.technortal.dailyhome.json

import kotlinx.serialization.Serializable

@Serializable
data class NewsDetail(
    val image: String,
    val title: String,
    val content: String,
    val breakingNews: Boolean
)


// serialization
// de serialization

// Kotlin code format ------> XML , JSON , ByteStream ,..


// Serialization
// kotlin code ----> json format

// DeSerialization
// json format-------> Kotlin code

// Kotlin serialization library