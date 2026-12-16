package stacks.exercises;

public class StackEjercicio4 {
    // 3.04 - Pila de capacidad fija
    
    private static class IntStack {
        private int[] data;
        private int size;

        public IntStack(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacidad inválida");
            }
            data = new int[capacity];
            size = 0;
        }

        public void push(int value) {
            if (size == data.length) {
                throw new IllegalStateException("Pila llena");
            }
            data[size] = value;
            size++;
        }

        public int pop() {
            int value = peek();
            size--;
            return value;
        }

        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacía");
            }
            return data[size - 1];
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }

        public String mostrarBaseATope() {
            String texto = "[";
            for (int i = 0; i < size; i++) {
                texto = texto + data[i];
                if (i < size - 1) {
                    texto = texto + ", ";
                }
            }
            texto = texto + "]";
            return texto;
        }
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.04: Pila de capacidad fija ===");

        // Prueba pila llena
        IntStack s1 = new IntStack(2);
        s1.push(4);
        s1.push(5);
        try {
            s1.push(6);
        } catch (IllegalStateException e) {
            System.out.println("Rechazar 6 (" + e.getMessage() + "); estado: " + s1.mostrarBaseATope());
        }

        // Prueba sacar y volver a meter
        IntStack s2 = new IntStack(1);
        s2.push(8);
        int sacado = s2.pop();
        s2.push(9);
        System.out.println("Retorno: " + sacado + "; estado: " + s2.mostrarBaseATope() + ", size: " + s2.size());

        // Prueba extra: sacar de vacia
        try {
            IntStack s3 = new IntStack(2);
            s3.pop();
        } catch (IllegalStateException e) {
            System.out.println("Rechazar pop en vacía (" + e.getMessage() + ")");
        }
    }
}