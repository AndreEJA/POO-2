package run

fun main() {

    val estudiante1 = Estudiante("Andre Joiner", "23020956", "Ingeniería en Sistemas", 3)
    val estudiante2 = Estudiante("Harry Bodan", "23020578", "Diseño", 3)
    val estudiante3 = Estudiante("Claudia Sofia", "24022698", "Administración", 4)

    estudiante1.mostrarDatos()
    estudiante2.mostrarDatos()
    estudiante3.mostrarDatos()
}