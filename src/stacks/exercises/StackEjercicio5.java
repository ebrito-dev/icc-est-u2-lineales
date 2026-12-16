package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    // 3.05 - Conversión decimal a binario
    
    public static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int numero = n;

        while (numero > 0) {
            int residuo = numero % 2;
            stack.push(residuo);
            numero = numero / 2;
        }

        String binario = "";
        while (!stack.isEmpty()) {
            binario = binario + stack.pop();
        }

        return binario;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.05: Conversión decimal a binario ===");

        System.out.println("13 -> " + toBinary(13));
        System.out.println("8 -> " + toBinary(8));
        System.out.println("0 -> " + toBinary(0));

        // Prueba extra
        System.out.println("25 -> " + toBinary(25));
    }
}