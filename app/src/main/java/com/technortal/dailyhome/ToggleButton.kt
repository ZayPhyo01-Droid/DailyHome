package com.technortal.dailyhome

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

//Stateless
//State Hoisting

@Composable
fun ParentFun(modifier: Modifier = Modifier) {
    var check by remember { mutableStateOf(false) }
    Box() {
        CheckBoxStateless(isCheck = check) {
            check = !it
        }
    }
}

@Composable
fun CheckBoxStateless(
    isCheck: Boolean,
    onCheckChange: (Boolean) -> Unit
) {
    Row() {
        Checkbox(
            checked = isCheck,
            onCheckedChange = onCheckChange
        )
    }
}

@Composable
fun CheckBoxStateful() {
    var check by remember { mutableStateOf(false) }
    Row() {
        Checkbox(
            checked = check,
            onCheckedChange = {
                check = !check
            }
        )
    }
}

@Preview
@Composable
private fun CheckBoxStatelessPreview() {
    CheckBoxStateful()
}