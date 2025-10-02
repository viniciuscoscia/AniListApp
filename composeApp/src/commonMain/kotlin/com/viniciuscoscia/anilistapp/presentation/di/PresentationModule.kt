package com.viniciuscoscia.anilistapp.presentation.di

import com.viniciuscoscia.anilistapp.presentation.screen.browse.BrowseScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::BrowseScreenViewModel)
}