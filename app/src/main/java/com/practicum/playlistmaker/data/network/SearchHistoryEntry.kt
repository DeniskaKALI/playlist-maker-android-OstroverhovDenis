package com.practicum.playlistmaker.data.network

data class SearchHistoryEntry(
    val queryText: String,
    var count: Int = 1
)
