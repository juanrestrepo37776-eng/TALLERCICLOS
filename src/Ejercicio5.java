public class Ejercicio5 {
    public void filtrarParesImpares() {
        System.out.println("\nFiltro de Pares e Impares ");
        for (int i = 1; i <= 30; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " es Par");
            } else {
                System.out.println(i + " es Impar");
            }
        }
    }
}