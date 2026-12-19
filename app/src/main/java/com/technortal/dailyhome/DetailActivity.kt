package com.technortal.dailyhome

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.Person
import androidx.core.content.IntentCompat

class DetailActivity : ComponentActivity() {

    companion object {
        val KEY: String = "text_key"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textValue = IntentCompat.getParcelableExtra(
            intent, KEY, Profile::class.java
        )


        //Backward
        // Android 13
        //  Call requires API level 33 (current min is 29): android.content.Intent#getParcelableExtra
        setContent {
            val context = LocalContext.current
            val i = Intent(context, MainActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable {
                        startActivity(i)
                    }, contentAlignment = Alignment.Center
            ) {
                Text("Login Success , ${textValue}")
            }
        }

        Log.d("LifeCycle", "DetailActivity Create")
        // fun a android 13 and above
    }

    override fun onStart() {
        super.onStart()
        Log.d("LifeCycle", "DetailActivity Start")
        // enable music code

    }

    override fun onResume() {
        super.onResume()
        Log.d("LifeCycle", "DetailActivity Resume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifeCycle", "DetailActivity Pause")
    }


    override fun onRestart() {
        super.onRestart()
        Log.d("LifeCycle", "DetailActivity Restart")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifeCycle", "DetailActivity Stop")
        // disable music code
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifeCycle", "DetailActivity Destory")
    }
}

