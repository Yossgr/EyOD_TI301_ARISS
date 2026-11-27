import java.util.Scanner;

public class Potencias {
    public static double powerLento(double x, int n) {
        if (x == 0.0 && n < 0) {
            throw new IllegalArgumentException("No se puede elevar cero a un exponente negativo.");
        }

        long exponente = Math.abs((long) n);
        double resultado = 1.0;
        for (long i = 0; i < exponente; i++) {
            resultado *= x;
        }
        return n < 0 ? 1.0 / resultado : resultado;
    }
 
    public static double powerRapido(double x, int n) {
        if (x == 0.0 && n < 0) {
            throw new IllegalArgumentException("No se puede elevar cero a un exponente negativo.");
        }

        long exponente = Math.abs((long) n);
        double resultado = powerRapidoPositivo(x, exponente);
        return n < 0 ? 1.0 / resultado : resultado;
    }

    private static double powerRapidoPositivo(double x, long n) {
        if (n == 0) {
            return 1.0;
        }
 
        double parcial = powerRapidoPositivo(x, n / 2);
        double resultado = parcial * parcial;
 
        if (n % 2 != 0) {
            resultado *= x;
        }
        return resultado;
    }
 
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingresa la base: ");
            if (!entrada.hasNextDouble()) {
                System.out.println("La base debe ser un numero.");
                return;
            }
            double base = entrada.nextDouble();

            System.out.print("Ingresa el exponente entero: ");
            if (!entrada.hasNextInt()) {
                System.out.println("El exponente debe ser un numero entero.");
                return;
            }
            int exponente = entrada.nextInt();

            if (base == 0.0 && exponente < 0) {
                System.out.println("No se puede elevar cero a un exponente negativo.");
                return;
            }

            System.out.println("Resultado lento: " + powerLento(base, exponente));
            System.out.println("Resultado rapido: " + powerRapido(base, exponente));
        }
    }
}