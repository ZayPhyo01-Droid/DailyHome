package com.technortal.dailyhome

import android.os.Bundle
import android.os.Parcelable
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.technortal.dailyhome.json.NewsDetail
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json


//Activity (User input accept , User screen display)
//Service
//Content Provider
//BroadCast Receiver


@Parcelize
data class Profile(
    val email: String,
    val name: String
) : Parcelable

// Activity LifeCycle
// Create   -----Running ------   Destroy

// onCreate ------ Running ------- onDestroy

// MainActivity , System -> MainActivity()

// Created , Start , Resume (Useable)
// Pause , Stop , Destrory


// MainActivity
class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifeCycle", "OnCreate")
        enableEdgeToEdge()
        setContent {
            val newsDetail: NewsDetail = NewsDetail(
                title = "Hello",
                content = "This is content",
                newsImage = "https://news.com/123",
                breakingNews = true,
                header = null
            )


            val jsonObject: Json = Json {
                prettyPrint = true
                ignoreUnknownKeys = true
                explicitNulls = false
            }

            val json = jsonObject.encodeToString(newsDetail)
            Log.d("json" , json)

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column {
                }
            }


            //https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started
        }

        // Intent -> Messaging Object
        // Explicit , Implicit
    }


    override fun onStart() {
        super.onStart()
        Log.d("LifeCycle", "MainActivity Start")
        // enable music code

    }

    override fun onResume() {
        super.onResume()
        Log.d("LifeCycle", "MainActivity Resume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifeCycle", "MainActivity Pause")
    }


    override fun onRestart() {
        super.onRestart()
        Log.d("LifeCycle", "MainActivity Restart")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifeCycle", "MainActivity Stop")
        // disable music code
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifeCycle", "MainActivity Destory")
    }
}

// onResume - onPause
// onStart - onStop
// MAIN-ACTIVITY 1 -> rotate -> destroy -> MAIN_ACTIVITY_2

// Configuration changes
// Process death


// Youtube
// Music

// Facebook
// Chrome
// Netflix
// DailHome [Main Activity , Detail Activity]-> Process death

// Detail Activity
// Main Activity -> Detail Activity -> Main Activity

