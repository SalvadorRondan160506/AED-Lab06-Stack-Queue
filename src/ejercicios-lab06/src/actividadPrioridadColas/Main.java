package actividadPrioridadColas;

//ejercicio 3

public class Main {
    public static void main(String[] args) {

        PriorityQueueMultiple pq = new PriorityQueueMultiple(3);

        pq.enqueue("A", 0);
        pq.enqueue("B", 2);
        pq.enqueue("C", 1);
        pq.enqueue("D", 2);

        System.out.println(pq.dequeue());
        System.out.println(pq.dequeue());
        System.out.println(pq.dequeue());
        System.out.println(pq.dequeue());
    }
}
