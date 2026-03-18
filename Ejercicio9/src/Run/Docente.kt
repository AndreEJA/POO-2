package Run

class Docente(
    nombre: String,
    edad: Int,
    var especialidad: String,
    var salario: Double
) : Persona(nombre, edad)