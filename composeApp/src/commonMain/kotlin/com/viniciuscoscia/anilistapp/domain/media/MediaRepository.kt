package com.viniciuscoscia.anilistapp.domain.media

import com.viniciuscoscia.anilistapp.domain.model.BrowseMedia

interface MediaRepository {
    suspend fun fetchBrowseMediaTrendingAnimes(): List<BrowseMedia>
}