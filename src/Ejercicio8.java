public class Ejercicio8 {
    public void generarFibonacci(int n) {
        System.out.println("\n Sucesión de Fibonacci ");
        if (n <= 0) {
            System.out.println("Por favor, ingresa un número mayor a 0.");
        } else {
            int a = 0;
            int b = 1;
            System.out.print("Secuencia: ");
            for (int i = 1; i <= n; i++) {
                System.out.print(a + " ");
                int siguiente = a + b;
                a = b;
                b = siguiente;
            }
            System.out.println();
        }
    }
}