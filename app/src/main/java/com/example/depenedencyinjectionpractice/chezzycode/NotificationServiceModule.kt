package com.example.depenedencyinjectionpractice.chezzycode

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named


@Module
@InstallIn(SingletonComponent::class)
class NotificationServiceModule {

    @MessageQualifier
    @Provides
    fun getMessageService() : NotificationService{
        return MessageService()
    }

    @Named("email")
    @Provides
    fun getEmailService() : NotificationService{
        return EmailService()
    }
}