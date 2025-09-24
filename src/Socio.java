package modelo;

import java.util.ArrayList;
import java.util.List;

// Clase que representa a un socio de la cooperativa.
public class Socio {
    // Atributos del socio
    private String nombre;
    private String cedula;
    private List<Cuenta> cuentas; // Un socio puede tener varias cuentas

    // Constructor para un nuevo socio
    public Socio(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuentas = new ArrayList<>(); // Inicializa la lista de cuentas
    }

    // Método para agregar una nueva cuenta al socio
    public void agregarCuenta(Cuenta cuenta) {
        this.cuentas.add(cuenta);
    }

    // Métodos para obtener información (getters)
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }
}