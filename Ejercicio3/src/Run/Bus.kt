package Run

class Bus(
    var numeroRuta: String,
    var capacidad: Int,
    var conductor: String
) {

    fun iniciarRuta() {
        println("El bus de la ruta $numeroRuta ha iniciado su recorrido.")
        println("Conductor: $conductor")
        println("Capacidad: $capacidad pasajeros")
        println("\n")
    }
}