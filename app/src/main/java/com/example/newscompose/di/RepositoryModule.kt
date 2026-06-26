package com.example.newscompose.di

import com.example.newscompose.data.repository.AuthRepositoryImpl
import com.example.newscompose.data.repository.NewsRepositoryImpl
import com.example.newscompose.data.repository.RadioRepositoryImpl
import com.example.newscompose.data.repository.UserSettingsRepositoryImpl
import com.example.newscompose.domain.repository.AuthRepository
import com.example.newscompose.domain.repository.NewsRepository
import com.example.newscompose.domain.repository.RadioRepository
import com.example.newscompose.domain.repository.UserSettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindNewsRepository(
        newsRepositoryImpl: NewsRepositoryImpl
    ): NewsRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindRadioRepository(
        radioRepositoryImpl: RadioRepositoryImpl
    ): RadioRepository

    @Binds
    @Singleton
    abstract fun bindUserSettingsRepository(
        userSettingsRepositoryImpl: UserSettingsRepositoryImpl
    ): UserSettingsRepository
}
