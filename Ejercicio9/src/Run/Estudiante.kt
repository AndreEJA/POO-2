package Run

class Estudiante(
    nombre: String,
    edad: Int,
    var carrera: String,
    var anio: Int
) : Persona(nombre, edad)