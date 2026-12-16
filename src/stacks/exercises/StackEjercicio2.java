package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    // 3.02 - Inversión de caracteres

    public static String reverse(String text) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            stack.push(c);
        }

        String invertida = "";
        while (!stack.isEmpty()) {
            invertida = invertida + stack.pop();
        }

        return invertida;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.02: Inversión de caracteres ===");

        System.out.println("Java -> " + reverse("Java"));
        System.out.println("ab -> " + reverse("ab"));
        System.out.println("vacía -> \"" + reverse("") + "\"");

        // Prueba extra con espacios
        System.out.println("Hola Mundo -> " + reverse("Hola Mundo"));
    }
}