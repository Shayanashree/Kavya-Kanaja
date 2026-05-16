package com.example.kavyakanaja.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.kavyakanaja.R
import kotlinx.coroutines.delay

data class AudioItem(
    val title: String,
    val poet: String,
    val image: Int,
    val audio: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioScreen() {

    val context = LocalContext.current

    val audioList = listOf(

        AudioItem(
            title = "ಕಲಬೇಡ ಕೊಲಬೇಡ",
            poet = "ಸರ್ವಜ್ಞ",
            image = R.drawable.kalabeda,
            audio = R.raw.kalabeda_kolabeda
        ),

        AudioItem(
            title = "ಹಚ್ಚೇವು ಕನ್ನಡದ ದೀಪ",
            poet = "ಡಿ.ಎಸ್. ಕರ್ಕಿ",
            image = R.drawable.hacchevu,
            audio = R.raw.hacchevu_kannadada_deepa
        )
    )

    var mediaPlayer by remember {
        mutableStateOf<MediaPlayer?>(null)
    }

    var currentSong by remember {
        mutableStateOf<AudioItem?>(null)
    }

    var isPlaying by remember {
        mutableStateOf(false)
    }

    var currentPosition by remember {
        mutableFloatStateOf(0f)
    }

    val duration =
        mediaPlayer?.duration ?: 0

    // Update Slider
    LaunchedEffect(isPlaying) {

        while (isPlaying) {

            currentPosition =
                mediaPlayer?.currentPosition?.toFloat()
                    ?: 0f

            delay(500)
        }
    }

    DisposableEffect(Unit) {

        onDispose {

            mediaPlayer?.release()
        }
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text("Audio Playlist")
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // Playlist
            LazyColumn(

                modifier = Modifier.weight(1f),

                contentPadding = PaddingValues(12.dp),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                items(audioList) { item ->

                    Card(

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {

                                mediaPlayer?.release()

                                mediaPlayer =
                                    MediaPlayer.create(
                                        context,
                                        item.audio
                                    )

                                mediaPlayer?.start()

                                currentSong = item
                                isPlaying = true
                            }

                    ) {

                        Row(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {

                            Image(

                                painter =
                                    painterResource(id = item.image),

                                contentDescription = item.title,

                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(
                                        MaterialTheme.shapes.medium
                                    ),

                                contentScale = ContentScale.Crop
                            )

                            Spacer(
                                modifier = Modifier.width(12.dp)
                            )

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = item.title,

                                    style =
                                        MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = item.poet
                                )
                            }

                            Icon(
                                imageVector =
                                    Icons.Default.PlayArrow,

                                contentDescription = null
                            )
                        }
                    }
                }
            }

            // Bottom Player
            currentSong?.let { song ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)

                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = song.title,

                            style =
                                MaterialTheme.typography.titleMedium
                        )

                        Text(song.poet)

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Slider(

                            value = currentPosition,

                            onValueChange = { value ->

                                currentPosition = value

                                mediaPlayer?.seekTo(
                                    value.toInt()
                                )
                            },

                            valueRange =
                                0f..duration.toFloat()
                        )

                        Row(
                            modifier =
                                Modifier.fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(
                                formatTime(
                                    currentPosition.toInt()
                                )
                            )

                            Text(
                                formatTime(duration)
                            )
                        }

                        Row(

                            modifier =
                                Modifier.fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.SpaceEvenly,

                            verticalAlignment =
                                Alignment.CenterVertically

                        ) {

                            // Backward
                            IconButton(

                                onClick = {

                                    mediaPlayer?.seekTo(
                                        (
                                                mediaPlayer?.currentPosition
                                                    ?: 0
                                                ) - 5000
                                    )
                                }

                            ) {

                                Icon(
                                    Icons.Default.FastRewind,
                                    contentDescription = null
                                )
                            }

                            // Play Pause
                            IconButton(

                                onClick = {

                                    if (mediaPlayer?.isPlaying == true) {

                                        mediaPlayer?.pause()
                                        isPlaying = false

                                    } else {

                                        mediaPlayer?.start()
                                        isPlaying = true
                                    }
                                }

                            ) {

                                Icon(

                                    if (isPlaying)
                                        Icons.Default.Pause
                                    else
                                        Icons.Default.PlayArrow,

                                    contentDescription = null
                                )
                            }

                            // Forward
                            IconButton(

                                onClick = {

                                    mediaPlayer?.seekTo(
                                        (
                                                mediaPlayer?.currentPosition
                                                    ?: 0
                                                ) + 5000
                                    )
                                }

                            ) {

                                Icon(
                                    Icons.Default.FastForward,
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formatTime(ms: Int): String {

    val minutes =
        (ms / 1000) / 60

    val seconds =
        (ms / 1000) % 60

    return "%02d:%02d".format(
        minutes,
        seconds
    )
}