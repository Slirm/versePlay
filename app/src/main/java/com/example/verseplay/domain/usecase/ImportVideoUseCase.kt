package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.model.LocalVideo
import com.example.verseplay.domain.repository.VideoRepository
import javax.inject.Inject

class ImportVideoUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    suspend operator fun invoke(video: LocalVideo) {
        repository.addVideosIfAbsent(listOf(video))
    }

    suspend fun existingUris(uris: List<String>): Set<String> = repository.getExistingVideoUris(uris)

    suspend fun importBatch(videos: List<LocalVideo>): Int = repository.addVideosIfAbsent(videos)

    suspend fun exists(uri: String): Boolean {
        return repository.getVideoByUri(uri) != null
    }
}
