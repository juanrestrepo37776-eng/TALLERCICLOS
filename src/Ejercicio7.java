public class Ejercicio7 {
    public void contarDigitos(long numero) {

        long numeroOriginal = numero;
        int contadorDigitos = 0;
        System.out.println("\nContador de Dígitos ");
        if (numero == 0) {
            contadorDigitos = 1;
        } else {
            if (numero < 0) {
                numero = Math.abs(numero);
            }
            while (numero > 0) {
                numero = numero / 10;
                contadorDigitos++;
            }
        }
        System.out.println("El número " + numeroOriginal + " tiene " + contadorDigitos + " dígitos.");
    }
}
