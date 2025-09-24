package transacciones;

import modelo.Cuenta;

// Clase que implementa la transacción de retiro.
public class Retiro implements Transaccion {
    private Cuenta cuenta;
    private double monto;

    public Retiro(Cuenta cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        cuenta.retirar(monto); // Llama al método de la cuenta
    }

    @Override
    public double getMonto(){
        return this.monto;
    }
}