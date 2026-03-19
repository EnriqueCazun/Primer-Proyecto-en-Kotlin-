package services

import models.Factura
import models.ItemCarrito
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class FacturacionService {

    private val impuesto = 0.13

    fun generarFactura(items: List<ItemCarrito>): Factura{

        val subtotal = items.sumOf { it.total() }
        val iva = subtotal * impuesto
        val total = subtotal + iva

        val fecha = LocalDateTime.now()
        val formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

        println("\n====================================")
        println("           TIENDA TECH")
        println("      Sistema de Facturación")
        println("====================================")
        println("Fecha: ${fecha.format(formato)}")
        println("------------------------------------")

        println(String.format("%-15s %-10s %-10s %-10s","Producto","Cant","Precio","Total"))

        items.forEach {

            println(
                String.format(
                    "%-15s %-10d %-10.2f %-10.2f",
                    it.producto.nombre,
                    it.cantidad,
                    it.producto.precio,
                    it.total()
                )
            )

        }

        println("------------------------------------")
        println(String.format("%-25s %.2f","Subtotal:",subtotal))
        println(String.format("%-25s %.2f","IVA (13%):",iva))
        println(String.format("%-25s %.2f","TOTAL:",total))
        println("====================================")

        return Factura(items,subtotal,iva,total)

    }

    fun generarTextoFactura(items: List<ItemCarrito>): String {

        val subtotal = items.sumOf { it.total() }
        val iva = subtotal * impuesto
        val total = subtotal + iva

        val fecha = LocalDateTime.now()
        val formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

        val texto = StringBuilder()

        texto.append("\n====================================\n")
        texto.append("           TIENDA TECH\n")
        texto.append("        FACTURA DE COMPRA\n")
        texto.append("====================================\n")
        texto.append("Fecha: ${fecha.format(formato)}\n")
        texto.append("------------------------------------\n")

        texto.append(
            String.format(
                "%-15s %-10s %-10s %-10s\n",
                "Producto",
                "Cant",
                "Precio",
                "Total"
            )
        )

        for (item in items) {

            texto.append(
                String.format(
                    "%-15s %-10d %-10.2f %-10.2f\n",
                    item.producto.nombre,
                    item.cantidad,
                    item.producto.precio,
                    item.total()
                )
            )

        }

        texto.append("------------------------------------\n")
        texto.append(String.format("%-25s %.2f\n","Subtotal:",subtotal))
        texto.append(String.format("%-25s %.2f\n","IVA (13%):",iva))
        texto.append(String.format("%-25s %.2f\n","TOTAL:",total))
        texto.append("====================================\n")

        texto.append("Gracias por su compra.\n")

        return texto.toString()

    }

}