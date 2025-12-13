package com.example.depenedencyinjectionpractice.di.module

import android.content.Context
import com.example.depenedencyinjectionpractice.NewsApplication
import com.example.depenedencyinjectionpractice.data.api.NetworkService
import com.example.depenedencyinjectionpractice.di.ApplicationContext
import com.example.depenedencyinjectionpractice.di.BaseUrl
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
class ApplicationModule(private val application: NewsApplication) {

    @ApplicationContext
    @Provides
    fun provideContext() : Context {
        return application
    }

    @BaseUrl
    @Provides
    fun baseUrl() : String = "https://newsapi.org/v2/"

    @Singleton
    @Provides
    fun provideGsonConvertorFactory() : GsonConverterFactory = GsonConverterFactory.create()

    @Singleton
    @Provides
    fun provideNetWorkService(
        @BaseUrl baseUrl :String,
        gsonConverterFactory: GsonConverterFactory
    ) : NetworkService {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(gsonConverterFactory)
            .build()
            .create(NetworkService::class.java)
    }
}