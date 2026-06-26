package com.example.newscompose.domain.usecase

import com.example.newscompose.domain.repository.UserSettingsRepository
import javax.inject.Inject

class GetDarkModeUseCase @Inject constructor(
    private val repository: UserSettingsRepository
) {
    operator fun invoke() = repository.isDarkMode()
}

class SetDarkModeUseCase @Inject constructor(
    private val repository: UserSettingsRepository
) {
    suspend operator fun invoke(isDark: Boolean) = repository.setDarkMode(isDark)
}

class GetLanguageUseCase @Inject constructor(
    private val repository: UserSettingsRepository
) {
    operator fun invoke() = repository.getLanguage()
}

class SetLanguageUseCase @Inject constructor(
    private val repository: UserSettingsRepository
) {
    suspend operator fun invoke(languageCode: String) = repository.setLanguage(languageCode)
}
