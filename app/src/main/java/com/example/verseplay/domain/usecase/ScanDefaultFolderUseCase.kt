package com.example.verseplay.domain.usecase

import com.example.verseplay.domain.repository.VideoRepository
import javax.inject.Inject

class ScanDefaultFolderUseCase @Inject constructor(
    private val repository: VideoRepository
) {
    suspend operator fun invoke() {
        repository.scanDefaultFolder()
    }
}
