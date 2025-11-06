package com.example.tasteexplorer

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class RecomendacionIA(
    val nombre: String = "",
    val duracion: String = "",
    var nombre_dificultad: String = "",
    val imagen: String = "",
) : java.io.Serializable