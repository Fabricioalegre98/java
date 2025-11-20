public class TestAsistencia {

    public static void main(String[] args) {
        System.out.println("Iniciando sistema de registro de asistencia...");
        RegistroAsistencia registro = new RegistroAsistencia();

        // 1. Crear 3 asistentes
        Asistente asistenteA = new Asistente("Ana Gómez", 123456);
        Asistente asistenteB = new Asistente("Bruno Díaz", 789012);
        Asistente asistenteC = new Asistente("Carla Solari", 456789);

        // 2. Registrar llegadas (A, B, C)
        System.out.println("\n--- Primera ronda de registros ---");
        registro.registrarLlegada(asistenteA);
        registro.registrarLlegada(asistenteB);
        registro.registrarLlegada(asistenteC);

        // 3. Registrar llegada duplicada (A de nuevo)
        System.out.println("\n--- Intento de registro duplicado ---");
        
        // Creamos una NUEVA instancia de Ana, pero con el mismo DNI.
        // Gracias a equals/hashCode, el Set sabe que es la "misma" persona.
        Asistente asistenteADuplicado = new Asistente("Ana Gómez (llegó tarde)", 123456);
        
        registro.registrarLlegada(asistenteADuplicado);
        
        // 4. Imprimir resultados
        registro.imprimirAsistentes();
        
        // 5. Mostrar la cantidad de asistentes únicos
        System.out.println("\nCantidad total de asistentes únicos: " + registro.getCantidadAsistentesUnicos());
    }
}