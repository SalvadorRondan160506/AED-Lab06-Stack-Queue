package actividadPilaLista;
import actividad1.ExceptionIsEmpty;

//ejercicio 1
public class StackLink<E> implements Stack<E> {

    private Node<E> top;

    public StackLink() {
        top = null;
    }

    @Override
    public void push(E x) {
        Node<E> nuevo = new Node<>(x);
        nuevo.setNext(top);
        top = nuevo;
    }

    @Override
    public E pop() throws ExceptionIsEmpty {
        if (isEmpty()) {
            throw new ExceptionIsEmpty("pila vacia");
        }
        E dato = top.getData();
        top = top.getNext();
        return dato;
    }

    @Override
    public E top() throws ExceptionIsEmpty {
        if (isEmpty()) {
            throw new ExceptionIsEmpty("pila vacia");
        }
        return top.getData();
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    public String toString() {
        String texto = "";
        Node<E> aux = top;

        while (aux != null) {
            texto += aux.getData() + " -> ";
            aux = aux.getNext();
        }
        return texto + "null";
    }
}
