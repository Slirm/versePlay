package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.model.DeleteVideosResult
import com.example.verseplay.domain.model.LocalVideo
import com.example.verseplay.domain.repository.VideoRepository
import javax.inject.Inject

class DeleteVideosUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    suspend operator fun invoke(videos: List<LocalVideo>, deleteSourceFiles: Boolean = false): DeleteVideosResult {
        return repository.deleteVideos(videos, deleteSourceFiles)
    }
}
