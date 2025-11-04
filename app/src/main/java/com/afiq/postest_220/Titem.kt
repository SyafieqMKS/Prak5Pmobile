package com.afiq.postest_220

import android.net.Uri

data class Titem(
    val username: String,
    val profileImage: Int,
    val postImage: Int,
    val caption: String,
    val postImageUri: Uri? = null
)