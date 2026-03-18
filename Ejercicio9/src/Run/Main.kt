package Run

fun main() {

    val docente1 = Docente("Jose Duran", 29, "Programación orientada a objetos", 150000.0)
    val estudiante1 = Estudiante("Andre Joiner", 21, "Ingeniería en Sistemas", 3)

    println("DOCENTE")
    println("Nombre: ${docente1.nombre}")
    println("Edad: ${docente1.edad}")
    println("Especialidad: ${docente1.especialidad}")
    println("Salario: C$ ${docente1.salario}")

    println("\n")

    println("ESTUDIANTE")
    println("Nombre: ${estudiante1.nombre}")
    println("Edad: ${estudiante1.edad}")
    println("Carrera: ${estudiante1.carrera}")
    println("Año: ${estudiante1.anio}")
}