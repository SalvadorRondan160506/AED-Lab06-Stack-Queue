package actividad3;

import actividad1.ExceptionIsEmpty;

public class PriorityQueueLinkSort<E, N> implements PriorityQueue<E, N> {

    class EntryNode {
        E data;
        N priority;

        EntryNode(E data, N priority) {
            this.data = data;
            this.priority = priority;
        }
    }

    private Node<EntryNode> first;
    private Node<EntryNode> last;

    public PriorityQueueLinkSort() {
        first = null;
        last = null;
    }

    public void enqueue(E x, N pr) {
        EntryNode nuevo = new EntryNode(x, pr);
        Node<EntryNode> nuevoNodo = new Node<>(nuevo);

        if (isEmpty()) {
            first = last = nuevoNodo;
            return;
        }

        Comparable pNuevo = (Comparable) pr;

        if (pNuevo.compareTo(first.getData().priority) > 0) {
            nuevoNodo.setNext(first);
            first = nuevoNodo;
            return;
        }

        Node<EntryNode> actual = first;

        while (actual.getNext() != null &&
                pNuevo.compareTo(actual.getNext().getData().priority) <= 0) {
            actual = actual.getNext();
        }

        nuevoNodo.setNext(actual.getNext());
        actual.setNext(nuevoNodo);

        if (nuevoNodo.getNext() == null) {
            last = nuevoNodo;
        }
    }

    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Queue vacía");

        E aux = first.getData().data;
        first = first.getNext();

        if (first == null)
            last = null;

        return aux;
    }

    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Queue vacía");

        return first.getData().data;
    }

    public E back() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Queue vacía");

        return last.getData().data;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<EntryNode> temp = first;

        while (temp != null) {
            sb.append("(")
                    .append(temp.getData().data)
                    .append(", ")
                    .append(temp.getData().priority)
                    .append(") ");
            temp = temp.getNext();
        }

        return sb.toString();
    }
}