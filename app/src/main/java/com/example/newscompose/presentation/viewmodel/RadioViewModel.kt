package com.example.newscompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import com.example.newscompose.domain.model.RadioStation
import com.example.newscompose.domain.usecase.GetRadioStationsUseCase
import com.example.newscompose.domain.usecase.PlayRadioUseCase
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RadioUiState(
    val stations: List<RadioStation> = emptyList(),
    val currentStation: RadioStation? = null,
    val isPlaying: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class RadioViewModel @Inject constructor(
    private val getRadioStationsUseCase: GetRadioStationsUseCase,
    private val playRadioUseCase: PlayRadioUseCase,
    private val controllerFuture: ListenableFuture<MediaController>
) : ViewModel() {

    private val _uiState = MutableStateFlow(RadioUiState())
    val uiState: StateFlow<RadioUiState> = _uiState.asStateFlow()

    private var mediaController: MediaController? = null

    private val playerListener = object : Player.Listener {
        override fun onIsPlayingChanged(isPlaying: Boolean) {
            _uiState.update { it.copy(isPlaying = isPlaying) }
        }

        override fun onPlaybackStateChanged(playbackState: Int) {
            _uiState.update { 
                it.copy(isLoading = playbackState == Player.STATE_BUFFERING) 
            }
        }

        override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
            val currentStation = _uiState.value.stations.find { it.id == mediaItem?.mediaId }
            _uiState.update { it.copy(currentStation = currentStation) }
        }
    }

    init {
        controllerFuture.addListener({
            mediaController = controllerFuture.get()
            mediaController?.addListener(playerListener)
            
            // Sync initial state
            _uiState.update { 
                it.copy(
                    isPlaying = mediaController?.isPlaying ?: false,
                    currentStation = it.stations.find { s -> s.id == mediaController?.currentMediaItem?.mediaId }
                )
            }
        }, MoreExecutors.directExecutor())
        
        loadStations()
    }

    private fun loadStations() {
        viewModelScope.launch {
            getRadioStationsUseCase().collect { stations ->
                _uiState.update { state ->
                    state.copy(
                        stations = stations,
                        currentStation = stations.find { it.id == mediaController?.currentMediaItem?.mediaId }
                    )
                }
            }
        }
    }

    fun togglePlay(station: RadioStation) {
        val controller = mediaController ?: return
        
        if (_uiState.value.currentStation?.id == station.id) {
            if (controller.isPlaying) {
                controller.pause()
            } else {
                controller.play()
            }
        } else {
            playRadioUseCase(station)
        }
    }

    fun stopPlayback() {
        mediaController?.stop()
    }

    override fun onCleared() {
        super.onCleared()
        mediaController?.removeListener(playerListener)
        // We don't release the controller here as it's a singleton future, 
        // but in a more complex app we might manage controller lifecycle better.
    }
}
