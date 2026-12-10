package lineales;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {
    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo1() {

        System.out.println("E1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        // Peek
        System.out.println("Top: " + stack[size-1]);

        // Pop
        int value = stack[--size];

         System.out.println("Saque -> " + value);
         System.out.println("New Top -> " + stack[size - 1]);
         System.out.println("Tamanio -> " + size);
         System.out.println("Tamanio -> " + stack.length);

         
    }
    
    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack");

        Stack<Integer> stack = new Stack<>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());  // O(1) -> complejidad
        System.out.println("Tope\t" + stack.peek()); // Muestra el ultimo agregado sin sacarlo 
        System.out.println("Tamanio\t" + stack.size()); // Muestra el tamanio del arreglo
        System.out.println("Tope\t" + stack.pop()); //Muestra el ultimo agregado pero sacandolo
        System.out.println("Tamanio\t" + stack.size()); // Muestra el tamanio - 1, por sacar la linena de arriba el pop();
        System.out.println("Pila\t" + stack);
        

    }

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack de Objetos ");
        
        Stack<Persona> stack = new Stack<>();
        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(1, "Maria", 22));
        stack.push(new Persona(1, "Ana", 24));
        stack.push(new Persona(1, "Pedro", 25));
        stack.push(new Persona(1, "Juan", 30));

        System.out.println("Pila\t " + stack); // Imprime la lista
        Persona p = stack.pop(); // Elimina al utlimo Juan
        stack.pop(); // Elimina a Pedro
        System.out.println(stack.pop()); // Elimina a Ana pero imprime Ana
        Persona p2 = stack.peek(); // Muestra a Maria
        stack.push(p); // Agrega a Juan ya que p = stack.pop(); y en ese esta Juan el ultimo
        System.out.println("Tamanio\t " + stack.size()); // Muestra el tamanio que queda de resultado
    }

    private boolean runEjemplo4() {
    System.out.println("\nE4 -> Validor ");
    
    String c = "(()[])";
    Stack<Character> s = new Stack<>();

    for (int i = 0; i < c.length(); i++) {
        char car = c.charAt(i);

        if (car == '(' || car == '[') {
            s.push(car);
        } else if (car == ')' || car == ']') {
            if (s.isEmpty()) {
                return false;
            }
            char u = s.pop();
            if (car == ')' && u != '(') {
                return false;
            }
            if (car == ']' && u != '[') {
                return false;
            }
        }
    }
    return s.isEmpty();
    }
}

