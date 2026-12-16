package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {
    // 3.03 - Extracción de los últimos k elementos

    public static int[] popLastK(Deque<Integer> stack, int k) {
        int cantidad = k;
        if (k > stack.size()) {
            cantidad = stack.size();
        }

        int[] resultado = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = stack.pop();
        }

        return resultado;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.03: Extracción de los últimos k elementos ===");

        // k menor al tamaño
        Deque<Integer> s1 = new ArrayDeque<>();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        int[] r1 = popLastK(s1, 2);
        System.out.println("k=2 -> retorno: " + Arrays.toString(r1) + ", pila final: " + s1);

        // k mayor al tamaño
        Deque<Integer> s2 = new ArrayDeque<>();
        s2.push(1);
        int[] r2 = popLastK(s2, 5);
        System.out.println("k=5 -> retorno: " + Arrays.toString(r2) + ", pila final: " + s2);

        // k igual a cero
        Deque<Integer> s3 = new ArrayDeque<>();
        s3.push(1);
        int[] r3 = popLastK(s3, 0);
        System.out.println("k=0 -> retorno: " + Arrays.toString(r3) + ", pila final: " + s3);

        // Prueba extra de pila vacia
        Deque<Integer> s4 = new ArrayDeque<>();
        int[] r4 = popLastK(s4, 3);
        System.out.println("vacía k=3 -> retorno: " + Arrays.toString(r4) + ", pila final: " + s4);
    }
}