package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme
import com.example.businesscard.ui.theme.IconColor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCardApp(
                        modifier = Modifier
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xfff4ece1))
    ) {
        LogoNameTitle(modifier.weight(2F))
        SocialContacts(modifier.weight(1F))
    }
}

@Composable
fun LogoNameTitle(modifier: Modifier = Modifier) {
    val avatar = painterResource(R.drawable.ganyu)
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Image(
            painter = avatar,
            contentDescription = "avatar",
        )
        Text(
            text = "Nguyen Dinh Nguyen",
            fontSize = 32.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "K67I-IT1",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,

        )
    }
}

@Composable
fun SocialContacts(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Spacer(
            modifier = Modifier.weight(1F)
        )
        Row(
            modifier = Modifier.weight(2F)
        ) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(end = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Call,
                    tint = IconColor,
                    contentDescription = null,
                )
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    tint = IconColor,
                    contentDescription = null,
                )
                Icon(
                    imageVector = Icons.Filled.Email,
                    tint = IconColor,
                    contentDescription = null,
                )
            }
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
            ) {
                Text(
                    text = "+84 845 151 204",
                    fontSize = 12.sp
                )
                Text(
                    text = "@hotcat190",
                    fontSize = 12.sp
                )
                Text(
                    text = "22021141@vnu.edu.vn",
                    fontSize = 12.sp
                )
            }
        }
        Spacer(
            modifier = Modifier.weight(1F)
        )
    }

}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            BusinessCardApp(
                modifier = Modifier
                    .padding(innerPadding)
            )
        }
    }
}