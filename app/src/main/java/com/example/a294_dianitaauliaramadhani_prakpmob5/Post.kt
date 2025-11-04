package com.example.a294_dianitaauliaramadhani_prakpmob5

data class Post(
    var username: String,
    var caption: String,
    var imageUri: String? = null,
    var postImageResId: Int? = null,
    var profileImageResId: Int? = null
)

