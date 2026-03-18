class CuentaBancaria(
    private var numeroCuenta: String,
    private var saldo: Double
) {

    fun depositar(monto: Double) {
        if (monto > 0) {
            saldo += monto
            println("Depósito exitoso: C$ $monto")
        } else {
            println("Monto inválido")
        }
    }

    fun retirar(monto: Double) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto
            println("Retiro exitoso: C$ $monto")
        } else {
            println("Fondos insuficientes o monto inválido")
        }
    }

    fun consultarSaldo() {
        println("Saldo actual: C$ $saldo")
    }
}