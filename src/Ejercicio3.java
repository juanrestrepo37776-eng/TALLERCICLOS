public class Ejercicio3 {
    public void generarTabla(int numero) {
        System.out.println("\n Tabla de multiplicar del " + numero);
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
    }
}