package modelo;

// Subclase que hereda de Cuenta y añade interés.
public class CuentaAhorros extends Cuenta {
    // Atributo específico de la cuenta de ahorros
    private double tasaInteres;

    // Constructor que usa el constructor de la clase padre (Cuenta)
    public CuentaAhorros(String numeroCuenta, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, saldoInicial); // Llama al constructor de Cuenta
        this.tasaInteres = tasaInteres;
    }

    // Método para aplicar el interés al saldo
    public void aplicarInteres() {
        double interesGenerado = this.saldo * this.tasaInteres;
        this.saldo += interesGenerado;
        System.out.println("Interés aplicado. Saldo actual: " + this.saldo);
    }
}