package com.practicum.playlistmaker.data.dto

data class SearchHistoryEntryDto(
    val queryText: String,
    var count: Int = 1
)
