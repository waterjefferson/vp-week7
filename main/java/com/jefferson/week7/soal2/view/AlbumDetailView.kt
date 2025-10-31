package com.jefferson.week7.soal2.view.album

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.jefferson.week7.soal2.view.ArtistScreen

@Composable
fun AlbumDetailScreen(nav: NavController, albumId: String, vm: AlbumDetailViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    LaunchedEffect(Unit) { vm.loadAlbum(albumId) }
    val state = vm.state.collectAsState().value

    Column(
        Modifier
            .fillMaxSize()
            .background(RetroBG)
            .padding(16.dp)
    ) {

        when {
            state.isLoading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                CircularProgressIndicator(color = RetroAccent)
            }

            state.error.isNotEmpty() -> Text(state.error, color = RetroAccent)

            else -> {
                state.album?.let { album ->
                    Image(
                        painter = rememberAsyncImagePainter(album.strAlbumThumb),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(MaterialTheme.shapes.medium),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(album.strAlbum ?: "", color = RetroText)
                    Text("Released: ${album.intYearReleased}", color = RetroAccent)
                    Text(album.strGenre ?: "", color = RetroAccent)

                    Spacer(Modifier.height(10.dp))
                    Text(album.strDescriptionEN ?: "", color = RetroText, maxLines = 5)

                    Spacer(Modifier.height(16.dp))
                    Text("Tracks", color = RetroText)

                    LazyColumn {
                        items(state.tracks ?: emptyList()) { track ->
                            Text("• ${track.strTrack}", color = RetroText, modifier = Modifier.padding(4.dp))
                        }
                    }
                }
            }
        }
    }
}
