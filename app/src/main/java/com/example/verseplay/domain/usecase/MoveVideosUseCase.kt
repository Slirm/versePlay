package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.repository.VideoRepository
import javax.inject.Inject

class MoveVideosUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    suspend operator fun invoke(videoIds: List<Long>, targetFolderId: Long): Int {
        if (videoIds.isEmpty()) return 0
        return repository.moveVideos(videoIds, targetFolderId)
    }
}
