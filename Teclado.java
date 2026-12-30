import java.util.Scanner;

public class Teclado {
    private static final Scanner sc = new Scanner(System.in);

    // Repite la pregunta hasta recibir un entero dentro del rango
    public static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(texto);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // no es un número: se vuelve a pedir
            }
            System.out.println("Valor no válido (de " + min + " a " + max + ").");
        }
    }
}
