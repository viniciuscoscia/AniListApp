package com.viniciuscoscia.anilistapp.domain.model

data class BrowseMedia(
    val id: String,
    val title: MediaTitle,
    val coverImage: MediaCoverImage,
    val averageScore: Int,
)
