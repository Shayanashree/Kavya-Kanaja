package com.kavyakanaja.app.models

data class WordMeaning(
    val word: String,
    val meaning: String
)

data class Poem(
    val id: String,
    val title: String,
    val author: String,
    val text: String,
    val bhavartha: String,
    val meanings: List<WordMeaning>,
    val poetBio: String
)
