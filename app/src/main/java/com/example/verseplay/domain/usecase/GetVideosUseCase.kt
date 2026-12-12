package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.model.LocalVideo
import com.example.verseplay.domain.repository.VideoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetVideosUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    operator fun invoke(folderId: Long): Flow<List<LocalVideo>> {
        return repository.getVideosByFolder(folderId)
    }
}
