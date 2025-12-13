package com.example.depenedencyinjectionpractice.di.component


import com.example.depenedencyinjectionpractice.di.ActivityScope
import com.example.depenedencyinjectionpractice.di.module.ActivityModule
import com.example.depenedencyinjectionpractice.ui.topheadline.TopHeadlineActivity
import dagger.Component

@ActivityScope
@Component(dependencies = [ApplicationComponent::class],modules = [ActivityModule::class])
interface ActivityComponent {
    fun inject(activity: TopHeadlineActivity)
}