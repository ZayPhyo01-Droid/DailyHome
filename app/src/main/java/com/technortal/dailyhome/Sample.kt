package com.technortal.dailyhome

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp

// defer state

// state -> Frequently change -> state --> lambda use
// Composition (What to show)

// Layout (Where to show) -> x , y , size w h

// Draw (How to show) degree , alpha , color

// Phase skip

// Composition ()
// Layout , Draw {}

/*
* var count = 0
    val value = count
    val lambda = { count }
    count = 100

    println("Value is $value") // 0
    println("Lambda is ${lambda()}") // 100

**/
@Composable
fun SampleCompose(modifier: Modifier = Modifier) {
    val toggle = remember {
        mutableStateOf(
            true
        )
    }
    val tranlateX = animateFloatAsState(
        if (toggle.value) 0f else 470f,
        animationSpec = tween(2000)
    )
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .size(100.dp)
                .background(Color.Yellow)
                .offset() {
                    IntOffset(0 , tranlateX.value.toInt())
                }
                .background(Color.DarkGray)
        )

        Spacer(Modifier.padding(20.dp))
        Button(onClick = {
            toggle.value = !toggle.value
        }) {
            Text("Toggle")
        }
    }
}