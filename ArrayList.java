package implementaciones;
/**
 *
 * @author diegu
 */
import excepciones.ListException;
import interfaces.IList;
import java.util.Iterator;

/**
 * ArrayList.java
 *
 * Esta clase generica implementa una lista sobre un arreglo
 *
 * @param <T> Tipo de los elementos que se almacenaran en la lista
 */
public class ArrayList<T> implements IList<T>, Iterable<T> {

    private final T[] lista;
    private int nElementos;
    private final int capacidad;

    @Override
    public boolean contains(T elem) {
       for (int i = 0; i < nElementos; i++) {
        if (lista[i].equals(elem)) return true;
    }
    return false;
}

    /**
     * Esta clase miembro representa un iterador para esta lista
     */
    private class ListIterator implements Iterator<T> {
        private int actual = 0;

        @Override
        public boolean hasNext() {
            return actual < nElementos;
        }

        @Override
        public T next() {
            return lista[actual++];
        }
    }

    /**
     * Constructor de la clase. Crea el arreglo sobre el que se
     * implementa la lista e inicializa nElementos a cero para
     * indicar que la lista inicialmente esta vacia.
     *
     * @param tipoDato Tipo de los elementos que se almacenaran en
     * la lista
     * @param tamLista Tamaño del arreglo sobre el que se implementa
     * la lista
     */
    @SuppressWarnings("unchecked")
    public ArrayList(Class<T> tipoDato, int tamLista) {
        this.capacidad = tamLista;
        this.nElementos = 0;
        this.lista = (T[]) java.lang.reflect.Array.newInstance(tipoDato, tamLista);
    }

    @Override
    public void append(T o) throws ListException {
        if (nElementos >= capacidad)
            throw new ListException("Lista llena");
        lista[nElementos++] = o;
    }

    @Override
    public void insert(T o, int i) throws ListException {
        if (nElementos >= capacidad)
            throw new ListException("Lista llena");
        if (i < 0 || i > nElementos)
            throw new ListException("Indice fuera de limites");
        for (int j = nElementos; j > i; j--) {
            lista[j] = lista[j - 1];
        }
        lista[i] = o;
        nElementos++;
    }

    @Override
    public T get(int i) throws ListException {
        if (empty())
            throw new ListException("Lista vacia");
        if (i < 0 || i >= nElementos)
            throw new ListException("Indice fuera de limites");
        return lista[i];
    }

    @Override
    public T remove(int i) throws ListException {
        T o = get(i);
        for (int j = i; j < nElementos - 1; j++) {
            lista[j] = lista[j + 1];
        }
        nElementos--;
        return o;
    }

    @Override
    public boolean empty() {
        return nElementos == 0;
    }

    @Override
    public int size() {
        return nElementos;
    }

    @Override
    public Iterator<T> iterator() {
        return new ListIterator();
    }

    @Override
    public String toString() {
        if (nElementos == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < nElementos; i++) {
            sb.append(lista[i]);
            if (i < nElementos - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
