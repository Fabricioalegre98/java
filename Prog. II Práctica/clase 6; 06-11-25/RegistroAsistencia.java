import java.util.HashSet;
import java.util.Set;

public class RegistroAsistencia {

    // Tarea Versión 2: Usamos Set para evitar duplicados.
    // Si aquí usáramos "List<Asistente>" (Versión 1), el registro duplicado sería aceptado.
    private Set<Asistente> asistentes = new HashSet<>();

    /**
     * Registra la llegada de un asistente.
     * Si el asistente (basado en su DNI) ya está en el Set,
     * la llamada a .add() simplemente no hará nada.
     */
    public void registrarLlegada(Asistente a) {
        // La magia del Set:
        // 1. Calcula a.hashCode() (ej: 12345) para encontrar el "cajón".
        // 2. Comprueba si hay alguien en ese cajón con a.equals(otro).
        // 3. Si no hay nadie, lo agrega y devuelve true.
        // 4. Si ya existe, NO lo agrega y devuelve false.
        
        boolean agregado = asistentes.add(a);
        
        if (agregado) {
            System.out.println("REGISTRO: " + a + " ha llegado.");
        } else {
            System.out.println("AVISO: " + a + " ya estaba registrado.");
        }
    }

    /**
     * Tarea "Añadir funcionalidad": Devuelve la cantidad de asistentes únicos.
     * Gracias a que usamos un Set, esto es simplemente el tamaño de la colección.
     */
    public int getCantidadAsistentesUnicos() {
        return asistentes.size();
    }

    /**
     * Método extra para imprimir la lista final de asistentes.
     */
    public void imprimirAsistentes() {
        System.out.println("\n--- Lista Final de Asistentes Únicos ---");
        if (asistentes.isEmpty()) {
            System.out.println("No hay asistentes registrados.");
            return;
        }
        for (Asistente a : asistentes) {
            System.out.println(a);
        }
    }
}