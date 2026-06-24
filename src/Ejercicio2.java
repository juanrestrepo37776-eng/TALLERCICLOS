public class Ejercicio2 {

    public int sumarYMostrarProceso(int n) {
        int suma = 0;
        int contador = 1;
        System.out.print("Proceso: ");
        while (contador <= n) {
            suma = suma + contador;
            if (contador == n) {
                System.out.print(contador + " = ");
            } else {
                System.out.print(contador + " + ");
            }
            contador++;
        }
        return suma;
    }
}