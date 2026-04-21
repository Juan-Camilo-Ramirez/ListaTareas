package com.example.listadetareas

data class Tarea (
    val id : Int,
    val title : String,
    var complete : Boolean = false,
)