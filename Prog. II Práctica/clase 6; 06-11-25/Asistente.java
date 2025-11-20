

import java.util.Objects;

/**
 * Clase que representa a un asistente a un evento.
 * La igualdad se define por el DNI.
 */
public class Asistente {
    private String nombre;
    private int dni;

    public Asistente(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ")";
    }

    /**
     * Implementación de equals basada en el DNI.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asistente asistente = (Asistente) o;
        return dni == asistente.dni;
    }

    /**
     * Implementación de hashCode basada en el DNI.
     */
    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }
}