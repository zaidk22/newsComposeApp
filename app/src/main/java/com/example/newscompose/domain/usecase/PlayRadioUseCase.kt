package com.example.newscompose.domain.usecase

import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.session.MediaController
import com.example.newscompose.domain.model.RadioStation
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import javax.inject.Inject

class PlayRadioUseCase @Inject constructor(
    private val controllerFuture: ListenableFuture<MediaController>
) {
    operator fun invoke(station: RadioStation) {
        controllerFuture.addListener({
            val controller = controllerFuture.get()
            val mediaMetadata = MediaMetadata.Builder()
                .setTitle(station.name)
                .setArtist("Radio Station")
                .setDisplayTitle(station.name)
                .setArtworkUri(android.net.Uri.parse(station.imageUrl))
                .build()

            val mediaItem = MediaItem.Builder()
                .setMediaId(station.id)
                .setUri(station.streamUrl)
                .setMediaMetadata(mediaMetadata)
                .build()

            controller.setMediaItem(mediaItem)
            controller.prepare()
            controller.play()
        }, MoreExecutors.directExecutor())
    }
}

