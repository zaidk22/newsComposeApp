package com.example.newscompose.domain.repository

import com.example.newscompose.domain.model.RadioStation
import kotlinx.coroutines.flow.Flow

interface RadioRepository {
    fun getRadioStations(): Flow<List<RadioStation>>
    suspend fun getRadioStationById(id: String): RadioStation?
}
