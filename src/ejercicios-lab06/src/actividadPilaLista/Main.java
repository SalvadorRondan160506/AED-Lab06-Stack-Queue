package actividadPilaLista;

import actividad1.ExceptionIsEmpty;
//ejercicio 1
public class Main {
    public static void main(String[] args) {

        StackLink<Integer> pila = new StackLink<>();

        try {

            pila.push(1);
            pila.push(50);
            pila.push(30);


            System.out.println(pila);

            System.out.println("Elemento en el tope es : " + pila.top());

            System.out.println("Elemento eliminado con pop es: " + pila.pop());
            System.out.println("Pila despues de hacer pop: " + pila);

            pila.push(40);
            System.out.println("Pila despues de hacer push 40: " + pila);


            while (!pila.isEmpty()) {
                System.out.println("Sacando el elemento: " + pila.pop());
            }

            pila.pop();

        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }
    }
}
