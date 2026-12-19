package com.technortal.dailyhome

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RecomposeScope() {
    var state: Boolean by remember() {
        mutableStateOf(false)
    }

    Column() {
        Log.d("Recompose", "Column1")
        Box() {
            Log.d("Recompose", "Box")
            Row() {
                Log.d("Recompose", "Row1")
                Column() {
                    Log.d("Recompose", "Column2")
                    Card() {
                        Log.d("Recompose", "Card")
                        Box(
                            modifier = Modifier
                                .size(200.dp)
                                .background(
                                    if (state) Color.Magenta
                                    else Color.Black
                                )
                        )
                    }
                    Button(onClick = {
                        state = !state
                    }) {
                        Text(
                            "Toggle"
                        )
                    }
                }
            }
        }
    }
}

