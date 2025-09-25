package implementaciones;
/**
 *
 * @author diegu
 */
import excepciones.ListException;

public class MainPrueba {
    public static void main(String[] args) {
        try {
            ArrayList<String> lista = new ArrayList<>(String.class, 10);

            lista.append("Alma");
            lista.append("Bernardo");
            lista.append("Clara");
            lista.append("David");
            lista.append("Eva");

            System.out.println("Lista inicial: " + lista);

            // Insertar en una posición específica
            lista.insert("Francisco", 2);
            System.out.println("Despues de insertar Francisco en posicion 2: " + lista);

            // Obtener un elemento
            String nombre = lista.get(3);
            System.out.println("Elemento en posicion 3: " + nombre);

            // Eliminar un elemento
            lista.remove(1);
            System.out.println("Despues de eliminar el elemento en posicion 1: " + lista);

            // Si implementas contains
            // boolean tieneClara = lista.contains("Clara");
            // System.out.println("¿Contiene 'Clara'? " + tieneClara);

            System.out.println("Tamano final de la lista: " + lista.size());
        } catch (ListException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
