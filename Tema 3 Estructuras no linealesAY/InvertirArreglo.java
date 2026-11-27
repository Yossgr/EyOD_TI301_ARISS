import java.util.Arrays;
import java.util.Scanner;

public class InvertirArreglo {
    public static void reverseArray(int[] data, int low, int high) {
        if (low >= high) {
            return;
        }
 
        int temp = data[low];
        data[low] = data[high];
        data[high] = temp;
 
        reverseArray(data, low + 1, high - 1);
    }
 
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Cuantos numeros quieres invertir? ");
        int cantidad = entrada.nextInt();
        if (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa.");
            entrada.close();
            return;
        }

        int[] arreglo = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Escribe el numero " + (i + 1) + ": ");
            arreglo[i] = entrada.nextInt();
        }

        System.out.println("Antes:   " + Arrays.toString(arreglo));
        reverseArray(arreglo, 0, arreglo.length - 1);
        System.out.println("Despues: " + Arrays.toString(arreglo));
        entrada.close();
    }
}