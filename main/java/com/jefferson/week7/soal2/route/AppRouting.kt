package com.jefferson.week7.soal2.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jefferson.week7.soal2.view.ArtistScreen
import com.jefferson.week7.soal2.view.AlbumDetailScreen
import com.jefferson.week7.soal2.viewmodel.ArtistViewModel
import com.jefferson.week7.soal2.viewmodel.AlbumDetailViewModel

enum class Screen(val route: String) {
    Artist("artist"),
    AlbumDetail("album_detail")
}

@Composable
fun AppNavHost(navController: androidx.navigation.NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Artist.route) {

        // Artist Page
        composable(Screen.Artist.route) {
            val artistVM: ArtistViewModel = viewModel()
            ArtistScreen(
                viewModel = artistVM,
                onAlbumClick = { albumId ->
                    navController.navigate("${Screen.AlbumDetail.route}/$albumId")
                }
            )
        }

        // Album Detail Page (with albumId param)
        composable("${Screen.AlbumDetail.route}/{albumId}") { backStackEntry ->
            val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
            val albumVM: AlbumDetailViewModel = viewModel()

            AlbumDetailScreen(
                viewModel = albumVM,
                albumId = albumId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun AppNavHostPreview() {
    val navController = rememberNavController()
    AppNavHost(navController = navController)
}
