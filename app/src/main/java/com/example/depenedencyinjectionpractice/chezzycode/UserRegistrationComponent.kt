package com.example.depenedencyinjectionpractice.chezzycode

import dagger.Component

@Component(modules = [UserRepositoryModule::class, NotificationServiceModule::class])
interface UserRegistrationComponent {
    fun inject(mainActivity2: MainActivity2)
}