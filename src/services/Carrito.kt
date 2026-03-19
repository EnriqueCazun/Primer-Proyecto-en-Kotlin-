package services

import models.ItemCarrito
import models.Producto

class Carrito {

    private val items = mutableListOf<ItemCarrito>()

    fun agregarProducto(producto: Producto, cantidad:Int){

        val existente = items.find { it.producto.id == producto.id }

        if(existente != null){
            existente.cantidad += cantidad
        }else{
            items.add(ItemCarrito(producto,cantidad))
        }

    }

    fun buscarItem(id:Int): ItemCarrito?{
        return items.find { it.producto.id == id }
    }

    fun eliminarProducto(id:Int){
        items.removeIf { it.producto.id == id }
    }

    fun mostrarCarrito(){

        println("\n--- CARRITO ---")

        if(items.isEmpty()){
            println("El carrito está vacío")
            return
        }

        items.forEach{
            println("${it.producto.nombre} | Cantidad: ${it.cantidad} | Precio: ${it.producto.precio} | Total: ${it.total()}")
        }

        println("Total: ${totalGeneral()}")
    }

    fun totalGeneral():Double{
        return items.sumOf { it.total() }
    }

    fun obtenerItems():List<ItemCarrito>{
        return items
    }

}