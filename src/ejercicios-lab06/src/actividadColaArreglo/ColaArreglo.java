package actividadColaArreglo;

//ejercicio 2

public class ColaArreglo {

    private int[] datos;
    private int front;
    private int rear;
    private int size;
    private int capacidad;

    public ColaArreglo(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isFull() {
        return size == capacidad;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(int x) {
        if (isFull()) {
            System.out.println("Cola llena");
            return;
        }
        rear = (rear + 1) % capacidad;
        datos[rear] = x;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Cola vacia");
            return -1;
        }
        int valor = datos[front];
        front = (front + 1) % capacidad;
        size--;
        return valor;
    }

    public int front() {
        return datos[front];
    }
}
