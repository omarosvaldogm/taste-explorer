package com.example.tasteexplorer

import java.io.Serializable

data class Recomendacion(
    val id: String = "",
    val id_categoria: String = "",
    val id_dificultad: String = "",
    var nombre_dificultad: String = "",
    val duracion: String = "",
    val imagen: String = "",
    val procedimiento: String = "",
    val ingredientes: String = "",
    val nombre: String = "",
    var isFavorite: Boolean = false // Indicador de favoritos
) : Serializable {
    constructor() : this("", "", "", "", "", "", "", "", "")
}