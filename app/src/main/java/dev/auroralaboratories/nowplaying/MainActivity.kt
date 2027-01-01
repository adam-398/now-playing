package dev.auroralaboratories.nowplaying

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.auroralaboratories.nowplaying.data.NowPlayingRepository
import dev.auroralaboratories.nowplaying.data.NowPlayingViewModel
import dev.auroralaboratories.nowplaying.ui.theme.NowPlayingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NowPlayingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val viewModel: NowPlayingViewModel = viewModel()

                    val spotifyData by viewModel.spotifyData.collectAsState()
                    val audibleData by viewModel.audibleData.collectAsState()

                    Text(
                        text = spotifyData?.title?: "No data",
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}
