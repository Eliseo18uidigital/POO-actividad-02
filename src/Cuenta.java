package modelo;

// Clase base para todas las cuentas.
public class Cuenta {
    // Atributos de la cuenta
    protected String numeroCuenta;
    protected double saldo;

    // Constructor para crear una cuenta
    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    // Método para agregar dinero
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Saldo actual: " + this.saldo);
        }
    }

    // Método para sacar dinero
    public void retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso. Saldo actual: " + this.saldo);
        } else {
            System.out.println("Fondos insuficientes para el retiro.");
        }
    }

    // Métodos para obtener información (getters)
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }
}