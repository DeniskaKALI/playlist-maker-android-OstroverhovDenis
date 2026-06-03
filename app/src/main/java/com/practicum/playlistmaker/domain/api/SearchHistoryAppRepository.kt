package com.practicum.playlistmaker.domain.api

import com.practicum.playlistmaker.data.network.SearchHistoryEntry

interface SearchHistoryAppRepository {

    suspend fun getHistoryRequests(): List<String>

    fun addToHistory(entry: SearchHistoryEntry)
}
