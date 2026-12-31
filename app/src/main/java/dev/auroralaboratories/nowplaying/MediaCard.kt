package dev.auroralaboratories.nowplaying

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.PauseCircleOutline
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.auroralaboratories.nowplaying.ui.theme.NowPlayingTheme


/**
 * MediaCard is a composable function that displays a media card with the given parameters.
 * @param source The source of the media.
 * @param title The title of the media.
 * @param subTitle The subtitle of the media.
 * @param artworkBitMap The artwork of the media.
 * @param isPlaying Whether the media is currently playing.
 * @param progress The progress of the media.
 * @param expanded Whether the card is expanded.
 * @param onClick The action to perform when the card is clicked.
 * @param onPlayPause The action to perform when the play/pause button is clicked.
 * @param onSkipPrevious The action to perform when the skip previous button is clicked.
 * @param onSkipNext The action to perform when the skip next button is clicked.
 * @param onRewind The action to perform when the rewind button is clicked.
 * @param onFastForward The action to perform when the fast forward button is clicked.
 * @param modifier The modifier to apply to the composable.
 * @param supportingText The supporting text of the card.
 */
@Composable
fun MediaCard(
    source: String,
    title: String,
    expanded: Boolean,
    onClick: () -> Unit,
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    subTitle: String? = null,
    supportingText: String? = null,
    artworkBitMap: Bitmap? = null,
    progress: Float? = null,
    onPlayPause: (() -> Unit)? = null,
    onSkipPrevious: (() -> Unit)? = null,
    onSkipNext: (() -> Unit)? = null,
    onRewind: (() -> Unit)? = null,
    onFastForward: (() -> Unit)? = null,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        )
    ) {
        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = source,
                    style = MaterialTheme.typography.labelLarge,
                )
                if (artworkBitMap != null) {
                    androidx.compose.foundation.Image(
                        bitmap = artworkBitMap.asImageBitmap(),
                        contentDescription = "Artwork",
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(12.dp))
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Gray)
                    )
                }
                Text(
                    text = title,
                    maxLines = 1,
                    modifier = Modifier.basicMarquee(),
                    style = MaterialTheme.typography.titleLarge,
                )
                if (subTitle != null) {
                    Text(
                        text = subTitle,
                        maxLines = 1,
                        modifier = Modifier.basicMarquee(),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                if (supportingText != null) {
                    Text(
                        text = supportingText,
                        maxLines = 1,
                        modifier = Modifier.basicMarquee(),
                        style = MaterialTheme.typography.bodySmall,
                    )
            }
                if (progress != null) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (onSkipPrevious != null) {
                        IconButton(onClick = onSkipPrevious) {
                            Icon(
                                imageVector = Icons.Default.SkipPrevious,
                                contentDescription = "Skip Previous"
                            )
                        }
                    }
                    if (onRewind != null) {
                        IconButton(onClick = onRewind) {
                            Icon(
                                imageVector = Icons.Default.FastRewind,
                                contentDescription = "Rewind"
                            )
                        }
                    }
                    if (onPlayPause != null) {
                        IconButton(
                            onClick = onPlayPause,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.PauseCircleOutline else Icons.Default.PlayCircleOutline,
                                contentDescription = if (isPlaying) "Pause" else "Play",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                    if (onFastForward != null) {
                        IconButton(onClick = onFastForward) {
                            Icon(
                                imageVector = Icons.Default.FastForward,
                                contentDescription = "Fast Forward"
                            )
                        }
                    }
                    if (onSkipNext != null) {
                        IconButton(onClick = onSkipNext) {
                            Icon(
                                imageVector = Icons.Default.SkipNext,
                                contentDescription = "Skip Next"
                            )
                        }
                    }
                }
            }
        } else {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (artworkBitMap != null) {
                        androidx.compose.foundation.Image(
                            bitmap = artworkBitMap.asImageBitmap(),
                            contentDescription = "Artwork",
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(8.dp)))
                    } else {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.Gray)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = source,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (subTitle != null) {
                            Text(
                                text = subTitle,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    if (onPlayPause != null) {
                        IconButton(
                            onClick = onPlayPause,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.PauseCircleOutline else Icons.Default.PlayCircleOutline,
                                contentDescription = if (isPlaying) "Pause" else "Play",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                }
                if (progress != null) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MediaCardPreview() {
    NowPlayingTheme {
        MediaCard(
            source = "Spotify",
            title = "Song Title",
            subTitle = "Artist Name",
            supportingText = "Album Name",
            artworkBitMap = null,
            isPlaying = true,
            progress = 0.5f,
            expanded = true,
            onClick = {},
            onPlayPause = {},
            onSkipPrevious = {},
            onSkipNext = {},
            onRewind = {},
            onFastForward = {},
            modifier = Modifier
        )
    }
}