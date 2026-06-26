package com.example.newscompose.domain.usecase

import com.example.newscompose.domain.model.RadioStation
import com.example.newscompose.domain.repository.RadioRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRadioStationsUseCase @Inject constructor(
    private val repository: RadioRepository
) {
    operator fun invoke(): Flow<List<RadioStation>> = repository.getRadioStations()
}
