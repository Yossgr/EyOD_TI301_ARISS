import java.util.Scanner;

public class SumaRecursiva{
    public static int linearSum(int[] data, int n){
        if(n == 0){
            return 0;
        }
        return linearSum(data, n - 1) + data[n - 1];
    }
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.print("Cuantos numeros quieres sumar? ");
        int cantidad = entrada.nextInt();
        if(cantidad < 0){
            System.out.println("La cantidad no puede ser negativa.");
            entrada.close();
            return;
        }

        int[] numeros = new int[cantidad];
        for(int i = 0; i < cantidad; i++){
            System.out.print("Escribe el numero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("La suma es: " + linearSum(numeros, numeros.length));
        entrada.close();
    }
}