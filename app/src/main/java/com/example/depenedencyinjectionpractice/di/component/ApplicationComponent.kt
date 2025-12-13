package com.example.depenedencyinjectionpractice.di.component


import com.example.depenedencyinjectionpractice.NewsApplication
import com.example.depenedencyinjectionpractice.data.repository.TopHeadlineRepository
import com.example.depenedencyinjectionpractice.di.module.ApplicationModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application: NewsApplication)

    fun getExposeTopHeadlineRepository() : TopHeadlineRepository
}