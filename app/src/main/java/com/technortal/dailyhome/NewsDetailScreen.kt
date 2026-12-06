package com.technortal.dailyhome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Scaffold -> Screen structure

// Top Bar

// Center Content

// Bottom Bar

@Composable
fun NewsDetailScreen() {
    Scaffold(
        topBar = {
            Image(
                ImageVector.vectorResource(R.drawable.outline_arrow_back_ios_24),
                contentDescription = null,
                modifier = Modifier
                    .padding(
                        start = 20.dp,
                        top = 20.dp
                    )
                    .statusBarsPadding()
            )
        },

        ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 20.dp)
        ) {
            Box() {
                Image(
                    painter = painterResource(R.drawable.img_news_hero),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp
                        )
                        .clip(RoundedCornerShape(14.dp))
                        .aspectRatio(338 / 222f)
                )

                BreakingNews(
                    modifier = Modifier.padding(
                        start = 32.dp,
                        top = 12.dp
                    )
                )

            }

            Row(
                modifier = Modifier
                    .padding(top = 30.dp)
                    .padding(horizontal = 20.dp)
            ) {
                Text(
                    "The cities reimagining how we live, work and connect",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Image(
                    ImageVector.vectorResource(R.drawable.ic_bookmark),
                    contentDescription = null
                )

            }

            Text(
                "Cities around the world are exploring new ways to create smarter, greener, and more connected communities. From sustainable buildings to advanced public transportation, urban innovation is transforming how people live and work. Experts believe these developments could improve everyday life while addressing environmental challenges.",
                modifier = Modifier
                    .padding(
                        horizontal = 20.dp
                    )
                    .padding(top = 16.dp),
                color = Color.Gray
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun NewsDetailScreenPreview() {
    NewsDetailScreen()
}