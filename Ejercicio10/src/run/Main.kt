package run

fun main() {

    val libro1 = Libro("Cien años de soledad", "Gabriel García Márquez", 1967)
    val libro2 = Libro("El principito", "Antoine de Saint-Exupéry", 1943)
    val libro3 = Libro("1984", "George Orwell", 1949)
    val libro4 = Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605)

    libro1.mostrarInformacion()
    libro2.mostrarInformacion()
    libro3.mostrarInformacion()
    libro4.mostrarInformacion()
}