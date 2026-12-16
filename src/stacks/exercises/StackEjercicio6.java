package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    // 3.06 - Copia independiente de una pila

    public static Deque<Integer> copyStack(Deque<Integer> original) {
        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        while (!original.isEmpty()) {
            aux.push(original.pop());
        }

        while (!aux.isEmpty()) {
            int valor = aux.pop();
            original.push(valor);
            copia.push(valor);
        }

        return copia;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.06: Copia independiente de una pila ===");

        // Pila normal
        Deque<Integer> s1 = new ArrayDeque<>();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        Deque<Integer> c1 = copyStack(s1);
        System.out.println("Original: " + s1 + " | Copia: " + c1);

        // Pila vacia
        Deque<Integer> s2 = new ArrayDeque<>();
        Deque<Integer> c2 = copyStack(s2);
        System.out.println("Vacía original: " + s2 + " | Vacía copia: " + c2);

        // Valores repetidos
        Deque<Integer> s3 = new ArrayDeque<>();
        s3.push(5);
        s3.push(5);
        Deque<Integer> c3 = copyStack(s3);
        System.out.println("Duplicados original: " + s3 + " | Copia: " + c3);

        // Prueba extra para modificar copia sin afectar la original
        c1.pop();
        System.out.println("Tras hacer pop en copia -> Original: " + s1 + " | Copia: " + c1);
    }
}