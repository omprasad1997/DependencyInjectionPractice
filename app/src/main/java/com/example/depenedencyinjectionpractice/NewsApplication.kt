package com.example.depenedencyinjectionpractice

import android.app.Application
import com.example.depenedencyinjectionpractice.di.component.ApplicationComponent
import com.example.depenedencyinjectionpractice.di.component.DaggerApplicationComponent
import com.example.depenedencyinjectionpractice.di.module.ApplicationModule

class NewsApplication : Application() {
    lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        injectDependencies()
    }

    private fun injectDependencies() {
        applicationComponent = DaggerApplicationComponent
            .builder()
            .applicationModule(ApplicationModule(this))
            .build()

        applicationComponent.inject(this)
    }
}