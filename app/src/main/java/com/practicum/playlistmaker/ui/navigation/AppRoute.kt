package com.practicum.playlistmaker.ui.navigation

object AppRoute {
    const val MAIN_MENU = "main_menu"
    const val SEARCH = "search"
    const val SETTINGS = "settings"
    const val PLAYLISTS = "playlists"
    const val FAVORITES = "favorites"
    const val CREATE_PLAYLIST = "create_playlist"
    const val PLAYLIST_SCREEN = "playlist_screen"
    const val PLAYER = "player"

    fun playlistDetail(playlistId: Long) = "$PLAYLIST_SCREEN/$playlistId"
}
