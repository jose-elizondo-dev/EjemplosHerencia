package HerenciaCuentas;

public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String numeroCuenta, double saldoInicial) {
        super(numeroCuenta, saldoInicial);
    }

    public void retirar(double monto) {
        if (saldo < 100) {
            System.out.println("No se puede retirar: el saldo mínimo debe ser de $100.");
        } else if (saldo - monto < 100) {
            System.out.println("Operación denegada: el retiro dejaría el saldo por debajo de $100.");
        } else {
            saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        }
    }
}

