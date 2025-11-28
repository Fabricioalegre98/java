import java.io.Serializable;

// Implementar Serializable es OBLIGATORIO para la parte binaria
public class Jugador implements Serializable {
    
    // Buena práctica: ID de versión para asegurar compatibilidad al leer
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int puntos;

    // Constructor
    public Jugador(String nombre, int puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
    }

    // Getters (necesarios para reconstruir el objeto manualmente desde texto)
    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    // toString para verificar visualmente los datos
    @Override
    public String toString() {
        return "Jugador [Nombre=" + nombre + ", Puntos=" + puntos + "]";
    }
}
