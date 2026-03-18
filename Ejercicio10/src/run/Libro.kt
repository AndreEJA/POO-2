package run

class Libro(
    var titulo: String,
    var autor: String,
    var anioPublicacion: Int
) {

    fun mostrarInformacion() {
        println("Título: $titulo")
        println("Autor: $autor")
        println("Año de publicación: $anioPublicacion")
        println("\n")
    }
}