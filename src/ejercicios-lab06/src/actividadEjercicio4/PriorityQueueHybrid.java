package actividadEjercicio4;

import java.util.LinkedList;

//ejercicio 4
public class PriorityQueueHybrid {

    class Elemento {
        String dato;
        int valor;

        Elemento(String dato, int valor) {
            this.dato = dato;
            this.valor = valor;
        }
    }

    private LinkedList<Elemento>[] colas;
    private int niveles;

    public PriorityQueueHybrid(int niveles) {
        this.niveles = niveles;
        colas = new LinkedList[niveles];

        for (int i = 0; i < niveles; i++) {
            colas[i] = new LinkedList<>();
        }
    }

    public void enqueue(String x, int prioridad, int valor) {

        LinkedList<Elemento> lista = colas[prioridad];
        Elemento nuevo = new Elemento(x, valor);

        int i = 0;
        while (i < lista.size() && lista.get(i).valor <= valor) {
            i++;
        }

        lista.add(i, nuevo);
    }

    public String dequeue() {
        for (int i = niveles - 1; i >= 0; i--) {
            if (!colas[i].isEmpty()) {
                return colas[i].removeFirst().dato;
            }
        }
        return null;
    }
}
