package app;

import modelo.Cooperativa;
import modelo.CuentaAhorros;
import modelo.Socio;
import transacciones.Deposito;
import transacciones.Retiro;
import transacciones.Transaccion;

// Clase principal para ejecutar el programa.
public class Main {
    public static void main(String[] args) {
        // 1. Crear la cooperativa
        Cooperativa coopRKC = new Cooperativa();
        System.out.println("--- BIENVENIDO A LA COOPERATIVA COOPRKC ---");

        // 2. Registrar varios asociados (socios)
        System.out.println("\n--- REGISTRO DE SOCIOS Y CUENTAS ---");
        Socio socio1 = new Socio("Ana López", "10203040");
        Socio socio2 = new Socio("Carlos Ruiz", "50607080");

        // Crear cuentas y agregarlas a los socios
        CuentaAhorros cuentaAna = new CuentaAhorros("AH-001", 1500000, 0.02);
        socio1.agregarCuenta(cuentaAna);

        CuentaAhorros cuentaCarlos = new CuentaAhorros("AH-002", 800000, 0.02);
        socio2.agregarCuenta(cuentaCarlos);

        // Registrar los socios en la cooperativa
        coopRKC.registrarSocio(socio1);
        coopRKC.registrarSocio(socio2);

        // 3. Realizar operaciones de depósito y retiro
        System.out.println("\n--- REALIZANDO OPERACIONES ---");

        // Operaciones para Ana López
        System.out.println("\nOperaciones para la cuenta " + cuentaAna.getNumeroCuenta() + " de " + socio1.getNombre());
        System.out.println("Saldo inicial: " + cuentaAna.getSaldo());

        // Crear y ejecutar un depósito
        Transaccion depositoAna = new Deposito(cuentaAna, 300000);
        depositoAna.ejecutar(); // Saldo esperado: 1,800,000

        // Crear y ejecutar un retiro
        Transaccion retiroAna = new Retiro(cuentaAna, 100000);
        retiroAna.ejecutar(); // Saldo esperado: 1,700,000

        // Operaciones para Carlos Ruiz
        System.out.println("\nOperaciones para la cuenta " + cuentaCarlos.getNumeroCuenta() + " de " + socio2.getNombre());
        System.out.println("Saldo inicial: " + cuentaCarlos.getSaldo());

        // Depósito para Carlos
        Transaccion depositoCarlos = new Deposito(cuentaCarlos, 50000);
        depositoCarlos.ejecutar(); // Saldo esperado: 850,000

        // Retiro con fondos insuficientes para Carlos
        Transaccion retiroFallidoCarlos = new Retiro(cuentaCarlos, 1000000);
        retiroFallidoCarlos.ejecutar(); // Debe mostrar mensaje de error
    }
}