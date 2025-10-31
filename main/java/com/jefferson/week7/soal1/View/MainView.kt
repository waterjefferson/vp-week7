package com.jefferson.week7.soal1.View

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview
import com.jefferson.week7.R
import com.jefferson.week7.soal1.model.Weather
import com.jefferson.week7.soal1.ViewModel.WeatherViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherAppScreen(apiKey: String, vm: WeatherViewModel = viewModel()) {
    var city by remember { mutableStateOf(TextFieldValue("")) }
    val uiState by vm.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Background placeholder image
        Image(
            painter = painterResource(id = R.drawable.bg_starry),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column {
            // Search bar (fixed at top)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = city,
                    onValueChange = { city = it },
                    placeholder = { Text("Enter city name...") },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    colors = TextFieldDefaults.textFieldColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(Modifier.width(8.dp))
                Button(onClick = {
                    if (city.text.isNotBlank()) {
                        vm.fetchWeather(city.text, apiKey)
                    }
                }) {
                    Text("Search")
                }
            }

            // Scrollable content (LazyColumn)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                item {
                    when {
                        uiState.isLoading -> {
                            Box(modifier = Modifier
                                .fillParentMaxSize()
                                .padding(top = 120.dp),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        uiState.errorMessage != null -> {
                            ErrorScreen(text = uiState.errorMessage!!)
                        }
                        uiState.weather != null -> {
                            WeatherContent(uiState.weather!!)
                        }
                        else -> {
                            InitialScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InitialScreen() {
    Column(
        modifier = Modifier
            .padding(top = 120.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.icon_search), contentDescription = null)
        Spacer(Modifier.height(12.dp))
        Text("Search for a city to get started", fontSize = 16.sp)
    }
}

@Composable
fun ErrorScreen(text: String) {
    Column(
        modifier = Modifier
            .padding(top = 120.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.icon_error), contentDescription = null)
        Spacer(Modifier.height(8.dp))
        Text("Oops! Something went wrong", fontSize = 18.sp, color = Color.White)
        Spacer(Modifier.height(6.dp))
        Text("HTTP 404 Not Found", fontSize = 14.sp, color = Color.White)
    }
}

@Composable
fun WeatherContent(data: Weather) {
    val pandaRes = when (data.mainCondition.lowercase(Locale.ROOT)) {
        "clear" -> R.drawable.panda_clear
        "clouds" -> R.drawable.panda_cloud
        "rain" -> R.drawable.panda_rain
        else -> R.drawable.panda_clear
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // City and date
        Text(data.cityName, fontSize = 20.sp, color = Color.White)
        Text(formatTimestamp(System.currentTimeMillis()), fontSize = 14.sp, color = Color.White)
        Spacer(Modifier.height(18.dp))

        // Condition + temp + panda
        Text(
            text = data.mainCondition.replaceFirstChar { it.uppercase() },
            fontSize = 22.sp,
            modifier = Modifier.padding(bottom = 4.dp),
            color = Color.White
        )
        Text(
            text = "${data.tempCelsius.toInt()}°C",
            fontSize = 56.sp,
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )
        Spacer(Modifier.height(12.dp))
        Image(painter = painterResource(id = pandaRes), contentDescription = null, modifier = Modifier.size(140.dp))
        Spacer(Modifier.height(20.dp))

        // Stats grid (simple row of info boxes)
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            SmallInfoBox(title = "HUMIDITY", value = "${data.humidity}%")
            SmallInfoBox(title = "WIND", value = "${data.windSpeed} km/h")
            SmallInfoBox(title = "FEELS LIKE", value = "${data.feelsLike.toInt()}°C")
        }

        Spacer(Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            SmallInfoBox(title = "PRESSURE", value = "${data.pressure} hPa")
            SmallInfoBox(title = "SUNRISE", value = epochToTime(data.sunrise))
            SmallInfoBox(title = "SUNSET", value = epochToTime(data.sunset))
        }

        Spacer(Modifier.height(60.dp))
    }
}

@Composable
fun SmallInfoBox(title: String, value: String) {
    Card(
        modifier = Modifier
            .width(100.dp)
            .height(70.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(6.dp)
        ) {
            Text(title, fontSize = 10.sp)
            Spacer(Modifier.height(4.dp))
            Text(value, fontSize = 16.sp)
        }
    }
}


private fun epochToTime(epochSeconds: Long): String {
    return try {
        val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
        sdf.format(Date(epochSeconds * 1000))
    } catch (e: Exception) {
        "-"
    }
}

private fun formatTimestamp(timeMillis: Long): String {
    val sdf = SimpleDateFormat("MMMM dd", Locale.getDefault())
    return sdf.format(Date(timeMillis))
}
