package run

class Taxi(
    var placa: String,
    var conductor: String,
    var modelo: String
) {

    fun iniciarServicio() {
        println("El taxi con placa $placa ha iniciado servicio.")
        println("Conductor: $conductor")
        println("Modelo: $modelo")
        println("\n")
    }
}