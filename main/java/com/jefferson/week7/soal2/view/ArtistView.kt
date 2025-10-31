package com.jefferson.week7.soal2.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.jefferson.week7.soal2.viewmodel.ArtistViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import com.jefferson.week7.soal2.model.Album
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.jefferson.week7.R

@Composable
fun ArtistScreen(nav: NavController, vm: ArtistViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()
    Surface(color = DarkBg, modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Search row
            var query by remember { mutableStateOf("") }
            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search artist...") },
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.outlinedTextFieldColors(containerColor = Surface, focusedBorderColor = Accent, unfocusedBorderColor = Surface)
                )
                Spacer(Modifier.width(8.dp))
                Button(onClick = { if (query.isNotBlank()) vm.loadArtist(query.trim()) }, colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                    Text("Search")
                }
            }

            when {
                state.isLoading -> LoadingFull()
                state.error != null -> ErrorFull(state.error)
                state.artist != null -> {
                    val artist = state.artist!!
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        // Banner
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .padding(12.dp)
                            .background(Surface, RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncImage(
                                model = artist.banner ?: R.drawable.placeholder_artist,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().padding(8.dp),
                                contentScale = ContentScale.Crop,
                                placeholder = painterResource(R.drawable.placeholder_artist)
                            )
                        }

                        // Name and genre
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            Text(artist.name, color = TextMain, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
                            Text(artist.genre ?: "-", color = SubText)
                            Spacer(Modifier.height(8.dp))
                            Text(artist.bio ?: "", color = TextMain, maxLines = 4)
                        }

                        Spacer(Modifier.height(12.dp))

                        // Albums heading
                        Text("Albums", color = SubText, modifier = Modifier.padding(start = 16.dp, bottom = 6.dp))

                        // Grid
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            contentPadding = PaddingValues(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.heightIn(min = 200.dp)
                        ) {
                            items(state.albums) { album ->
                                AlbumCard(album = album, onClick = { nav.navigate("album/${album.id}") })
                            }
                        }
                    }
                }
                else -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Search to start", color = TextMain)
                    }
                }
            }
        }
    }
}

@Composable
fun AlbumCard(album: Album, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .height(210.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column {
            AsyncImage(
                model = album.thumb ?: R.drawable.placeholder_album,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.placeholder_album)
            )
            Spacer(Modifier.height(8.dp))
            Column(modifier = Modifier.padding(horizontal = 8.dp)) {
                Text(album.title, color = TextMain, maxLines = 1)
                Text(album.year ?: "", color = SubText, fontSize = MaterialTheme.typography.labelSmall.fontSize)
            }
        }
    }
}
