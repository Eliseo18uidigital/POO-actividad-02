package transacciones;

// Interfaz para definir qué es una transacción.
public interface Transaccion {
    void ejecutar(); // Todas las transacciones deben poder ejecutarse
    double getMonto();
}