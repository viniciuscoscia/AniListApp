package com.viniciuscoscia.anilistapp

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.viniciuscoscia.anilistapp.presentation.theme.AniListAppTheme
import com.viniciuscoscia.anilistapp.presentation.screen.browse.BrowseMediaScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    Surface(
        modifier = Modifier.fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        AniListAppTheme {
            BrowseMediaScreen()
        }
    }
}