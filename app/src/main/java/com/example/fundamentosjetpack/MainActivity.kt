package com.example.fundamentosjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fundamentosjetpack.ui.theme.FundamentosJetpackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FundamentosJetpackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF0EAE2)
                ) {
                    PantallaPrincipal()
                }
            }
        }
    }
}

@Composable
fun TextoBienvenida() {
    Text(text = "Bienvenido a Jetpack Compose :D")
}

@Composable
fun TextoModificado() {
    Text(
        text = "Explorando modificadores",
        color = Color.Black,
        fontSize = 20.sp,
        modifier = Modifier
            .background(Color.LightGray)
            .padding(24.dp)
    )
}

@Composable
fun DatosUsuario() {
    Column {
        Text("Nombre", modifier = Modifier.padding(8.dp))
        Text("Edad", modifier = Modifier.padding(8.dp))
        Text("Ciudad", modifier = Modifier.padding(8.dp))
    }
}

@Composable
fun MenuHorizontal() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Text("Inicio")
        Spacer(modifier = Modifier.width(16.dp))
        Text("Perfil")
        Spacer(modifier = Modifier.width(16.dp))
        Text("Configuración")
    }
}

@Composable
fun TextoConBorde() {
    Box(
        modifier = Modifier
            .border(2.dp, Color.Blue, RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text(text = "Texto con borde azul y esquinas redondeadas")
    }
}

@Composable
fun TextoCursivo() {
    Text(
        text = "Texto cursivo",
        fontStyle = FontStyle.Italic,
        fontSize = 24.sp
    )
}

@Composable
fun ImagenCircular() {
    Image(
        painter = painterResource(id = R.drawable.avatar),
        contentDescription = null,
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape)
            .border(4.dp, Color.White, CircleShape)
    )
}

@Composable
fun PantallaPrincipal() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ImagenCircular()
        Text(
            text = "Mi primera App en Compose",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Construyendo interfaces modernas con Kotlin",
            fontStyle = FontStyle.Italic,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))
        TextoBienvenida()
        TextoModificado()
        DatosUsuario()
        MenuHorizontal()
        TextoConBorde()
        TextoCursivo()
    }
}
