package actividad1;

public class QueueArray<E> implements Queue<E> {
    private E[] array;
    private int front;
    private int rear;
    private int size;

    public QueueArray(int n) {
        array = (E[]) new Object[n];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(E x) {
        if (isFull()) {
            System.out.println("Queue llena");
            return;
        }
        rear = (rear + 1) % array.length;
        array[rear] = x;
        size++;
    }

    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Queue vacía");

        E elem = array[front];
        front = (front + 1) % array.length;
        size--;
        return elem;
    }

    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Queue vacía");

        return array[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == array.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = front;

        for (int c = 0; c < size; c++) {
            sb.append(array[i]).append(" ");
            i = (i + 1) % array.length;
        }
        return sb.toString();
    }
}