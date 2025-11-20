import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestLibreria {

    public static void main(String[] args) {

        // --- 3. Probar con ArrayList (usa .equals()) ---
        System.out.println("--- Prueba con ArrayList (usa .equals()) ---");
        List<ArticuloDeLibreria> lista = new ArrayList<>();
        
        lista.add(new ArticuloDeLibreria("Lápiz HB", 101));
        lista.add(new ArticuloDeLibreria("Goma de Borrar", 102));
        lista.add(new ArticuloDeLibreria("Sacapuntas", 103));

        // Creamos un objeto NUEVO (diferente instancia) para buscar
        ArticuloDeLibreria aBuscar = new ArticuloDeLibreria("Goma (otro proveedor)", 102);

        System.out.println("Buscando artículo con SKU 102...");
        
        // .contains() itera la lista y llama a .equals() por cada elemento.
        // ¿Existe un item en la lista tal que item.equals(aBuscar) sea true?
        boolean encontradoEnLista = lista.contains(aBuscar);
        
        System.out.println("¿La lista contiene SKU 102? -> " + encontradoEnLista); // Debe ser true
        System.out.println();


        // --- 4. Probar con HashSet (usa .hashCode() y .equals()) ---
        System.out.println("--- Prueba con HashSet (usa .hashCode() y .equals()) ---");
        Set<ArticuloDeLibreria> set = new HashSet<>();
        
        set.add(new ArticuloDeLibreria("Lápiz HB", 101));
        set.add(new ArticuloDeLibreria("Goma de Borrar", 102));
        set.add(new ArticuloDeLibreria("Sacapuntas", 103));

        // Intentamos agregar un duplicado (NUEVA instancia, mismo SKU)
        ArticuloDeLibreria duplicado = new ArticuloDeLibreria("Goma genérica", 102);
        
        System.out.println("Intentando agregar SKU 102 duplicado...");
        
        // .add() primero calcula duplicado.hashCode() para saber dónde buscar.
        // Si encuentra algo en esa "casilla", usa .equals() para ver si es idéntico.
        boolean agregado = set.add(duplicado);
        
        System.out.println("¿Se agregó el duplicado? -> " + agregado); // Debe ser false
        System.out.println("Tamaño final del Set: " + set.size()); // Debe ser 3
        
        System.out.println("Contenido del Set:");
        for (ArticuloDeLibreria art : set) {
            System.out.println(art);
        }
    }
}