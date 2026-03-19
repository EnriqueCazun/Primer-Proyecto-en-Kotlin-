package models

data class Producto(
    val id: Int,
    val nombre: String,
    var precio: Double,
    var stock: Int
)