package com.example.mysuperduperlayout

import android.graphics.Color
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mysuperduperlayout.ui.theme.MySuperDuperLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MySuperDuperLayoutTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

// Testing lot of things
//@Composable
//fun MiComposable(){
//    Column(
//        modifier = Modifier
//            .padding(30.dp, 60.dp)
//            .background(androidx.compose.ui.graphics.Color.Cyan)
//            .padding(20.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = "Encabezado",
//            fontSize = 36.sp,
//            fontWeight = FontWeight.Bold
//        )
//        Text (
//            text = "Hola 2"
//        )
//        Button(
//            onClick = { },
//            modifier = Modifier
//                .fillMaxWidth()
//                //.padding(40.dp)
//                .background(androidx.compose.ui.graphics.Color.Gray)
//        ) {
//            Icon(
//                imageVector = Icons.Default.Menu,
//                contentDescription = "Hamburguesas"
//            )
//            Text(
//                text = "Hamburguesas",
//                color = androidx.compose.ui.graphics.Color.Black
//            )
//
//        }
//    }
//}

// Testing

//
//@Composable
//fun ZAWARUDOOO () {
//    Row(
//        modifier = Modifier
//            .padding(20.dp)
//            .fillMaxWidth()
//            .clip(RoundedCornerShape(20.dp))
//            .background(androidx.compose.ui.graphics.Color.Cyan)
//            .padding(20.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Icon(
//            imageVector = Icons.Default.List,
//            contentDescription = "Hamburguesas",
//            tint = androidx.compose.ui.graphics.Color.Black,
//            modifier = Modifier
//                .height(30.dp)
//                .width(50.dp)
//        )
//        Text ("Hamburguesas")
//    }
//}

@Composable
fun MiExamen(){

    Column( // Parent
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color.White)
            //.padding(20.dp, 40.dp)
    ) {
        Row( // Header
            modifier = Modifier
                .background(androidx.compose.ui.graphics.Color.DarkGray)
                .fillMaxWidth()
                .height(25.dp)
        ) { }

        Column( // Body of app
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize()
        ) {
            Row( // Encabezado
                modifier = Modifier
                    .fillMaxWidth()
                    .background(androidx.compose.ui.graphics.Color.Cyan)
                    .padding(15.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Encabezado",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Row(    // Cajas
                modifier = Modifier
                    .weight(3f)
            ) {
                Box( // Caja 1
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight()
                        .background(androidx.compose.ui.graphics.Color.Yellow)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Caja 1")
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .padding(10.dp)
                        ) {
                            Text("Acción")
                        }
                    }

                }
                Box( // Caja 2
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight()
                        .background(androidx.compose.ui.graphics.Color.Green)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Caja 2")
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .padding(10.dp)
                        ) {
                            Text("Acción")
                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .weight(3f)
                    .background(androidx.compose.ui.graphics.Color.LightGray)

            ) {
                Text(
                    "Lista de Elementos",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(10.dp, 5.dp)
                )
                val food = listOf("Hamburguesa", "Pizza", "Tacos", "Sushi", "Esto es un easter egg: El salmón cantante canta en todas partes")
                LazyColumn(
                    //modifier = Modifier.fillMaxSize()
                ) {
                    items(food){ f ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(5.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(androidx.compose.ui.graphics.Color.Gray)
                                .padding(15.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.List,
                                contentDescription = "lista"
                            )
                            Text(f)
                        }
                    }

                }
            }
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .background(androidx.compose.ui.graphics.Color.Magenta),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "Pie de Página",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }



}

@Preview(
    showBackground = true,
    showSystemUi = true
    )
@Composable
fun GreetingPreview(
) {
    MySuperDuperLayoutTheme {
        //MiComposable()
        //MiComposableHorizontal()
        //MiComposableZ()
        MiExamen()
    }
}