public class Ejercicio6 {
    public void simularCronometro() {
        System.out.println("\nCronómetro Digital ");
        for (int minutos = 0; minutos <= 5; minutos++) {
            for (int segundos = 0; segundos <= 59; segundos++) {
                System.out.printf("%02d:%02d\n", minutos, segundos);

            }

        }
    }
}