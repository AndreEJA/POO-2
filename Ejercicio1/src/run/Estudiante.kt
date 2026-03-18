package run

class Estudiante(
    var name: String,
    var id: String,
    var major: String,
    var year: Int
) {

    fun mostrarDatos() {
        println("Nombre: $name")
        println("Carnet: $id")
        println("Carrera: $major")
        println("Año: $year")
        println("\n")
    }
}