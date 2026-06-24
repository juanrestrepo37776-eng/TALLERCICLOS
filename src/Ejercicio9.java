public class Ejercicio9 {
    public void verificarPrimo(int numero) {
        System.out.println("\nVerificador de Números Primos ");
        if (numero <= 1) {
            System.out.println("El número " + numero + " NO es primo.");
        } else {
            boolean esPrimo = true;
            int limite = (int) Math.sqrt(numero);
            for (int i = 2; i <= limite; i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) {
                System.out.println("¡El número " + numero + " ES PRIMO!");
            } else {
                System.out.println("El número " + numero + " NO es primo.");
            }
        }
    }
}