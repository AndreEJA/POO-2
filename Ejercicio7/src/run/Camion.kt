package run

class Camion(
    var carga: String
) : Vehiculo {

    override fun mover() {
        println("El camión está transportando $carga por la carretera.")
    }
}
