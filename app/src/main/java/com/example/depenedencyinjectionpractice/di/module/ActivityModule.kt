package com.example.depenedencyinjectionpractice.di.module

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.depenedencyinjectionpractice.data.repository.TopHeadlineRepository
import com.example.depenedencyinjectionpractice.di.ActivityContext
import com.example.depenedencyinjectionpractice.ui.base.ViewModelProviderFactory
import com.example.depenedencyinjectionpractice.ui.topheadline.TopHeadlineViewModel
import com.example.newsappselfpractice.ui.topheadline.TopHeadlineAdapter
import dagger.Module
import dagger.Provides

@Module
class ActivityModule(private val activity : AppCompatActivity) {

    @ActivityContext
    @Provides
    fun provideContext() : Context{
        return activity
    }

    @Provides
    fun provideNewsListViewModel(topHeadlineRepository: TopHeadlineRepository) : TopHeadlineViewModel {
        return ViewModelProvider(
            activity,
            ViewModelProviderFactory(TopHeadlineViewModel::class) {
                TopHeadlineViewModel(topHeadlineRepository)
            })[TopHeadlineViewModel::class.java]
    }

    @Provides
    fun provideTopHeadlineAdapter()  = TopHeadlineAdapter(ArrayList())
}