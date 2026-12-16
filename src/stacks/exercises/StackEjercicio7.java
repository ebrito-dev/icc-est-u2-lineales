package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    // 3.07 - Eliminación de un valor

    public static int removeAll(Deque<Integer> stack, int objetivo) {
        Deque<Integer> aux = new ArrayDeque<>();
        int eliminados = 0;

        while (!stack.isEmpty()) {
            int valor = stack.pop();
            if (valor == objetivo) {
                eliminados++;
            } else {
                aux.push(valor);
            }
        }

        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }

        return eliminados;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.07: Eliminación de un valor ===");

        // Elimina el 2
        Deque<Integer> s1 = new ArrayDeque<>();
        s1.push(2);
        s1.push(4);
        s1.push(2);
        s1.push(7);
        int e1 = removeAll(s1, 2);
        System.out.println("Objetivo 2 -> final: " + s1 + ", eliminados: " + e1);

        // No existe el objetivo
        Deque<Integer> s2 = new ArrayDeque<>();
        s2.push(1);
        s2.push(3);
        int e2 = removeAll(s2, 8);
        System.out.println("Objetivo 8 -> final: " + s2 + ", eliminados: " + e2);

        // Elimina todos
        Deque<Integer> s3 = new ArrayDeque<>();
        s3.push(5);
        s3.push(5);
        int e3 = removeAll(s3, 5);
        System.out.println("Objetivo 5 -> final: " + s3 + ", eliminados: " + e3);

        // Prueba extra: pila vacia
        Deque<Integer> s4 = new ArrayDeque<>();
        int e4 = removeAll(s4, 1);
        System.out.println("Pila vacía -> final: " + s4 + ", eliminados: " + e4);
    }
}