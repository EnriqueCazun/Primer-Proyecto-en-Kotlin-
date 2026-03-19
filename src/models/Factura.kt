package models

data class Factura(
    val items: List<ItemCarrito>,
    val subtotal: Double,
    val impuesto: Double,
    val total: Double
)