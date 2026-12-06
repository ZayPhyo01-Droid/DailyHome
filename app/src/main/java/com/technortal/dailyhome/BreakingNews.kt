package com.technortal.dailyhome

import android.util.Log
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateValue
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


// alp = 1
// alp = 0
// alp = 1
// alp = 0

// 1f 0.9 .8 0.7 0 -> 0 0.1 0.2 0.4...1

// 1......0.1 ..0.0..0.1 ... 0.2 0.3 1....0

// left -> right -> left -> right -> left


//1 ...0.2 0.1 0 , 1 0.9 0.8 0.7....0 , 1
@Composable
fun BreakingNews(modifier: Modifier= Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "infinite")

    val alphaValue = infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "color"
    )

    Log.d("AlphaValue", alphaValue.value.toString())
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        Box(
            Modifier
                .size(20.dp)
                .clip(CircleShape)
                .alpha(alphaValue.value)
                .background(Color.Red)

        )
        Text(
            "Breaking News", color = Color.Black, modifier = Modifier.padding(
                start = 8.dp
            )
        )
    }
}

@Preview
@Composable
private fun BreakingNewsPreview() {
    BreakingNews(Modifier)
}