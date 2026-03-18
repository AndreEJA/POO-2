package run

fun main() {

    val producto1 = Producto("Arroz", 25.50, 10)
    val producto2 = Producto("Frijoles", 30.00, 8)
    val producto3 = Producto("Azúcar", 20.75, 15)
    val producto4 = Producto("Aceite", 55.00, 5)
    val producto5 = Producto("Jabón", 12.25, 20)

    fun mostrarProducto(producto: Producto) {
        println("Nombre: ${producto.nombre}")
        println("Precio: C$ ${producto.precio}")
        println("Cantidad: ${producto.cantidad}")
        println("\n")
    }
    mostrarProducto(producto1)
    mostrarProducto(producto2)
    mostrarProducto(producto3)
    mostrarProducto(producto4)
    mostrarProducto(producto5)
}