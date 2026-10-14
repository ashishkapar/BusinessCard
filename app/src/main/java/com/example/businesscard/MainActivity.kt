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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DisplayUI(Modifier.padding(innerPadding))
                }
            }
        }
    }
}


class BusinessCardTexts(
    val companyName: String,
    val header: String,
    val name: String,
    val companyHQ: String,
    val companyAddress:String,
    val phoneNumber: String
)

@Composable
fun DisplayUI(modifier: Modifier = Modifier) {
    BackgroundImage(modifier)
    val businessCardTexts = BusinessCardTexts(
        "spicill",
        "I'm the founder",
        "ashish kapar",
        "spicill corporate headquarters",
        "NP - Balkumari - Lalitpur | NCIT ",
        "phone: 977-9762987899 | fax: 432-243-2342 "
        )
    CardTexts(businessCardTexts,modifier)
}

@Composable
fun CardTexts(businessCardTexts: BusinessCardTexts,modifier:Modifier = Modifier) {
    with (businessCardTexts){
        Column(modifier.padding(20.dp)) {
            Column(modifier.weight(1f).fillMaxWidth().background(color = Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly){
                Text(
                    text = header,
                    fontWeight = FontWeight.Bold,
                    fontSize = 27.sp,
                    fontStyle = FontStyle.Normal,
                    modifier = Modifier.padding(40.dp)
                )
                Text(
                    text = name,
                    fontSize = 21.sp
                )
                Text(
                    text = companyHQ,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFB69DF8),
                    fontSize = 21.sp
                )
                Text(
                    text = companyAddress,
                    fontSize = 15.sp
                )
                Text(
                    text = phoneNumber,
                    fontSize = 15.sp
                )
                Column(
                    modifier.fillMaxSize().background(Color(((0xFFB69DF8)))),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text="www.spicill.com",
                        textAlign = TextAlign.Justify,
                        fontSize = 17.sp
                    )
                    Text(
                        text = "The best Virtual Database Room for Enterprises",
                        fontStyle = FontStyle.Italic
                    )
                }
            }
            Column(
                modifier.weight(1f).fillMaxWidth().background(color = Color(0xFFB69DF8)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
                ) {
                Text(
                    text = "spicill",
                    fontSize=80.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun BackgroundImage(modifier:Modifier = Modifier) {
    val backgroundImage = painterResource(R.drawable.pitch_black_wallpaper_4k_mobile_2160x3840_1bit)
    Image(
        painter = backgroundImage,
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}