package transacciones;

import modelo.Cuenta;

// Clase que implementa la transacción de depósito.
public class Deposito implements Transaccion {
    private Cuenta cuenta;
    private double monto;

    public Deposito(Cuenta cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        cuenta.depositar(monto); // Llama al método de la cuenta
    }

    @Override
    public double getMonto(){
        return this.monto;
    }
}