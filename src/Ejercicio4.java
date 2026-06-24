import java.util.Scanner;

public class Ejercicio4 {

    public void validarClave(Scanner scanner) {
        String ClaveCorrecta = "hola123";
        int intentos = 0;
        int maxIntentos = 3;
        boolean accesoConcedido = false;

        System.out.println("\n Sistema de Seguridad ");
        while (intentos < maxIntentos && !accesoConcedido) {
            System.out.print("Ingresa la contraseña (intento " + (intentos + 1) + " de " + maxIntentos + "): ");
            String ClaveIngresada = scanner.next();
            if (ClaveIngresada.equals(ClaveCorrecta)) {
                accesoConcedido = true;
            } else {
                System.out.println("Contraseña incorrecta.");
                intentos++;
            }
        }
        if (accesoConcedido) {
            System.out.println("¡Acceso concedido!");
        } else {
            System.out.println("Cuenta bloqueada. Has agotado tus 3 intentos.");
        }
    }
}
