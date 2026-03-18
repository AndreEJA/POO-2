package run

fun main() {

    val taxi1 = Taxi("M 12345", "Andre Joiner", "Toyota Corolla")
    val taxi2 = Taxi("M 67890", "Harry Bodan", "Hyundai Accent")
    val taxi3 = Taxi("M 54321", "Claudia Sofia", "Kia Rio")

    taxi1.iniciarServicio()
    taxi2.iniciarServicio()
    taxi3.iniciarServicio()
}