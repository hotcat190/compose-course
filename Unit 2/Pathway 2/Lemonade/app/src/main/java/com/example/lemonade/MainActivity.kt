package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    LemonadeApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {
    Column {
        AppLabel()
        AppBody()
    }
}

@Composable
fun AppLabel(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .background(Color(0xFFf9e44b))
            .fillMaxWidth()
    ) {
        Text(
            text = "Lemonade",
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(
                    top = 25.dp,
                    bottom = 10.dp
                )
        )
    }
}

@Composable
fun AppBody(modifier: Modifier = Modifier) {
    var stage by remember { mutableIntStateOf(1) }
    var pressNeeded = (2..4).random()
    val imageResource = when (stage) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    val imageContentDescription = when (stage) {
        1 -> R.string.lemon_tree_content_description
        2 -> R.string.lemon_content_description
        3 -> R.string.lemonade_content_description
        else -> R.string.empty_glass_content_description
    }
    val textId = when (stage) {
        1 -> R.string.lemon_tree_text
        2 -> R.string.lemon_text
        3 -> R.string.lemonade_text
        else -> R.string.empty_glass_text
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = {
                if (stage == 4) {
                    stage = 1
                } else if (stage == 2) {
                    pressNeeded--
                    if (pressNeeded == 0) {
                        stage++
                        pressNeeded = (2..4).random()
                    }
                } else {
                    stage++
                }
            },
            shape = RoundedCornerShape(40.dp),
            colors = ButtonDefaults.buttonColors(Color(0xFFc4ecd2))
        ) {
            Image(
                painter = painterResource(imageResource),
                contentDescription = stringResource(imageContentDescription),
                modifier = Modifier
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = stringResource(textId),
            fontSize = 18.sp,
        )
        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Preview(
    showBackground = true,
    widthDp = 370,
    heightDp = 620,
)
@Composable
fun Preview() {
    LemonadeTheme {
        LemonadeApp()
    }
}