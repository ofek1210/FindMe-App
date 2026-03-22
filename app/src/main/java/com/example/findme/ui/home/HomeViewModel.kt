package com.example.findme.ui.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class HomeViewModel : ViewModel() {

    private val _posts = MutableStateFlow(MOCK_POSTS)
    val posts: StateFlow<List<FeedPost>> = _posts.asStateFlow()

    private val _selectedRadiusKm = MutableStateFlow(5)
    val selectedRadiusKm: StateFlow<Int> = _selectedRadiusKm.asStateFlow()

    fun setRadiusKm(km: Int) {
        _selectedRadiusKm.value = km
    }
}

private val MOCK_POSTS = listOf(
    FeedPost(
        description = "Golden Retriever, very friendly, responds to \"Max\"",
        location = "Central Park, Tel Aviv",
        timeLabel = "2 hours ago",
        isLost = true,
    ),
    FeedPost(
        description = "Tabby cat found near the market, wearing a red collar",
        location = "Carmel Market, Tel Aviv",
        timeLabel = "5 hours ago",
        isLost = false,
    ),
    FeedPost(
        description = "Small brown puppy, lost near the beach",
        location = "Gordon Beach",
        timeLabel = "1 day ago",
        isLost = true,
    ),
    FeedPost(
        description = "White fluffy dog found in the neighborhood",
        location = "Florentin, Tel Aviv",
        timeLabel = "2 days ago",
        isLost = false,
    ),
)
