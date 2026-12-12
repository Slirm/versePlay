package com.example.verseplay

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.decode.VideoFrameDecoder
import com.example.verseplay.data.storage.VideoThumbnail
import com.example.verseplay.data.storage.VideoThumbnailFetcherFactory
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class VersePlayApp : Application(), ImageLoaderFactory {
    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .components {
                add(VideoThumbnail.Keyer)
                add(VideoThumbnailFetcherFactory(this@VersePlayApp))
                add(VideoFrameDecoder.Factory())
            }
            .crossfade(true)
            .build()
    }
}
