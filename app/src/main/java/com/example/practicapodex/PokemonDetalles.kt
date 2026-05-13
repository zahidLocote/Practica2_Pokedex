package com.example.practicapodex

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class PokemonDetalles : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val id = intent.getIntExtra("id", 0)
        val generacion = intent.getIntExtra("generacion", 0)
        val tipo1 = intent.getStringExtra("tipo1") ?: ""
        val tipo2 = intent.getStringExtra("tipo2") ?: ""
        val hp = intent.getIntExtra("hp", 0)
        val ataque = intent.getIntExtra("ataque", 0)
        val defensa = intent.getIntExtra("defensa", 0)
        val ataqueEspecial = intent.getIntExtra("ataqueEspecial",0)
        val defensaEspecial = intent.getIntExtra("defensaEspecial",0)
        val velocidad = intent.getIntExtra("velocidad", 0)
        val legendario = intent.getBooleanExtra("legendario", false)

        setContent {
            Surface {
                PokemonDetallesScreen(
                    nombre,
                    id,
                    generacion,
                    tipo1,
                    tipo2,
                    hp,
                    ataque,
                    defensa,
                    ataqueEspecial,
                    defensaEspecial,
                    velocidad,
                    legendario
                )
            }
        }
    }
}

@Composable
fun PokemonDetallesScreen(
    nombre: String,
    id: Int,
    generacion: Int,
    tipo1: String,
    tipo2: String,
    hp: Int,
    ataque: Int,
    defensa: Int,
    ataqueEspecial: Int,
    defensaEspecial: Int,
    velocidad: Int,
    legendario: Boolean
){
    val context = LocalContext.current

    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = { (context as Activity).finish() },
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow, contentColor = Color.Black),
            border = BorderStroke(width = 1.dp, color = Color.Black)
        ) {
            Text(text = "< Volver", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Generación: $generacion", fontSize = 25.sp)
        Text("No. de Pokedex: $id", fontSize = 30.sp)
        Text("$nombre", fontSize = 30.sp,fontWeight = FontWeight.Black, fontStyle = FontStyle.Italic)
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 230.dp).padding(horizontal = 10.dp).border(width = 2.dp,color = Color.Black).background(color = Color.LightGray),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text("Tipos: $tipo1 / $tipo2" , fontSize = 20.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text("HP: $hp", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ataque: $ataque", fontSize = 20.sp)

            Spacer(modifier = Modifier.width(12.dp))

            Image(
                modifier = Modifier.size(80.dp),
                painter = painterResource(R.drawable.physical),
                contentDescription = "physical"
            )
            Spacer(modifier = Modifier.width(12.dp))

            Text("Defensa: $defensa", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text("Atq. Esp: $ataqueEspecial", fontSize = 20.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Image(
                modifier = Modifier.size(80.dp),
                painter = painterResource(R.drawable.special),
                contentDescription = "Special"
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text("Def. Esp: $defensaEspecial", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text("Velocidad: $velocidad", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text(if (legendario) "Legendario" else "Común" ,fontSize = 20.sp)
    }
}