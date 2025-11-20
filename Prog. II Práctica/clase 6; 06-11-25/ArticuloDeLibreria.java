import java.util.Objects;

public class ArticuloDeLibreria {
    private String nombre;
    private int codigoSKU; // "SKU" es un código de producto único

    public ArticuloDeLibreria(String nombre, int codigoSKU) {
        this.nombre = nombre;
        this.codigoSKU = codigoSKU;
    }

    public int getCodigoSKU() {
        return codigoSKU;
    }

    @Override
    public String toString() {
        return "Articulo (SKU: " + codigoSKU + ", Nombre: " + nombre + ")";
    }

    // -----------------------------------------------------------------
    // 1. Implementación de equals()
    // -----------------------------------------------------------------
    /**
     * Compara este artículo con otro objeto.
     * Dos artículos son iguales si su codigoSKU es idéntico.
     */
    @Override
    public boolean equals(Object obj) {
        // 1. Chequeo de identidad: ¿Es el mismo objeto en memoria?
        if (this == obj) {
            return true;
        }

        // 2. Chequeo de nulidad: ¿Estoy comparando contra null?
        if (obj == null) {
            return false;
        }

        // 3. Chequeo de clase: ¿Son de la misma clase?
        if (getClass() != obj.getClass()) {
            return false;
        }

        // 4. Casting: Ahora sé que 'obj' es un ArticuloDeLibreria no nulo
        ArticuloDeLibreria other = (ArticuloDeLibreria) obj;

        // 5. Comparación (La regla de negocio):
        // Comparamos el campo que define la igualdad
        return this.codigoSKU == other.codigoSKU;
    }

    // -----------------------------------------------------------------
    // 2. Implementación de hashCode()
    // -----------------------------------------------------------------
    /**
     * Devuelve un código hash basado en los campos usados en equals().
     * El contrato dice: si (a.equals(b)), entonces (a.hashCode() == b.hashCode())
     */
    @Override
    public int hashCode() {
        // Como equals() SOLO usa codigoSKU, hashCode() DEBE usar SOLO codigoSKU.
        
        // La forma moderna y recomendada (Java 7+):
        return Objects.hash(codigoSKU);

        /*
        // La forma "clásica" (y perfectamente válida) sería:
        // return codigoSKU; 
        // (ya que codigoSKU es un int, puede ser su propio hash)
        */
    }
}