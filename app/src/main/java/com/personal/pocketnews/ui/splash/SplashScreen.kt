package com.personal.pocketnews.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.personal.pocketnews.data.model.Bubble
import com.personal.pocketnews.ui.theme.PocketNewsTheme
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun BubbleSplashScreen(onFinished: () -> Unit) {
    val bubbles = remember {
        List(30) {
            Bubble(
                x = Random.nextFloat(),
                size = Random.nextFloat() * 30f + 10f,
                speed = Random.nextFloat() * 2f + 1f,
                delayMillis = Random.nextInt(0, 2000),
                alpha = Random.nextFloat().coerceIn(0.3f, 1f)
            )
        }
    }

    val density = LocalDensity.current
    val screenHeightPx = with(density) {
        LocalConfiguration.current.screenHeightDp.dp.toPx()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D47A1)) // dark blue
    ) {
        bubbles.forEach { bubble ->
            key(bubble.hashCode()) {
                BubbleAnimation(bubble, screenHeightPx, density)
            }
        }

        LaunchedEffect(Unit) {
            delay(3000)
            onFinished()
        }
    }
}

@Composable
fun BubbleAnimation(bubble: Bubble, screenHeightPx: Float, density: Density) {
    val yOffset = remember { Animatable(screenHeightPx) }

    LaunchedEffect(Unit) {
        delay(bubble.delayMillis.toLong())
        yOffset.animateTo(
            targetValue = -bubble.size * density.density,
            animationSpec = infiniteRepeatable(
                animation = tween((3000 / bubble.speed).toInt(), easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            )
        )
    }
    Canvas(
        modifier = Modifier
            .fillMaxSize()
    ) {
        drawCircle(
            color = Color.White.copy(alpha = bubble.alpha),
            radius = bubble.size,
            center = Offset(
                x = size.width * bubble.x,
                y = yOffset.value
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewBubbleSplashScreen() {
    PocketNewsTheme {
        BubbleSplashScreen(
            onFinished = {}
        )
    }
}


