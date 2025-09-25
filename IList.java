package interfaces;

/**
 *
 * @author diegu
 */
import excepciones.ListException;
import java.util.Iterator;

public interface IList<T> {
    void append(T elem) throws ListException;
    void insert(T elem, int index) throws ListException;
    T get(int index) throws ListException;
    T remove(int index) throws ListException;
    boolean empty();
    boolean contains(T elem);
    int size();
    Iterator<T> iterator();
}