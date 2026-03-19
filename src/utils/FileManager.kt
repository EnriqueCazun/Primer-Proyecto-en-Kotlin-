package utils

import java.io.File

object FileManager {

    fun guardarFactura(factura: String) {

        val archivo = File("factura.txt")

        archivo.appendText("\n$factura\n")

    }

}