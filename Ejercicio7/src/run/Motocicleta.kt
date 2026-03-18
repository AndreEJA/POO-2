package run

class Motocicleta(
    var tipo: String
) : Vehiculo {

    override fun mover() {
        println("La motocicleta tipo $tipo se mueve rápidamente por la ciudad.")
    }
}