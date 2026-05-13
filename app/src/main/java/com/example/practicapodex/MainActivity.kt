package com.example.practicapodex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practicapodex.models.Pokemon
import com.example.practicapodex.ui.theme.PracticaPodexTheme
import com.example.practicapodex.viewmodels.MainViewModel
import android.content.Intent


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaPodexTheme {
                Surface() {
                    PokedexLayout()
                }

            }
        }
    }
}

@Composable
fun PokedexLayout( MVM: MainViewModel = viewModel()) {

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        MVM.cargarPokemon(context)
    }
    val pokemonList by MVM.pokemonList.collectAsState()

    val textoBuscar by MVM.textoBuscar.collectAsState()
    val tipos by MVM.typesList.collectAsState()
    val tipoSeleccionado by MVM.tipoSeleccionado.collectAsState()

    val pokemonFont = FontFamily(Font(R.font.pokemonsolid))

    Column(modifier = Modifier.background(color = Color.White)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 30.dp)
        ) {
            Image(
                modifier = Modifier.size(120.dp).padding(horizontal = 10.dp),
                painter = painterResource(R.drawable.pokemoncenter),
                contentDescription = "Pokemon Center Ball",
            )
            Box(
                modifier = Modifier.padding(top = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Pokedex",
                    fontSize = 68.sp,
                    color = Color.Black,
                    fontFamily = pokemonFont,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = "Pokedex",
                    fontSize = 58.sp,
                    color = Color.Red,
                    fontFamily = pokemonFont,
                    letterSpacing = 6.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.Center) {

            PokemonFilter( value = textoBuscar, onValueChange = { MVM.buscarPokemon(it)},
                opciones = tipos, tipoSeleccionado = tipoSeleccionado, onTipoSeleccionado = {MVM.tipoSeleccionadoBuscar(it)})
        }
        PokemonInformation(pokemonList)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonFilter(value: String, onValueChange: (String) -> Unit, opciones: List<String>, tipoSeleccionado: String, onTipoSeleccionado: (String) -> Unit){

    var expanded by remember { mutableStateOf(false) }

    TextField( modifier = Modifier.width(250.dp).height(56.dp) ,
        value = value,
        onValueChange = {onValueChange(it)},
        singleLine = true,
        placeholder = {Text("Busca un pokemon")},
        colors = TextFieldDefaults.colors(focusedContainerColor = Color.LightGray, unfocusedContainerColor = Color.LightGray,)
        )

    Spacer(modifier = Modifier.padding(5.dp))


    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {

        TextField(
            value = tipoSeleccionado,
            onValueChange = {},
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier.menuAnchor(),
            colors = TextFieldDefaults.colors(focusedContainerColor = Color.LightGray, unfocusedContainerColor = Color.LightGray,)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            opciones.forEach { opcion ->

                DropdownMenuItem(
                    text = { Text(opcion, fontSize = 20.sp) },
                    onClick = {
                        onTipoSeleccionado(opcion)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun PokemonInformation( pokemonList: List<Pokemon>){
    LazyColumn(modifier = Modifier.fillMaxWidth().background(color = Color.White).padding(5.dp).border(width = 4.dp, color = Color.Black)) {
        items(pokemonList){ pokemon ->
            PokemonCard(pokemon)
        }
    }
}

@Composable
fun PokemonCard(pokemon: Pokemon){
    Row(modifier = Modifier.fillMaxWidth().padding(10.dp).border(width = 2.dp,color = Color.Black).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val context = LocalContext.current

        Column(modifier = Modifier.weight(1f)) {

            Text(text = "ID: ${pokemon.id}   ${pokemon.nombre}", fontSize = 26.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Row {
                Box(modifier = Modifier.background(getTypeColor(pokemon.tipo1)).padding(horizontal = 10.dp,vertical = 4.dp)) {
                    Text(text = pokemon.tipo1, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                if (pokemon.tipo2.isNotBlank()) {
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(modifier = Modifier.background(getTypeColor(pokemon.tipo2)).padding(horizontal = 10.dp, vertical = 4.dp)) {
                        Text(text = pokemon.tipo2, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Button(modifier = Modifier.width(90.dp).height(70.dp), shape = RectangleShape,colors = ButtonDefaults.buttonColors(containerColor = Color.Blue, contentColor = Color.White),
            onClick = { val intent = Intent(context, PokemonDetalles::class.java)
                intent.putExtra("nombre", pokemon.nombre)
                intent.putExtra("id", pokemon.id)
                intent.putExtra("generacion", pokemon.generacion)
                intent.putExtra("tipo1", pokemon.tipo1)
                intent.putExtra("tipo2", pokemon.tipo2)
                intent.putExtra("hp", pokemon.hp)
                intent.putExtra("ataque", pokemon.ataque)
                intent.putExtra("defensa", pokemon.defensa)
                intent.putExtra("ataqueEspecial", pokemon.ataqueEspecial)
                intent.putExtra("defensaEspecial", pokemon.defensaEspecial)
                intent.putExtra("velocidad", pokemon.velocidad)
                intent.putExtra(
                    "generacion",
                    pokemon.generacion
                )
                intent.putExtra(
                    "legendario",
                    pokemon.legendario
                )
                context.startActivity(intent)}) {
            Text(text = "Ver", fontSize = 25.sp)
        }
    }
}


@Composable
fun getTypeColor(type: String): Color {

    return when(type.lowercase()) {
        "grass" -> colorResource(R.color.grass)
        "fire" -> colorResource(R.color.fire)
        "water" -> colorResource(R.color.water)
        "electric" -> colorResource(R.color.electric)
        "poison" -> colorResource(R.color.poison)
        "ground" -> colorResource(R.color.ground)
        "rock" -> colorResource(R.color.rock)
        "steel" -> colorResource(R.color.steel)
        "ice" -> colorResource(R.color.ice)
        "dragon" -> colorResource(R.color.dragon)
        "ghost" -> colorResource(R.color.ghost)
        "psychic" -> colorResource(R.color.psychic)
        "fighting" -> colorResource(R.color.fighting)
        "bug" -> colorResource(R.color.bug)
        "flying" -> colorResource(R.color.flying)
        "dark" -> colorResource(R.color.dark)
        "fairy" -> colorResource(R.color.fairy)
        else -> colorResource(R.color.normal)
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PracticaPodexTheme {
        PokedexLayout()
    }
}