package com.example.tarjetadepresentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarjetadepresentacion.ui.theme.TarjetaDePresentacionTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TarjetaDePresentacionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.ui.graphics.Color(0xFFF8BBD0)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center, // centra verticalmente
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(R.drawable.androidparty),
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp)
            )


            Text(
                text = "Katherin Acevedo",
                fontSize = 28.sp
            )


            Text(
                text = "Estudiante de Ingeniería de Sistemas",
                fontSize = 18.sp

            )
            Spacer(modifier = Modifier.weight(1f))


            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                Text(text = "📧  acevedopabonkatherin@gmail.com", fontSize = 16.sp)
                Text(text = "📞  +57 300 207 45 47", fontSize = 16.sp)
                Text(text = "🌐  www.miportafolio.com", fontSize = 16.sp)
            }
        }
    }
}
    @Preview(showBackground = true)
    @Composable
    fun BusinessCardPreview() {
        TarjetaDePresentacionTheme {
            BusinessCard()
        }
    }
