package com.example.verseplay.presentation.recent

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.verseplay.domain.model.LocalVideo
import com.example.verseplay.domain.usecase.GetRecentlyPlayedVideosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class RecentViewModel @Inject constructor(
    getRecentlyPlayedVideosUseCase: GetRecentlyPlayedVideosUseCase
) : ViewModel() {
    val videos: StateFlow<List<LocalVideo>> = getRecentlyPlayedVideosUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
