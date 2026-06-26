package com.example.newscompose.data.repository

import com.example.newscompose.domain.model.RadioStation
import com.example.newscompose.domain.repository.RadioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RadioRepositoryImpl @Inject constructor() : RadioRepository {
    
    private val mockStations = listOf(
        RadioStation(
            id = "1",
            name = "BBC World Service",
            streamUrl = "https://stream.live.vc.bbcmedia.co.uk/bbc_world_service",
            imageUrl = "https://via.placeholder.com/150/0000FF/808080?text=BBC",
            description = "International news, analysis and information from the BBC."
        ),
        RadioStation(
            id = "2",
            name = "CNN International",
            streamUrl = "https://cnn-cnninternational-1-de.samsung.wurl.com/manifest/playlist.m3u8", // Example stream
            imageUrl = "https://via.placeholder.com/150/FF0000/FFFFFF?text=CNN",
            description = "CNN International live audio stream."
        ),
        RadioStation(
            id = "3",
            name = "NPR News",
            streamUrl = "https://npr-ice.streamguys1.com/live.mp3",
            imageUrl = "https://via.placeholder.com/150/000000/FFFFFF?text=NPR",
            description = "National Public Radio news and conversation."
        ),
        RadioStation(
            id = "4",
            name = "Jazz Radio",
            streamUrl = "https://jazz.streamr.ru/jazz-64.mp3",
            imageUrl = "https://via.placeholder.com/150/FFFF00/000000?text=Jazz",
            description = "Relaxing jazz music for reading news."
        )
    )

    override fun getRadioStations(): Flow<List<RadioStation>> = flowOf(mockStations)

    override suspend fun getRadioStationById(id: String): RadioStation? = 
        mockStations.find { it.id == id }
}
