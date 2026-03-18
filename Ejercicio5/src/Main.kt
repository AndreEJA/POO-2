fun main() {

    val cuenta = CuentaBancaria("123456789", 500.0)

    cuenta.consultarSaldo()
    cuenta.depositar(500.0)
    cuenta.retirar(200.0)
    cuenta.consultarSaldo()
}