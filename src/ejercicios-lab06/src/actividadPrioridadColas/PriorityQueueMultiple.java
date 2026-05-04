package actividadPrioridadColas;

import java.util.LinkedList;
import java.util.Queue;

//ejercicio 3
public class PriorityQueueMultiple {

    private Queue<String>[] colas;
    private int niveles;

    public PriorityQueueMultiple(int niveles) {
        this.niveles = niveles;
        colas = new LinkedList[niveles];

        for (int i = 0; i < niveles; i++) {
            colas[i] = new LinkedList<>();
        }
    }

    public void enqueue(String x, int prioridad) {
        colas[prioridad].add(x);
    }

    public String dequeue() {
        for (int i = niveles - 1; i >= 0; i--) {
            if (!colas[i].isEmpty()) {
                return colas[i].poll();
            }
        }
        return null;
    }
}
