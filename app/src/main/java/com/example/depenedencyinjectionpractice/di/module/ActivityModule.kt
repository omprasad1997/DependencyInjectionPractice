package com.example.depenedencyinjectionpractice.di.module

import com.example.newsappselfpractice.ui.topheadline.TopHeadlineAdapter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent

// 1. Tell Hilt to install this module into the ActivityComponent
@InstallIn(ActivityComponent::class)
@Module
class ActivityModule() {
    @Provides
    fun provideTopHeadlineAdapter()  = TopHeadlineAdapter(ArrayList())
}