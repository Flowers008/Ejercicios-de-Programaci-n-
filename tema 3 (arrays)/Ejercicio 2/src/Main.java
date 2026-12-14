import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();

        System.out.print("¿Cuántos números quieres generar?: ");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = aleatorio.nextInt(100);
        }

        System.out.println("Valores del array:");
        for (int numero : numeros) {
            System.out.println(numero);
            suma = suma + numero;
        }

        System.out.println("La suma de todos los valores es: " + suma);

        sc.close();
    }
}