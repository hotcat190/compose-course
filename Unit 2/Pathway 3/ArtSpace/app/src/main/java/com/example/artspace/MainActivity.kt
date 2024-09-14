package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    var currentArtworkId by remember {
        mutableIntStateOf(1)
    }
    val currentArtwork = getArtwork(currentArtworkId)
    Column (
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        ArtworkDisplay(currentArtwork, Modifier.weight(1F))
        ArtworkInfo(currentArtwork)
        NavigationButtons(
            id = currentArtworkId,
            onClick = { currentArtworkId = it },
        )
    }

}

@Composable
fun ArtworkDisplay(currentArtwork: Artwork, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(
                top = 40.dp,
                start = 20.dp,
                end = 20.dp,
                bottom = 20.dp
            )
    ){
        Image(
            painter = painterResource(currentArtwork.imageResourceId),
            contentDescription = null,
            modifier = Modifier,
        )
    }
}

@Composable
fun ArtworkInfo(currentArtwork: Artwork, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .padding(
                bottom = 20.dp
            )
            .background(Color(0xFFecebf3))
            .width(320.dp)
    ){
        Text(
            text = buildAnnotatedString {
                // Title
                withStyle(
                    style = SpanStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light
                    )
                ){
                    append(stringResource(currentArtwork.title) + "\n")
                }
                // Author
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                ){
                    append(stringResource(currentArtwork.author))
                }
                // Year created
                withStyle(
                    style = SpanStyle(
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Light
                    )
                ){
                    append(" (" + stringResource(currentArtwork.yearCreated) + ")")
                }
            },
            modifier = Modifier
                .padding(
                    20.dp
                ),
        )
    }
}

@Composable
fun NavigationButtons(
    id: Int,
    onClick: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = Modifier
            .padding(
                bottom = 30.dp,
                top = 5.dp
            )
    ){
        // Previous button
        Button(
            onClick = {
                if (id == 1) {
                    onClick(3)
                } else {
                    onClick(id - 1)
                }
            },
            modifier = Modifier
                .width(140.dp)
        ){
            Text(
                text = "Previous"
            )
        }

        Spacer(modifier = Modifier.width(40.dp))

        // Next button
        Button(
            onClick = {
                if (id == 3) {
                    onClick(1)
                } else {
                    onClick(id + 1)
                }
            },
            modifier = Modifier
                .width(140.dp)
        ){
            Text(
                text = "Next"
            )
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            ArtSpaceApp(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}