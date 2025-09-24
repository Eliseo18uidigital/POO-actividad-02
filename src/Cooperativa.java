package modelo;

import java.util.ArrayList;
import java.util.List;

// Clase principal que gestiona a todos los socios.
public class Cooperativa {
    // Lista para almacenar a los socios
    private List<Socio> socios;

    // Constructor para inicializar la cooperativa
    public Cooperativa() {
        this.socios = new ArrayList<>();
    }

    // Método para registrar un nuevo socio
    public void registrarSocio(Socio socio) {
        this.socios.add(socio);
        System.out.println("Socio " + socio.getNombre() + " registrado exitosamente.");
    }

    // Método para obtener la lista de socios
    public List<Socio> getSocios() {
        return socios;
    }
}