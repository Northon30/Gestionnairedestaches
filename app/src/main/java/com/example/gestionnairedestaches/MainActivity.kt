package com.example.gestionnairedestaches

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestionnairedestaches.ui.theme.GestionnaireDesTachesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestionnaireDesTachesTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                         color = MaterialTheme.colorScheme.background) {
                    GestImage(
                        text1 = stringResource(R.string.text1),
                        text2 = stringResource(R.string.Text2),
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun GestImage(text1: String, text2: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.gestionnaire)

    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
    ){
        Image(
            painter = image,
            contentDescription = null,
            modifier = modifier

        )
        Text(
            text = text1,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = modifier
                .padding(
                    top = 24.dp,
                    bottom = 8.dp,
                )

        )

        Text(
            text = text2,
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            modifier = modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GestImagePreview() {
    GestionnaireDesTachesTheme {
        GestImage(stringResource(R.string.text1), stringResource(R.string.Text2))
    }
}