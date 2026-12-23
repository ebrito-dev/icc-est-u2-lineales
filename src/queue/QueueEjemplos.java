package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Persona;

public class QueueEjemplos {
    
    public QueueEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }
    
    private void runEjemplo4() {
        Queue<Persona> colaPriority = new PriorityQueue<>(
            Comparator.comparingInt(Persona::age)
            .thenComparing(Persona::name).reversed());
        Queue<Persona> colaFifo = new ArrayDeque<>();

        Persona[] personas = {
                new Persona(1, "Carlos", 25),
                new Persona(2, "Ana", 18),
                new Persona(3, "David", 21),
                new Persona(4, "Juan", 25),
        };

        for (Persona person : personas) {
            colaFifo.offer(person);
            colaPriority.offer(person);
        }
        System.out.println("FIFO");
        while (!colaFifo.isEmpty()) {
            System.out.println(colaFifo.poll() + " - ");
        }
        System.out.println("Priority"); 
        while (!colaPriority.isEmpty()) {
            System.out.println(colaPriority.poll() + " - ");
        }
        System.out.println();
    }

    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();

        for (int n: new int[] {8, 2, 5}) {
            colaFifo.offer(n);
            colaPriority.offer(n);
        }

        // Sacar todos los items de la cola hasta que sean vacías
        while (!colaFifo.isEmpty()) {
            System.out.println(colaFifo.poll() + " - ");
        }
        System.out.println();
        while (!colaPriority.isEmpty()) {
            System.out.println(colaPriority.poll() + " - ");
        }
        System.out.println();
    }

    private void runEjemplo2() {
        Deque<Integer> colaArrayDeQueue = new ArrayDeque<>();
        colaArrayDeQueue.offerLast(8);
        colaArrayDeQueue.pop();
    }

    // Creacion de colas
    private void runEjemplo1() {
        // Cola tipo LinkedList
        Queue<Integer> colaLinkedList = new LinkedList<>();
        // Cola tipo Array
        Queue<Integer> colaArrayDeQueue = new ArrayDeque<>();

        // offer -> agrega o encola el item
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeQueue.offer(10);
        colaArrayDeQueue.offer(20);
        colaArrayDeQueue.offer(30);

        int elemento = colaLinkedList.poll();
        colaArrayDeQueue.poll();

        colaLinkedList.poll(); // pop()
        colaArrayDeQueue.poll(); //pop()

        System.out.println(colaLinkedList.peek());
        System.out.println(colaArrayDeQueue.peek());

    }
}
