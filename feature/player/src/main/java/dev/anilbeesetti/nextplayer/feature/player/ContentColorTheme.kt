package dev.anilbeesetti.nextplayer.feature.player

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import coil3.SingletonImageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.toBitmap
import dev.anilbeesetti.nextplayer.core.ui.theme.LocalContentColorsEnabled
import dev.anilbeesetti.nextplayer.core.ui.theme.contentSeedColor
import dev.anilbeesetti.nextplayer.core.ui.theme.withContentColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Color for player titles and icons. White when the video has no usable color. */
internal val LocalPlayerAccent = compositionLocalOf { Color.White }

/** Colors [content] from the video frame or cover art in [artworkModel]. */
@Composable
internal fun ContentColorTheme(artworkModel: Any?, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val enabled = LocalContentColorsEnabled.current
    // The previous color stays while the next artwork loads, so the theme does not flash.
    var seed by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(artworkModel, enabled) {
        if (!enabled || artworkModel == null) {
            seed = null
            return@LaunchedEffect
        }
        val request = ImageRequest.Builder(context)
            .data(artworkModel)
            .size(SAMPLE_SIZE)
            .allowHardware(false)
            .build()
        val result = SingletonImageLoader.get(context).execute(request)
        seed = (result as? SuccessResult)?.let {
            withContext(Dispatchers.Default) {
                val bitmap = it.image.toBitmap()
                val pixels = IntArray(bitmap.width * bitmap.height)
                bitmap.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
                contentSeedColor(pixels)
            }
        }
    }
    val base = MaterialTheme.colorScheme
    val colors = remember(base, seed) { seed?.let(base::withContentColors) ?: base }
    val accent by animateColorAsState(
        targetValue = if (seed != null) colors.primary else Color.White,
        animationSpec = tween(durationMillis = 600),
        label = "playerAccent",
    )
    MaterialTheme(
        colorScheme = colors,
        typography = MaterialTheme.typography,
        shapes = MaterialTheme.shapes,
        motionScheme = MaterialTheme.motionScheme,
    ) {
        CompositionLocalProvider(LocalPlayerAccent provides accent, content = content)
    }
}

private const val SAMPLE_SIZE = 64
