import java.io.*; // Importamos todas las herramientas de IO

public class DemoSimple {
    public static void main(String[] args) {
        
        // --- PASO 1: ESCRITURA (Output) ---
        System.out.println("--- INICIO ESCRITURA ---");
        
        // 1. Crear el objeto original
        Jugador jugadorOriginal = new Jugador("Mario", 9999);
        System.out.println("Original: " + jugadorOriginal);

        // 2. Guardar en TEXTO PLANO (.txt)
        // Usamos FileWriter para escribir caracteres
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("jugador.txt"))) {
            // Formato manual: Nombre,Puntos
            String linea = jugadorOriginal.getNombre() + "," + jugadorOriginal.getPuntos();
            bw.write(linea);
            System.out.println("-> Guardado en jugador.txt (Texto)");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 3. Guardar en BINARIO (Serialización .dat)
        // Usamos FileOutputStream (bytes) y ObjectOutputStream (objetos)
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("jugador.dat"))) {
            oos.writeObject(jugadorOriginal); // ¡Magia! Java guarda todo el objeto
            System.out.println("-> Guardado en jugador.dat (Binario)");
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- INICIO LECTURA (RECUPERACIÓN) ---");

        // --- PASO 2: LECTURA (Input) ---

        // 1. Leer desde TEXTO
        try (BufferedReader br = new BufferedReader(new FileReader("jugador.txt"))) {
            String lineaLeida = br.readLine(); // Leemos "Mario,9999"
            
            if (lineaLeida != null) {
                // Usamos split para cortar el String donde haya una coma
                String[] partes = lineaLeida.split(","); 
                
                // partes[0] es "Mario", partes[1] es "9999"
                String nombreRecuperado = partes[0];
                // IMPORTANTE: Convertir el "9999" (String) a 9999 (int)
                int puntosRecuperados = Integer.parseInt(partes[1]); 
                
                // Reconstruimos el objeto manualmente
                Jugador jugadorDesdeTexto = new Jugador(nombreRecuperado, puntosRecuperados);
                System.out.println("Recuperado de Texto:   " + jugadorDesdeTexto);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 2. Leer desde BINARIO
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("jugador.dat"))) {
            // Leemos el objeto genérico (Object) y lo "casteamos" a (Jugador)
            Jugador jugadorDesdeBinario = (Jugador) ois.readObject();
            
            System.out.println("Recuperado de Binario: " + jugadorDesdeBinario);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}