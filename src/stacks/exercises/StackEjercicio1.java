package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {
    // 3.01 - Registro de números

    private Deque<Integer> stack = new ArrayDeque<>();

    public void push(int value) {
        stack.push(value);
    }

    public String pop() {
        if (stack.isEmpty()) {
            return "Pila vacía";
        }
        return "" + stack.pop();
    }

    public String peek() {
        if (stack.isEmpty()) {
            return "Pila vacía";
        }
        return "" + stack.peek();
    }

    public int size() {
        return stack.size();
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.01: Registro de números ===");

        // Prueba con elementos
        StackEjercicio1 reg1 = new StackEjercicio1();
        reg1.push(4);
        reg1.push(7);
        System.out.println("peek: " + reg1.peek() + ", pop: " + reg1.pop() + ", size: " + reg1.size());

        // Prueba con pila vacia
        StackEjercicio1 reg2 = new StackEjercicio1();
        System.out.println("pop vacía: " + reg2.pop() + ", peek vacía: " + reg2.peek());

        // Prueba extra: para vaciar todo y volver a sacar
        reg1.push(10);
        System.out.println("pop: " + reg1.pop() + ", pop: " + reg1.pop() + ", pop extra: " + reg1.pop());
    }
}