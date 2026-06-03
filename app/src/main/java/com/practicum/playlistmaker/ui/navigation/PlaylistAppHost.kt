package com.practicum.playlistmaker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.practicum.playlistmaker.data.network.TrackApp
import com.practicum.playlistmaker.ui.favorites.FavoritesAppScreen
import com.practicum.playlistmaker.ui.main.MainAppMenuScreen
import com.practicum.playlistmaker.ui.player.PlayerAppScreen
import com.practicum.playlistmaker.ui.playlist.CreatePlaylistAppScreen
import com.practicum.playlistmaker.ui.playlist.PlaylistAppScreen
import com.practicum.playlistmaker.ui.playlist.PlaylistAppViewModel
import com.practicum.playlistmaker.ui.playlist.PlaylistsAppScreen
import com.practicum.playlistmaker.ui.playlist.PlaylistsAppViewModel
import com.practicum.playlistmaker.ui.search.SearchAppScreen
import com.practicum.playlistmaker.ui.search.SearchAppViewModel
import com.practicum.playlistmaker.ui.settings.SettingsAppScreen

@Composable
fun PlaylistAppHost(
    startDestination: String = AppRoute.MAIN_MENU,
    navController: NavHostController = rememberNavController(),
    searchAppViewModel: SearchAppViewModel,
    playlistsAppViewModel: PlaylistsAppViewModel,
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
) {
    val modifier = Modifier
    val context = LocalContext.current

    fun openPlayer(track: TrackApp) {
        PlayerAppNavigationArgs.pendingTrack = track
        navController.navigate(AppRoute.PLAYER)
    }

    NavHost(navController, startDestination) {
        composable(route = AppRoute.MAIN_MENU) {
            MainAppMenuScreen(
                onSearchClick = { navController.navigate(AppRoute.SEARCH) },
                onSettingsClick = { navController.navigate(AppRoute.SETTINGS) },
                onPlaylistsClick = { navController.navigate(AppRoute.PLAYLISTS) },
                onFavoritesClick = { navController.navigate(AppRoute.FAVORITES) },
            )
        }
        composable(route = AppRoute.SEARCH) {
            SearchAppScreen(
                modifier = modifier,
                searchAppViewModel = searchAppViewModel,
                onTrackClick = { track -> openPlayer(track) },
                onBackClick = {
                    searchAppViewModel.clearSearch()
                    navController.popBackStack()
                },
            )
        }
        composable(route = AppRoute.SETTINGS) {
            SettingsAppScreen(
                onBackClick = { navController.popBackStack() },
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
            )
        }
        composable(route = AppRoute.PLAYLISTS) {
            PlaylistsAppScreen(
                modifier = modifier,
                playlistsAppViewModel = playlistsAppViewModel,
                addNewPlaylist = { navController.navigate(AppRoute.CREATE_PLAYLIST) },
                navigateToPlaylist = { playlistId ->
                    navController.navigate(AppRoute.playlistDetail(playlistId))
                },
                navigateBack = { navController.popBackStack() },
            )
        }
        composable(route = AppRoute.FAVORITES) {
            FavoritesAppScreen(
                modifier = modifier,
                playlistsAppViewModel = playlistsAppViewModel,
                onTrackClick = { track -> openPlayer(track) },
                navigateBack = { navController.popBackStack() },
            )
        }
        composable(route = AppRoute.CREATE_PLAYLIST) {
            CreatePlaylistAppScreen(
                modifier = modifier,
                playlistsAppViewModel = playlistsAppViewModel,
                navigateBack = { navController.popBackStack() },
            )
        }
        composable(
            route = "${AppRoute.PLAYLIST_SCREEN}/{playlistId}",
            arguments = listOf(
                navArgument("playlistId") {
                    type = NavType.LongType
                },
            ),
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            val playlistViewModel: PlaylistAppViewModel = viewModel(
                key = "playlist_$playlistId",
                factory = PlaylistAppViewModel.appFactory(playlistId, context),
            )
            PlaylistAppScreen(
                modifier = modifier,
                playlistViewModel = playlistViewModel,
                playlistsAppViewModel = playlistsAppViewModel,
                onTrackClick = { track -> openPlayer(track) },
                navigateBack = { navController.popBackStack() },
            )
        }
        composable(route = AppRoute.PLAYER) {
            PlayerAppScreen(
                modifier = modifier,
                playlistsAppViewModel = playlistsAppViewModel,
                navigateBack = { navController.popBackStack() },
            )
        }
    }
}
