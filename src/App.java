import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Ejercicio 1
        Ejercicio1 ejer1 = new Ejercicio1();
        ejer1.CuentaRegresiva();

        // Ejercicio 2
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngresa un número entero positivo N: ");
        int numeroN = scanner.nextInt();
        while (numeroN <= 0) {
            System.out.println("Error: El número debe ser mayor a cero.");
            System.out.print("Por favor, ingresa OTRO número positivo: ");
            numeroN = scanner.nextInt();
        }
        Ejercicio2 miCalculadora = new Ejercicio2();
        int resultado = miCalculadora.sumarYMostrarProceso(numeroN);
        System.out.println(resultado);

        // Ejercicio 3
        Scanner scanner2 = new Scanner(System.in);
        System.out.print(" \nIngresa un número entero para ver su tabla de multiplicar: ");
        int numeroIngresado = scanner2.nextInt();
        Ejercicio3 ejercicio3 = new Ejercicio3();
        ejercicio3.generarTabla(numeroIngresado);

        // Ejercicio 4
        Ejercicio4 ejercicio4 = new Ejercicio4();
        ejercicio4.validarClave(scanner);

        // Ejercicio 5
        Ejercicio5 ejercicio5 = new Ejercicio5();
        ejercicio5.filtrarParesImpares();

        // Ejercicio 6
        Ejercicio6 ejercicio6 = new Ejercicio6();
        ejercicio6.simularCronometro();

        // Ejercicio 7
        System.out.print(" \nIngresa un número entero grande para contar sus dígitos: ");
        long numeroGrande = scanner.nextLong();
        Ejercicio7 ejercicio7 = new Ejercicio7();
        ejercicio7.contarDigitos(numeroGrande);

        // Ejercicio 8
        System.out.print("\nIngresa la cantidad de números de Fibonacci que deseas ver (N): ");
        int numeroA = scanner.nextInt();
        Ejercicio8 ejercicio8 = new Ejercicio8();
        ejercicio8.generarFibonacci(numeroA);

        // Ejercicio 9
        System.out.print("\nIngresa un número entero positivo para saber si es primo: ");
        int numeroPrimo = scanner.nextInt();
        Ejercicio9 ejercicio9 = new Ejercicio9();
        ejercicio9.verificarPrimo(numeroPrimo);

        // Ejercicio 10
        System.out.print("\nIngresa la altura para tu pirámide: ");
        int alturaPiramide = scanner.nextInt();
        Ejercicio10 ejercicio10 = new Ejercicio10();
        ejercicio10.dibujarPiramide(alturaPiramide);
        scanner.close();
    }
}