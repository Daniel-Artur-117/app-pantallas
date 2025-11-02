/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.myapppantallas.presentation


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.runtime.*
import androidx.wear.compose.material.*



import android.content.Context
import android.media.MediaPlayer
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Check

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.wear.compose.foundation.lazy.items

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Slider
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorProperty
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.TimeTextDefaults
import androidx.wear.compose.material.ToggleChip
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.tooling.preview.devices.WearDevices
import com.example.myapppantallas.R
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import coil.compose.rememberAsyncImagePainter
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import kotlinx.coroutines.delay
import kotlin.let
import kotlin.math.atan2
import kotlin.math.roundToInt
import kotlin.math.sqrt
import kotlin.random.Random


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            Vistaprevia()

        }
    }
}

@Composable
fun caratula(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {

        Text(
            text = "12:45",
            style = MaterialTheme.typography.title3,
            color = Color.White
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Lunes", color = Color.Gray)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "27 Jun 2025", color = Color.Gray)
        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .height(50.dp)
                .padding(horizontal = 8.dp)
        ) {
            item{
                Button(
                    modifier = Modifier.size(50.dp),
                    onClick = {navController.navigate("RutaNav")},
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.White
                        //contentColor = Color.Green
                    )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img),
                        contentDescription = "Saitama", modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                }
            }
        }
        Row {
            Text(
                text = "@DARF",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun pantalla1(navController: NavController){
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item{
            Text("hola estoy haciendo yoga")
        }
        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
        item{
            Button (
                modifier = Modifier.width(100.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Text("Start")
            }
        }

        item {
            Spacer(modifier = Modifier.height(15.dp))
        }
        item{
            Text("Ultima sesion hace 45 min")
        }
    }
}

@Composable
fun pantalla2(navController: NavController) {
    Box(
        modifier = Modifier
            .size(200.dp) // ajusta el tamaño del círculo
            .clip(CircleShape) // recorta en forma de círculo
            .border(2.dp, Color.Green, CircleShape) // borde opcional
            .background(Color.DarkGray), // color de fondo opcional
        contentAlignment = Alignment.Center
    ) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Steps",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Green,
                    modifier = Modifier.padding(1.dp)
                )
            }
            item {
                Text(
                    text = "6562",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
            item {
                Text(
                    text = "/8000",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}

@Composable
fun pantalla3(navController: NavController) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Texto superior
        item {
            Text(
                text = "1 run this week",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                modifier = Modifier.padding(8.dp)
            )
        }

        // 🔹 Botones alineados horizontalmente
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                    Button(
                        modifier = Modifier.size(50.dp),
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Green,
                            contentColor = Color.Black
                        )
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.outline_123_24),
                            contentDescription = "Ícono numérico",
                            tint = Color.Black

                        )
                    }
                Button(
                    modifier = Modifier.size(50.dp),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Green,
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_android_24),
                        contentDescription = "Ícono numérico",
                        tint = Color.Black

                    )
                }
                Button(
                    modifier = Modifier.size(50.dp),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Green,
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_apparel_24),
                        contentDescription = "Ícono numérico",
                        tint = Color.Black

                    )
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(25.dp))
        }
        item{
            Button(
                modifier = Modifier
                    .width(40.dp)
                    .height(15.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Gray,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "More",
                    fontSize = 10.sp
                    )
            }
        }
    }
}

@Composable
fun pantalla4 (navController: NavController){
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Icon(
                    painter = painterResource(id = R.drawable.outline_123_24),
                    contentDescription = "Ícono numérico",
                    tint = Color.Green

                )

            }
            item {
                Text(
                    text = "7:21 / MI",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
            item {
                Text(
                    text = "Running",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Green,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
}

@Composable
fun pantalla5(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "12:23",
            fontSize = 5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = "Chef Table Radio",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = "Eli Kulp",
            fontSize = 5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
        Row(

        ) {
            Button(
                modifier = Modifier.size(50.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Black,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_arrow_circle_left_24),
                    contentDescription = "Ícono atras",
                    tint = Color.Green


                )
            }

            Button(
                modifier = Modifier.size(50.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Black,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_autoplay_24),
                    contentDescription = "Ícono play",
                    tint = Color.Green

                )
            }

            Button(
                modifier = Modifier.size(50.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Black,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_arrow_circle_right_24),
                    contentDescription = "Ícono siguiente",
                    tint = Color.Green

                )
            }

        }
        Row (

        ){
            Button(
                modifier = Modifier.size(50.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Black,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Ícono siguiente",
                    tint = Color.Green

                )
            }

            Button(
                modifier = Modifier.size(50.dp),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Black,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.outline_bigtop_updates_24),
                    contentDescription = "Ícono siguiente",
                    tint = Color.Green

                )
            }

        }
    }
}

@Composable
fun pantalla6(navController: NavController) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = "12:33",
                fontSize = 7.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(8.dp)
            )
        }

        item {
            Image(
                painter = painterResource(id = R.drawable.img),
                contentDescription = "Saitama",
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
            )
        }

        item {
            Text(
                text = "Saitama",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(2.dp)
            )
        }

        item {
            Text(
                text = "Miércoles. Ahora",
                fontSize = 7.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(8.dp)
            )
        }

        // Primer mensaje (otro usuario, alineado a la izquierda)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Box(
                    modifier = Modifier
                        .background(color = Color.Gray, shape = RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Hola, ¿cómo estás?",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }
        }

        // Segundo mensaje (usuario actual, alineado a la derecha)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Box(
                    modifier = Modifier
                        .background(color = Color(0xFF4CAF50), shape = RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Todo bien, ¿y tú?",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun pantalla7 (navController: NavController) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = "12:33",
                fontSize = 7.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(8.dp)
            )
        }
        item {
            Text(
                text = "Buen Trabajo!",
                fontSize = 7.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(8.dp)
            )
        }
        item {
                Box(
                    modifier = Modifier
                        .background(color = Color.Gray, shape = RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Column () {
                        Text(
                            text = "Active Time",
                            fontSize = 8.sp,
                            color = Color.White
                        )
                        Row (
                            modifier = Modifier
                                .width(100.dp)
                                .padding(horizontal = 2.dp)
                        ){
                            Icon(
                                painter = painterResource(id = R.drawable.outline_av_timer_24),
                                contentDescription = "Ícono relog",
                                tint = Color.White

                            )
                            Text(
                                text = "45:43",
                                fontSize = 13.sp,
                                color = Color.White
                            )
                        }
                    }
                }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Box(
                modifier = Modifier
                    .background(color = Color.Gray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp)
            ) {
                Column () {
                    Text(
                        text = "Active Time",
                        fontSize = 8.sp,
                        color = Color.White
                    )
                    Row (
                        modifier = Modifier
                            .width(100.dp)
                            .padding(horizontal = 2.dp)
                    ){
                        Icon(
                            painter = painterResource(id = R.drawable.outline_av_timer_24),
                            contentDescription = "Ícono relog",
                            tint = Color.White

                        )
                        Text(
                            text = "20:43",
                            fontSize = 13.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }


    }
}

@Composable
fun pantalla8 (navController: NavController){
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically){
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center ){
                    Text(
                        text = "Max Spd",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                    Text(
                        text = "46.5",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                    Text(
                        text = "mph",
                        fontSize = 6.sp,
                        color = Color.White
                    )

                }

                Spacer(modifier = Modifier.width(30.dp))

                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center){
                    Text(
                        text = "Max Spd",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                    Text(
                        text = "46.5",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                    Text(
                        text = "mph",
                        fontSize = 6.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun calculadora (navController: NavController){
    var caja by remember { mutableStateOf("0") }
    var resultado by remember {mutableStateOf(0.0)}
    var operador by remember {mutableStateOf("")}
    var dato1 by remember {mutableStateOf(0.0)}
    fun Presionarboton(button: String){
        when(button){
            in "0" .. "9", "." ->{
                if (caja == "0") caja = button else caja += button
            }
            in listOf("/", "*","-","+") -> {
                operador = button
                dato1 = caja.toDouble()
                caja = "0"
            }
            "=" ->{
                resultado = when (operador) {
                    "/" -> dato1 / caja.toDouble()
                    "*" -> dato1 * caja.toDouble()
                    "-" -> dato1 - caja.toDouble()
                    "+" -> dato1 + caja.toDouble()
                    else -> 0.0
                }
                caja = resultado.toString()
            }
            "C" ->{
                resultado = 0.0
                caja = "0"
            }
            "+/-" -> {resultado = -1.0 * caja.toDouble()
                caja = resultado.toString()
            }
            "x=" -> {resultado = caja.toDouble()* caja.toDouble()
                caja = resultado.toString()
            }
            "V" -> {resultado = sqrt(caja.toDouble())
                caja = resultado.toString()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Text( text = "Calculadora")
        androidx.wear.compose.material.ScalingLazyColumn {
            item { Text(text = "Calculadora",
                color = Color.Green)}
            item { Text(text = caja, style = MaterialTheme.typography.display3) }
            item { Renglones("7", "8", "9", "/", "C") { Presionarboton(it) } }
            item { Renglones("4", "5", "6", "*", "+/-") { Presionarboton(it) } }
            item { Renglones("1", "2", "3", "-", "X^2") { Presionarboton(it) } }
            item { Renglones("0", "-", "=", "+", "V") { Presionarboton(it) } }
        }
    }
}

@Composable
fun Renglones(vararg buttons: String, onClick: (String) -> Unit){
    Row{
        buttons.forEach { button ->
            Button(
                modifier = Modifier
                    .padding(all = 1.dp)
                    .size(width = 28.dp, height = 28.dp),
                onClick = {onClick(button)},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ){
                Text(text = button)
            }
        }
    }
}

@Composable
fun TemporizadorScreen(navController: NavController){
    var tiempoRestante by remember { mutableStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var tiempoInicial by remember { mutableStateOf(60) } // 1 minuto por defecto
    val coroutineScope = rememberCoroutineScope()

// Formatear el tiempo en MM:SS
    val tiempoFormateado = remember(tiempoRestante) { val minutos = tiempoRestante / 60
        val segundos = tiempoRestante % 60
        String.format("%02d:%02d", minutos, segundos)
    } // Efecto para manejar el temporizador
    LaunchedEffect(isRunning) { if (isRunning && tiempoRestante > 0) {
        while (tiempoRestante > 0 && isRunning) {
            delay(1000L)
            tiempoRestante--
        }
        if (tiempoRestante == 0) {
            isRunning = false
        }
    }
    }
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.SpaceBetween
    ) { // Encabezado
        Text(
            text = "Temporizador",
            style = TextStyle(
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        )

// Display del tiempo
        Text(
            text = tiempoFormateado,
            style = TextStyle(
                color = if (tiempoRestante <= 10 && isRunning) Color.Red else Color(0xFFB6FF00),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(vertical = 16.dp)
        )

// Controles del temporizador
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) { // Botón de inicio/pausa
            Button(
                onClick = { if (tiempoRestante == 0) {
                    tiempoRestante = tiempoInicial
                }
                    isRunning = !isRunning
                },
                modifier = Modifier.size(ButtonDefaults.LargeButtonSize),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = if (isRunning) Color.Red else Color(0xFFB6FF00),
                    contentColor = Color.Black
                )
            ) { Icon(
                imageVector = if (isRunning) Icons.Default.Check else Icons.Default.PlayArrow,
                contentDescription = if (isRunning) "Pausar" else "Iniciar"
            )
            } // Botón de reinicio
            Button(
                onClick = { isRunning = false
                    tiempoRestante = tiempoInicial
                },
                modifier = Modifier.size(ButtonDefaults.LargeButtonSize),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFF424242),
                    contentColor = Color.White
                )
            ) {
                Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Reiniciar"
            )
            } } // Selector de tiempo
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) { Button(
            onClick = { val nuevoTiempo = tiempoInicial + 60
                tiempoInicial = nuevoTiempo
                if (!isRunning) tiempoRestante = nuevoTiempo
            },
            modifier = Modifier.size(ButtonDefaults.SmallButtonSize),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF424242),
                contentColor = Color.White
            )
        ) { Text("+1m", fontSize = 10.sp)
        }
            Button(
                onClick = { val nuevoTiempo = tiempoInicial + 300
                    tiempoInicial = nuevoTiempo
                    if (!isRunning) tiempoRestante = nuevoTiempo
                },
            modifier = Modifier.size(ButtonDefaults.SmallButtonSize),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF424242),
                contentColor = Color.White
            )
            ) { Text("+5m", fontSize = 10.sp)
            }
            Button(
                    onClick = { val nuevoTiempo = maxOf(0, tiempoInicial - 60)
                        tiempoInicial = nuevoTiempo
                        if (!isRunning) tiempoRestante = nuevoTiempo
                    },
            modifier = Modifier.size(ButtonDefaults.SmallButtonSize),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF424242),
                contentColor = Color.White
            )
            ) { Text("-1m", fontSize = 10.sp)
            } } // Botón para volver atrás
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .width(100.dp)
                .height(30.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF424242),
                contentColor = Color.White
            )
        ) { Text("Volver", fontSize = 12.sp)
        }
    }
}

@Composable
fun IMCalculator(navController: NavController) {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var imc by remember { mutableStateOf<Double?>(null) }
    ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
    verticalArrangement = Arrangement.Center ) { item { Text(
        text = "Calculadora de IMC",
        color = Color.White,
        fontSize = 16.sp,
        modifier = Modifier.padding(top = 32.dp)
    )
    }
        item { OutlinedTextField(
        value = peso,
        onValueChange = {peso = it},
        label = {Text("Peso (kg)")},
        singleLine = true,
    ) }
        item { Spacer(modifier = Modifier.height(8.dp)) }
        item { OutlinedTextField(
        value = altura,
        onValueChange = {altura = it},
        label = {Text("Altura (m)")},
        singleLine = true,
    ) }
        item { Spacer(modifier = Modifier.height(4.dp)) }
        item { Button(onClick = { val pesokg = peso.toDoubleOrNull()
        val alturaM = altura.toDoubleOrNull()
        if (pesokg != null && alturaM != null && alturaM > 0) {
            imc = pesokg / (alturaM * alturaM)
        } else {
            imc = null }
    }, modifier = Modifier
        .fillMaxWidth(0.85f)
        .border(
            width = 2.dp,
            color = Color(0xFF2C2C2E),
            shape = MaterialTheme.shapes.large ), colors = ButtonDefaults.buttonColors(backgroundColor = Color.White )
    ) { Text("Calcular IMC", color = Color.Black)
    } }
        item { Spacer(modifier = Modifier.height(8.dp)) }
        item { Text(
        text = when {
            imc == null -> "Ingrese valores validos"
            imc!! < 18.5 -> "Bajo peso: %.2f".format(imc)
            imc!! < 25.0 -> "Peso normal: %.2f".format(imc)
            imc!! < 30.0 -> "Sobrepeso: %.2f".format(imc)
            else -> "Obesidad: %.2f".format(imc)
        }
    )
    }
        item {
            Spacer(modifier = Modifier.height(16.dp))
            //CopyrightFooter()
    } }}

data class SleepSegment(val startMinutes: Int, val endMinutes: Int)

data class SleepPhase(
        val startMinutes: Int,
        val endMinutes: Int,
        val label: String,
        val color: Color
)

fun calcularTiempoTotalSueño(fases: List<SleepPhase>): Pair<Int, Int> {
        val totalMinutos = fases.sumOf { it.endMinutes - it.startMinutes }
        return Pair(
            totalMinutos / 60,
            totalMinutos % 60
        )
}

fun calcularTiempoPorFase(fases: List<SleepPhase>, faseBuscada: String): Pair<Int, Int> {
        val minutos = fases
            .filter { it.label == faseBuscada }
            .sumOf { it.endMinutes - it.startMinutes }
        return Pair(minutos / 60, minutos % 60)
}

@Composable
fun Sueño(navController: NavController) {
        val fases = listOf(
            SleepPhase(300, 360, "Sueño ligero", Color(0xFF90CAF9)),
            SleepPhase(360, 660, "Sueño profundo", Color(0xFF6A1B9A))
        )

        val totalSueño = calcularTiempoTotalSueño(fases)
        val tiempoLigero = calcularTiempoPorFase(fases, "Sueño ligero")
        val tiempoProfundo = calcularTiempoPorFase(fases, "Sueño profundo")


        val inicioMinutos = fases.minOfOrNull { it.startMinutes } ?: 0
        val finMinutos = fases.maxOfOrNull { it.endMinutes } ?: 0
        val inicioHora = String.format("%02d:%02d", inicioMinutos / 60, inicioMinutos % 60)
        val finHora = String.format("%02d:%02d", finMinutos / 60, finMinutos % 60)
// Datos de ejemplo: horas dormidas por día
        val horasPorDia = mapOf(
            "Lun" to 6.5f,
            "Mar" to 7.2f,
            "Mié" to 6.8f,
            "Jue" to 7.5f,
            "Vie" to 8.0f,
            "Sáb" to 9.2f,
            "Dom" to 8.5f
        )
        val promedio = horasPorDia.values.average()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            TimeText(
                modifier = Modifier
                    .align(Alignment.TopCenter),
                timeTextStyle = TimeTextDefaults.timeTextStyle(
                    color = Color.White
                )
            )

            ScalingLazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 20.dp)
                    .clip(RoundedCornerShape(30.dp)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(
                        text = "Tiempo dormido",
                        style = MaterialTheme.typography.title3,
                        color = Color(0xFF8000FF)
                    )
                }
                item {
                    Card (
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        onClick = {}) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${totalSueño.first}h ${totalSueño.second}min",
                                style = MaterialTheme.typography.title2,
                                color = Color.White
                            )
                            Text(
                                text = "Objetivo: 8hrs",
                                style = MaterialTheme.typography.caption2,
                                color = Color.LightGray
                            )
                        }
                    }
                }
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        onClick = {}) {
                        Column(
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(Color(0xFF90CAF9), CircleShape)
                                    )
                                    Text(
                                        text = "${tiempoLigero.first}h ${tiempoLigero.second}min",
                                        style = MaterialTheme.typography.caption3,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Ligero",
                                        style = MaterialTheme.typography.caption2,
                                        color = Color.Gray
                                    )
                                }
                                Column (horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(Color(0xFF6A1B9A), CircleShape)
                                    )
                                    Text(
                                        text = "${tiempoProfundo.first}h ${tiempoProfundo.second}min",
                                        style = MaterialTheme.typography.caption3,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Profundo",
                                        style = MaterialTheme.typography.caption2,
                                        color = Color.Gray
                                    )
                                }
                            }
                            Spacer (modifier = Modifier.height(8.dp))

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(40.dp)
                            ) {
                                BarraSuenoAjustada(fases)
                            }
                            Row (
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                            Text(
                                text = inicioHora,
                                style = MaterialTheme.typography.caption3,
                                color = Color.Gray
                            )
                            Text(
                                text = finHora,
                                style = MaterialTheme.typography.caption3,
                                color = Color.Gray
                            )
                        }
                        }
                    }
                }
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        onClick = {}) {
                        Column(
                            modifier = Modifier.padding(8.dp)
                        ) { // Título
                            Text(
                                text = "Sueño semanal",
                                style = MaterialTheme.typography.caption2,
                                color = Color.White,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )

// Gráfico con scroll horizontal
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(70.dp)
                                    .horizontalScroll(rememberScrollState()), // Scroll horizontal
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.Bottom
                            ) {
                                horasPorDia.forEach { (dia, horas) ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.width(25.dp) // Ancho por barra
                                    ) { // Barra de horas
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height((horas * 6).dp)
                                                .background(
                                                    color = if (horas >= 8) Color(0xFF9C27B0)
                                                    else if (horas >= 7) Color(0xFFDAB0FF)
                                                    else Color(0xFFF44336),
                                                    shape = RoundedCornerShape(4.dp)
                                                ),
                                            contentAlignment = Alignment.TopCenter
                                        ) {
                                            Text(
                                                text = "%.1f".format(horas),
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(top = 2.dp)
                                            )
                                        } // Día de la semana
                                        Text(
                                            text = dia,
                                            style = MaterialTheme.typography.caption3,
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            } // Promedio semanal
                            Text(
                                text = "Promedio: ${"%.1f".format(promedio)} hrs",
                                style = MaterialTheme.typography.caption2,
                                color = Color.LightGray,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
                item {
                    Button(
                        onClick = { navController.navigate("MenuPrincipal") },
                        modifier = Modifier
                            .padding(8.dp)
                            .width(120.dp)
                            .height(30.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFF8A2BE2)
                        )
                    ) {
                        Text("Volver", style = MaterialTheme.typography.caption1)
                    }
                }
            }
        }
}

@Composable
fun BarraSuenoAjustada(fases: List<SleepPhase>) {
    val inicioMinutos = fases.minOfOrNull { it.startMinutes } ?: 0
    val finMinutos = fases.maxOfOrNull { it.endMinutes } ?: 0
    val duracionTotal = (finMinutos - inicioMinutos).toFloat()

    Canvas(modifier = Modifier.fillMaxSize() .clip(RoundedCornerShape(2.dp))) {
        val widthPerMinute = size.width / duracionTotal

// 1. Primero dibujamos el fondo
        drawRect(color = Color(0xFF2E2E2E), size = size)

// 2. Dibujamos las fases de sueño (esto va ANTES de las líneas horarias)
        fases.forEach { fase -> val startX = (fase.startMinutes - inicioMinutos) * widthPerMinute
            val endX = (fase.endMinutes - inicioMinutos) * widthPerMinute
            drawRect(
                color = fase.color,
                topLeft = Offset(x = startX, y = 0f),
                size = androidx.compose.ui.geometry.Size(
                    width = endX - startX,
                    height = size.height
                )
            )
        } // 3. Ahora dibujamos las líneas horarias (sobre las fases)
        val primeraHora = (inicioMinutos / 60) + 1
        val ultimaHora = finMinutos / 60

        for (hora in primeraHora..ultimaHora) {
            val minutosHora = hora * 60
            if (minutosHora in inicioMinutos..finMinutos) {
                val posX = (minutosHora - inicioMinutos) * widthPerMinute

// Línea vertical semi-transparente
                drawLine(
                    color = Color.Gray,
                    start = Offset(x = posX, y = 0f),
                    end = Offset(x = posX, y = size.height),
                    strokeWidth = 1f
                )

// Marcador inferior más visible
                drawLine(
                    color = Color.Gray,
                    start = Offset(x = posX, y = size.height - 6.dp.toPx()),
                    end = Offset(x = posX, y = size.height),
                    strokeWidth = 2f
                )
            }
        }
    }
}


data class Song(
    val title: String,
    val artist: String,
    val albumImage: Int,
    val audioResId: Int
)

val songList = listOf(
    Song("No pole", "Don Toliver", R.drawable.img, R.raw.song1),
    Song("Noragami", "Artista desconocido", R.drawable.outline_ecg_heart_24, R.raw.song2),
    Song("Do for love","Tupac", R.drawable.baseline_bedtime_24, R.raw.song3)
)

object PlayerManager {
    var mediaPlayer: MediaPlayer? = null
    var currentSongResId: Int? = null

    fun initialize(context: Context, audioResId: Int, volume: Float) {
        if (mediaPlayer == null || currentSongResId != audioResId) {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(context, audioResId).apply {
                setVolume(volume, volume)
                isLooping = false
            }
            currentSongResId = audioResId
        }
    }

    fun play() = mediaPlayer?.start()
    fun pause() = mediaPlayer?.pause()
    fun stop() = mediaPlayer?.stop()
    fun seekTo(position: Int) = mediaPlayer?.seekTo(position)
    fun setVolume(vol: Float) = mediaPlayer?.setVolume(vol, vol)
    fun isPlaying(): Boolean = mediaPlayer?.isPlaying ?: false
    fun getDuration(): Int = mediaPlayer?.duration ?: 1
    fun getCurrentPosition(): Int = mediaPlayer?.currentPosition ?: 0
}

@Composable
fun Music(navController: NavController, sharedVolume: MutableState<Float>) {
    val context = LocalContext.current // new
    var currentSongIndex by remember { mutableStateOf(0) }
    var isPlaying by rememberSaveable { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }

    val currentSong = songList[currentSongIndex]

    LaunchedEffect(sharedVolume.value) {
        PlayerManager.setVolume(sharedVolume.value)
    }

    LaunchedEffect(isPlaying) {
        while (isPlaying && PlayerManager.isPlaying()) {
            progress = PlayerManager.getCurrentPosition().toFloat() / PlayerManager.getDuration()
            if (progress >= 1f) {
                isPlaying = false
                progress = 1f
            }
            delay(200L)
        }
    }

    Scaffold(timeText = { TimeText() }) {
        Image(
            painter = painterResource(id = currentSong.albumImage),
            contentDescription = "Album",
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.3f),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = currentSong.title, modifier = Modifier.padding(top = 12.dp))
            Text(text = currentSong.artist, color = Color.Gray)
            Row(
                modifier = Modifier.padding(top = 20.dp, bottom = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (currentSongIndex > 0) {
                            currentSongIndex--
                            progress = 0f
                            PlayerManager.initialize(context, songList[currentSongIndex].audioResId, sharedVolume.value)
                            if (isPlaying) PlayerManager.play()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Transparent
                    ), modifier = Modifier.padding(end = 10.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_arrow_circle_left_24),
                        contentDescription = "Previous"
                    )
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(50.dp)
                        .drawBehind {
                            val strokeWidth = 2.dp.toPx()
                            drawArc(
                                color = Color.Gray,
                                startAngle = -90f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = Color.Green,
                                startAngle = -90f,
                                sweepAngle = 360f * progress,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }
                ) {
                    Button(
                        onClick = {
                            PlayerManager.initialize(context, currentSong.audioResId, sharedVolume.value)

                            if (isPlaying) {
                                isPlaying = false
                                PlayerManager.pause()
                            } else {
                                // Si la canción ya terminó, vuelve al inicio
                                if (progress >= 1f) {
                                    PlayerManager.seekTo(0)
                                    progress = 0f
                                }

                                isPlaying = true
                                PlayerManager.play()
                            }
                        },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                        modifier = Modifier.size(48.dp)
                    ) {
                        val icon = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow
                        Icon(
                            imageVector = icon,
                            contentDescription = if (isPlaying) "Pausar" else "Reproducir",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Button(
                    onClick = {
                        if (currentSongIndex < songList.size - 1) {
                            currentSongIndex++
                            progress = 0f
                            PlayerManager.initialize(context, songList[currentSongIndex].audioResId, sharedVolume.value)
                            if (isPlaying) PlayerManager.play()
                        }

                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Transparent
                    ),
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_arrow_circle_right_24),
                        contentDescription = "Next"
                    )
                }
            }
            Row {
                Button(
                    onClick = { navController.navigate("RutaDisp") },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor =
                            Color.Transparent
                    ),
                    modifier = Modifier.padding(end = 15.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_bookmark_heart_24),
                        contentDescription = "icono favoritos"
                    )
                }

                Button(
                    onClick = { navController.navigate("RutaVolum") },
                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                    modifier = Modifier.padding(start = 15.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_doorbell_chime_24),
                        contentDescription = "icono volumen"
                    )
                }
            }
        }
    }
}


@Composable
fun Volumen(sharedVolume: MutableState<Float>) {
    var previousVolume by remember { mutableStateOf(1f) }
    Scaffold(timeText = { TimeText() }) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            contentAlignment = Alignment.Center
        ) {

            CircularSlider(
                value = sharedVolume.value,
                onValueChange = {
                    sharedVolume.value = it
                    PlayerManager.setVolume(it)
                },
                modifier = Modifier.size(200.dp)
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val icon = if (sharedVolume.value == 0f) Icons.Default.MusicOff else Icons.Default.MusicNote
                Icon(
                    imageVector = icon,
                    contentDescription = "Icono volumen",
                    tint = Color.White,
                    modifier = Modifier
                        .size(40.dp)
                        .clickable {
                            if (sharedVolume.value > 0f) {
                                previousVolume = sharedVolume.value
                                sharedVolume.value = 0f
                                PlayerManager.setVolume(0f)
                            } else {
                                val restored = if (previousVolume > 0f) previousVolume else 1f
                                sharedVolume.value = restored
                                PlayerManager.setVolume(restored)
                            }
                        }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Multimedia",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun Conectar() {
    var isSearching by remember { mutableStateOf(false) }
    var devicesFound by remember { mutableStateOf<List<String>?>(null) }
    var startSearch by remember { mutableStateOf(false) }

    if (startSearch) {
        LaunchedEffect(Unit) {
            delay(3000)
            val randomCount = (0..3).random()
            devicesFound = if (randomCount == 0) {
                emptyList()
            } else {
                List(randomCount) { i -> "Dispositivo ${i + 1}" }
            }
            isSearching = false
            startSearch = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Salida de audio",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    onClick = { /* Acción */ },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0x33FFFFFF)
                    ),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Bocina del reloj",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Green
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Button(
                    modifier = Modifier
                        .width(220.dp)
                        .height(36.dp),
                    onClick = {
                        isSearching = true
                        devicesFound = null
                        startSearch = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0x33FFFFFF)
                    ),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "Vincular dispositivo",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (isSearching) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 2.dp,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Buscando dispositivos...",
                            color = Color.White
                        )
                    }
                }
            }

            devicesFound?.let { list ->
                if (list.isEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No se encontraron dispositivos",
                            color = Color.White
                        )
                    }
                } else {
                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Dispositivos encontrados:",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    items(list) { device ->
                        Text(
                            text = device,
                            color = Color.White
                        )
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            isSearching = true
                            devicesFound = null
                            startSearch = true
                        },
                        modifier = Modifier.width(150.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0x33FFFFFF)
                        ),
                    ) {
                        Text(
                            text = "Buscar de nuevo",
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CircularSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val angleRange = 270f
    val startAngle = 135f

    var center by remember { mutableStateOf(Offset.Zero) }
    var radius by remember { mutableStateOf(0f) }
    Box(
        modifier = modifier
            .pointerInput(Unit) {
                detectDragGestures { change, _ ->
                    val touchPosition = change.position
                    val angle = atan2(
                        y = touchPosition.y - center.y,
                        x = touchPosition.x - center.x
                    ) * 180f / Math.PI

                    var correctedAngle = (angle + 360f) % 360f

                    if (correctedAngle < startAngle && correctedAngle > 45f) return@detectDragGestures

                    val sliderAngle = (correctedAngle - startAngle + 360f) % 360f
                    val newValue =
                        (sliderAngle / angleRange).coerceIn(0f.toDouble(), 1f.toDouble())
                    onValueChange(newValue.toFloat())
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 16f
            radius = size.minDimension / 2 - strokeWidth
            center = Offset(size.width / 2, size.height / 2)

            val arcSize = Size(radius * 2, radius * 2)
            val topLeft = Offset(center.x - radius, center.y - radius)

            drawArc(
                color = Color.DarkGray,
                startAngle = startAngle,
                sweepAngle = angleRange,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            drawArc(
                color = Color.Green,
                startAngle = startAngle,
                sweepAngle = angleRange * value,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun SimuladorPasosScreen(onBack: () -> Unit) {
    var steps by remember { mutableStateOf(0) }
    var running by remember { mutableStateOf(false) }
    val history = remember { mutableStateListOf<Int>() }
    LaunchedEffect(running) {
        if (running) {
            steps = 0
            history.clear()
            while (running) {
                delay(500L)
                val inc = Random.nextInt(1, 5)
                steps += inc
                history += inc
            }
        }
    }
    when {
        !running && steps == 0 -> InitialView(onStart = { running = true }, onBack = onBack)
        running -> SimulationView(steps = steps, onToggle = { running = !running })
        else -> SummaryView(
            steps = steps,
            history = history,
            onRestart = { running = true },
            onBack = onBack
        )
    }
}

@Composable
private fun InitialView(onStart: () -> Unit, onBack: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color.Green,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("Pasos", fontSize = 14.sp, color = Color.White)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onStart,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFAED581),
                    contentColor = Color.Black
                )
            ) {
                Text("▶ Iniciar", fontSize = 12.sp)
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onBack,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFF90CAF9),
                    contentColor = Color.Black
                )
            ) {
                Text("← Menú", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun SimulationView(steps: Int, onToggle: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color.Green,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("$steps pasos", fontSize = 20.sp, color = Color.White)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onToggle,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFF8A65),
                    contentColor = Color.Black
                )
            ) {
                Text("■ Detener", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun SummaryView(
    steps: Int,
    history: List<Int>,
    onRestart: () -> Unit,
    onBack: () -> Unit
) {
    val calories = (steps * 0.04).roundToInt()

    ScalingLazyColumn(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Icon(
                Icons.AutoMirrored.Filled.DirectionsRun,
                contentDescription = null,
                tint = Color(0xFFCDFF44),
                modifier = Modifier.size(32.dp)
            )
        }
        item {
            Text(
                "¡Buen trabajo!",
                fontSize = 16.sp,
                color = MaterialTheme.colors.primary
            )
        }
        item {
            Text(
                "Total: $steps pasos",
                fontSize = 14.sp,
                color = Color.White
            )
        }
        item {
            Text(
                "~ $calories kcal quemadas",
                fontSize = 12.sp,
                color = Color.LightGray
            )
        }
        item { Spacer(Modifier.height(8.dp)) }
        item {
            Text(
                "Historial de incrementos:",
                fontSize = 12.sp,
                color = Color.LightGray
            )
        }
        items(history)
        { inc ->
            Text("• +$inc", fontSize = 10.sp, color = Color.LightGray)
        }
        item {
            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = onRestart,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFAED581),
                        contentColor = Color.Black
                    )
                ) {
                    Text("▶", fontSize = 14.sp)
                }
                Button(
                    onClick = onBack,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF90CAF9),
                        contentColor = Color.Black
                    )
                ) {
                    Text("←", fontSize = 14.sp)
                }
            }
        }
    }
}


@Composable
fun ConfiguracionScreen(navController: NavController) {
    // 1. Crear el estado para la lista
    val scrollState = rememberScalingLazyListState()

    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = {
            // 2. Pasar el estado al PositionIndicator
            PositionIndicator(scalingLazyListState = scrollState)
        }
    ) {
        // 3. Usar el mismo estado en el ScalingLazyColumn
        ScalingLazyColumn(
            state = scrollState,
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Configuración",
                    style = MaterialTheme.typography.title2,
                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
                )
            }

            // Opciones de configuración
            item { OpcionConfiguracion(icon = Icons.Default.Brightness4, texto = "Brillo") }
            item { OpcionConfiguracion(icon = Icons.Default.VolumeUp, texto = "Sonido") }
            item { OpcionConfiguracion(icon = Icons.Default.Notifications, texto = "Notificaciones") }
            item { OpcionConfiguracion(icon = Icons.Default.ScreenLockLandscape, texto = "Pantalla siempre activa") }

            item {
                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Volver")
                }
            }
        }
    }
}

@Composable
fun OpcionConfiguracion(icon: ImageVector, texto: String) {
    Card(
        onClick = { /* Acción al seleccionar */ },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = texto,
                style = MaterialTheme.typography.body1
            )
        }
    }
}






@Composable
fun ReactionGame() {
    var isReady by remember { mutableStateOf(false) }
    var gameMessage by remember { mutableStateOf("Espera...") }
    var backgroundColor by remember { mutableStateOf(Color.Red) }
    var gameRunning by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            gameRunning = false
            backgroundColor = Color.Red
            gameMessage = "Espera..."
            val delayTime = Random.nextLong(2000, 5000)
            delay(delayTime)
            isReady = true
            gameRunning = true
            backgroundColor = Color.Green
            gameMessage = "¡Toca ahora!"
            val startTime = System.currentTimeMillis()
            delay(1000) // 1 segundo para tocar
            if (gameRunning) {
                gameMessage = "Muy lento 😞"
                delay(2000)
                isReady = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .clickable {
                if (isReady) {
                    gameMessage = "¡Bien hecho! 🎉"
                } else {
                    gameMessage = "¡Demasiado pronto! 😬"
                }
                isReady = false
                gameRunning = false
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = gameMessage,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun Navegacion(){
    val navController =  rememberSwipeDismissableNavController()
    val volume = remember { mutableStateOf(1f) }
    SwipeDismissableNavHost(navController, startDestination = "RutaCara"){

        composable("RutaMusic") { Music(navController, sharedVolume = volume) }
        composable("RutaVolum") { Volumen(sharedVolume = volume) }
        composable("RutaNav") {pantallaNavegacion(navController)}
        composable("RutaCalculadora") {calculadora(navController)}
        composable("RutaCara") {caratula(navController)}
        composable("RutaPantallas") {listaPantallas(navController)}
        composable("RutaTemp") {TemporizadorScreen(navController)}
        composable("RutaLatidos") { SimuladorLatidosScreen(navController)}
        composable("RutaIMC") { IMCalculator(navController)}
        composable("RutaSue") { Sueño(navController)}
        composable("RutaDisp") { Conectar()}
        composable("RutaPasos") { SimuladorPasosScreen(onBack ={navController.navigate("RutaNav")})}
        composable("RutaConfig") { ConfiguracionScreen(navController)}
        composable("RutaGame") { ReactionGame()}





        composable("RutaUno") {pantalla1(navController)}
        composable("RutaDos") {pantalla2(navController)}
        composable("RutaTres") {pantalla3(navController)}
        composable("RutaCuatro") {pantalla4(navController)}
        composable("RutaCinco") {pantalla5(navController)}
        composable("RutaSeis") {pantalla6(navController)}
        composable("RutaSiete") {pantalla7(navController)}
        composable("RutaOcho") {pantalla8(navController)}
    }
}

@Composable
fun listaPantallas (navController: NavController){
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaUno") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 1")
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaDos") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 2")
            }

        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaTres") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 3")
            }


        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaCuatro") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 4")
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaCinco") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 5")
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaSeis") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 6")
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaSiete") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 7")
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item {
            Button(
                modifier = Modifier
                    .width(150.dp),
                onClick = { navController.navigate("RutaOcho") },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("Pantalla 8")
            }
        }
    }
}


@Composable
fun pantallaNavegacion(navController: NavController){
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaCalculadora")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_calculate_24),
                        contentDescription = "Ícono de calculadora"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Calculadora")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaPantallas")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_broken_image_24),
                        contentDescription = "Ícono de pantalla"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Pantallas")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaTemp")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_av_timer_24),
                        contentDescription = "Ícono de Temp"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Temporizador")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaLatidos")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_ecg_heart_24),
                        contentDescription = "Ícono de latidos"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Pulsos")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaIMC")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_123_24),
                        contentDescription = "Ícon imc"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("IMC")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaSue")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_bedtime_24),
                        contentDescription = "Ícon sue"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Dormir")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaMusic")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_bigtop_updates_24),
                        contentDescription = "Ícono de musica"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Musica")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaPasos")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_directions_run_24),
                        contentDescription = "Ícon paso"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Pasos")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaConfig")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_android_24),
                        contentDescription = "Ícon config"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Configuracion")
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
        }
        item{
            Button (
                modifier = Modifier
                    .width(150.dp),
                onClick = {navController.navigate("RutaGame")},
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_games_24),
                        contentDescription = "Ícon game"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Juego")
                }
            }
        }

    }

}



@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun Vistaprevia(){
    Navegacion()
}

@Composable
fun SimuladorLatidosScreen(navController: NavController) {
    var latidos by remember { mutableStateOf(0) }
    var activo by remember { mutableStateOf(false) }
    val historial = remember { mutableStateListOf<Int>() }

    LaunchedEffect(activo) {
        if (activo) {
            latidos = 0
            historial.clear()
            while (activo) {
                delay(10000L) // cada segundo/min menos tres "0" y es igual a los segundos
                val incremento = Random.nextInt(60, 100) // simulación de pulso por minuto
                latidos += incremento
                historial += incremento
            }
        }
    }
    when {
        !activo && latidos == 0 -> VistaInicialLatidos(
            onStart = { activo = true },
            onBack = { navController.popBackStack() }
        )
        activo -> VistaLatidos(latidos = latidos, onToggle = { activo = !activo })
        else -> ResumenLatidos(
            latidos = latidos,
            historial = historial,
            onRestart = { activo = true },
            onBack = { navController.popBackStack() }
        )
    }
}

@Composable
fun VistaInicialLatidos(onStart: () -> Unit, onBack: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Favorite, // Corazón
                contentDescription = null,
                tint = Color.Red,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("Latidos", fontSize = 14.sp, color = Color.White)

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = onStart,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFFCDD2),
                    contentColor = Color.Black
                )
            ) {
                Text("❤️ Iniciar", fontSize = 12.sp)
            }
            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onBack,
                modifier = Modifier.size(80.dp, 32.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Green,
                    contentColor = Color.Black
                )
            ) {
                Text("← Menú", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun VistaLatidos(latidos: Int, onToggle: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            val context = LocalContext.current
            Image(
                painter = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(context)
                        .data(R.drawable.heart3)
                        .decoderFactory(ImageDecoderDecoder.Factory())
                        .build()
                ),
                contentDescription = "Corazón latiendo",
                modifier = Modifier.size(100.dp)
            )
            Text("$latidos latidos", fontSize = 20.sp, color = Color.White)

            Button(
                onClick = onToggle,
                modifier = Modifier.size(80.dp, 40.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFF8A65),
                    contentColor = Color.Black
                )
            ) {
                Text("■ Detener", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun ResumenLatidos(
    latidos: Int,
    historial: List<Int>,
    onRestart: () -> Unit,
    onBack: () -> Unit
) {
    val promedio = if (historial.isNotEmpty()) (latidos.toFloat() / historial.size).roundToInt() else 0

    ScalingLazyColumn(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Icon(
                Icons.Default.Favorite,
                contentDescription = null,
                tint = Color.Red,
                modifier = Modifier.size(32.dp)
            )
        }
        item {
            Text("¡Latidos registrados!", fontSize = 16.sp, color = Color.Red)
        }
        item {
            Text("Total: $latidos latidos", fontSize = 14.sp, color = Color.White)
        }
        item {
            Text("Promedio: $promedio por minuto", fontSize = 12.sp, color = Color.LightGray)
        }
        item { Spacer(Modifier.height(8.dp)) }
        item {
            Text("Historial:", fontSize = 12.sp, color = Color.LightGray)
        }
        items(historial) { h ->
            Text("• +$h", fontSize = 10.sp, color = Color.LightGray)
        }
        item {
            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = onRestart,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFFFCDD2),
                        contentColor = Color.Black
                    )
                ) {
                    Text("❤️", fontSize = 14.sp)
                }
                Button(
                    onClick = onBack,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF90CAF9),
                        contentColor = Color.Black
                    )
                ) {
                    Text("←", fontSize = 14.sp)
                }
            }
        }
    }
}
