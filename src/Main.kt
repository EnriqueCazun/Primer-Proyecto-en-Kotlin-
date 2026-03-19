import services.Carrito
import services.Inventario
import services.FacturacionService
import utils.FileManager
import utils.Logger
import utils.EmailSender

fun main(){

    val inventario = Inventario()
    val carrito = Carrito()
    val facturacion = FacturacionService()

    while(true){

        println("\n===== TIENDA =====")
        println("1. Ver productos")
        println("2. Agregar al carrito ")
        println("3. Ver carrito")
        println("4. Eliminar producto")
        println("5. Facturar")
        println("6. Salir")

        print("Seleccione opción: ")

        val opcion = readLine()?.toIntOrNull()

        try{

            when(opcion){

                1 -> inventario.mostrarProductos()

                2 -> {

                    inventario.mostrarProductos()

                    print("ID producto: ")
                    val id = readLine()?.toIntOrNull()

                    print("Cantidad: ")
                    val cantidad = readLine()?.toIntOrNull()

                    if(id != null && cantidad != null){

                        val producto = inventario.buscarProducto(id)

                        if(producto != null && producto.stock >= cantidad){

                            carrito.agregarProducto(producto,cantidad)

                            producto.stock -= cantidad

                            println("Producto agregado al carrito")

                        }else{
                            println("Stock insuficiente")
                        }

                    }else{
                        println("Datos inválidos")
                    }

                }

                3 -> carrito.mostrarCarrito()

                4 -> {

                    print("ID producto a eliminar: ")
                    val id = readLine()?.toIntOrNull()

                    if(id != null){

                        val item = carrito.buscarItem(id)

                        if(item != null){

                            item.producto.stock += item.cantidad

                            carrito.eliminarProducto(id)

                            println("Producto eliminado del carrito y stock actualizado")

                        }else{
                            println("Producto no está en el carrito")
                        }

                    }else{
                        println("ID inválido")
                    }

                }

                5 -> {

                    if(carrito.obtenerItems().isEmpty()){

                        println("El carrito está vacío")

                    }else{

                        val facturaTexto = facturacion.generarTextoFactura(carrito.obtenerItems())

                        println(facturaTexto)

                        FileManager.guardarFactura(facturaTexto)

                        println("Factura guardada en archivo.")

                        print("Ingrese correo para enviar factura: ")
                        val correo = readLine()

                        if(!correo.isNullOrBlank()){

                            EmailSender.enviarFactura(correo,facturaTexto)

                        }else{

                            println("Correo no válido, no se envió la factura.")

                        }

                    }

                }

                6 -> {

                    println("Gracias por usar la tienda.")
                    return

                }

                else -> println("Opción inválida")

            }

        }catch(e:Exception){

            Logger.log(e.message ?: "Error desconocido")
            println("Ocurrió un error. Revise el log.")

        }

    }

}