package services

import models.Producto

class Inventario {

    val productos = mutableListOf(
        Producto(1,"RAM",999.0,1),
        Producto(2,"Mouse",25.0,10),
        Producto(3,"Teclado",50.0,7),
        Producto(4,"Monitor",300.0,3),
        Producto(5,"Computadora",300.0, 5)
    )

    fun mostrarProductos(){

        println("\n--- PRODUCTOS DISPONIBLES ---")

        productos.forEach{
            println("${it.id}. ${it.nombre} | Precio: ${it.precio} | Stock: ${it.stock}")
        }

    }

    fun buscarProducto(id:Int): Producto?{
        return productos.find{it.id == id}
    }

}