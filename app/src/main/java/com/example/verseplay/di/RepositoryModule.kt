package com.example.verseplay.di

import android.app.Application
import com.example.verseplay.data.local.dao.FolderDao
import com.example.verseplay.data.local.dao.VideoDao
import com.example.verseplay.data.repository.VideoRepositoryImpl
import com.example.verseplay.domain.repository.VideoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideVideoRepository(
        videoDao: VideoDao,
        folderDao: FolderDao,
        app: Application
    ): VideoRepository {
        return VideoRepositoryImpl(videoDao, folderDao, app)
    }
}
