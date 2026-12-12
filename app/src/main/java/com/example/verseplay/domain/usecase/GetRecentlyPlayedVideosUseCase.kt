package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.model.LocalVideo
import com.example.verseplay.domain.repository.VideoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRecentlyPlayedVideosUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    operator fun invoke(): Flow<List<LocalVideo>> {
        return repository.getRecentlyPlayedVideos()
    }
}
