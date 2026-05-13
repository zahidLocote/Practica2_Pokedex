package com.example.practicapodex.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import com.example.practicapodex.R
import com.example.practicapodex.models.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel : ViewModel() {

    private var listaPrincipal = listOf<Pokemon>()
    private val _pokemonList = MutableStateFlow<List<Pokemon>>(emptyList())

    val pokemonList = _pokemonList.asStateFlow()

    val textoBuscar =MutableStateFlow("")

    private val _typesList = MutableStateFlow<List<String>>(emptyList())

    val typesList = _typesList.asStateFlow()

    val tipoSeleccionado = MutableStateFlow("Todos")

    fun cargarPokemon(context: Context) {

        val inputStream = context.resources.openRawResource(R.raw.pokemon)

        val lineas = inputStream.bufferedReader().readLines()

        val listaTemporal = mutableListOf<Pokemon>()

        lineas.drop(1).forEach {linea ->

            val data = linea.split(",")

            if (data.size >= 4) {

                listaTemporal.add(
                    Pokemon(
                        id = data[0].toInt(),
                        nombre = data[1],
                        tipo1 = data[2],
                        tipo2 = data[3],

                        hp = data[5].toInt(),
                        ataque = data[6].toInt(),
                        defensa = data[7].toInt(),
                        ataqueEspecial = data[8].toInt(),
                        defensaEspecial = data[9].toInt(),
                        velocidad = data[10].toInt(),
                        generacion = data[11].toInt(),
                        legendario = data[12].toBoolean()
                    )
                )
            }
        }

        listaPrincipal = listaTemporal

        val tipos = mutableSetOf<String>()
        listaPrincipal.forEach { pokemon ->

            tipos.add(pokemon.tipo1)

            if (pokemon.tipo2.isNotBlank()) {

                tipos.add(pokemon.tipo2)
            }
        }
        _typesList.value = listOf("Todos") + tipos.sorted()

        _pokemonList.value = listaPrincipal
    }
    fun buscarPokemon(text: String) {

        textoBuscar.value = text

        filtrarPokemon()
    }
    fun tipoSeleccionadoBuscar(type: String) {

        tipoSeleccionado.value = type

        filtrarPokemon()
    }

    private fun filtrarPokemon() {

        _pokemonList.value = listaPrincipal.filter { pokemon ->

            val coincideNombre = pokemon.nombre.contains(textoBuscar.value, ignoreCase = true)

            val coincideTipo = tipoSeleccionado.value == "Todos" || pokemon.tipo1.equals(tipoSeleccionado.value, ignoreCase = true) || pokemon.tipo2.equals(tipoSeleccionado.value,ignoreCase = true)

            coincideNombre && coincideTipo
        }
    }
}