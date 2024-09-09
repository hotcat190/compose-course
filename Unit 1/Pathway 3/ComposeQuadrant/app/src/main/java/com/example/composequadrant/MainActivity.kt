package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierInfo
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ColumnQuadrantColor
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme
import com.example.composequadrant.ui.theme.ImageQuadrantColor
import com.example.composequadrant.ui.theme.RowQuadrantColor
import com.example.composequadrant.ui.theme.TextQuadrantColor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComposeQuadrant(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ComposeQuadrant(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxHeight()
    ) {
        Column(
            Modifier.weight(1F)
        ) {
            TextQuadrant(Modifier.weight(1F))
            RowQuadrant(Modifier.weight(1F))
        }
        Column(
            Modifier.weight(1F)
        ) {
            ImageQuadrant(Modifier.weight(1F))
            ColumnQuadrant(Modifier.weight(1F))
        }
    }
}

@Composable
fun Quadrant(
    quadrantTitle: String,
    quadrantDescription: String,
    quadrantColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(quadrantColor)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
        ) {
            Text(
                text = quadrantTitle,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = quadrantDescription,
                textAlign = TextAlign.Justify
            )
        }
    }
}

@Composable
fun TextQuadrant(modifier: Modifier = Modifier) {
    Quadrant(
        stringResource(R.string.text_composable),
        stringResource(R.string.text_description),
        TextQuadrantColor,
        modifier
    )
}

@Composable
fun ImageQuadrant(modifier: Modifier = Modifier) {
    Quadrant(
        stringResource(R.string.image_composable),
        stringResource(R.string.image_description),
        ImageQuadrantColor,
        modifier
    )
}

@Composable
fun RowQuadrant(modifier: Modifier = Modifier) {
    Quadrant(
        stringResource(R.string.row_composable),
        stringResource(R.string.row_description),
        RowQuadrantColor,
        modifier
    )
}

@Composable
fun ColumnQuadrant(modifier: Modifier = Modifier) {
    Quadrant(
        stringResource(R.string.column_composable),
        stringResource(R.string.column_description),
        ColumnQuadrantColor,
        modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {
        ComposeQuadrant()
    }
}