import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un texto: ");
        String texto = sc.nextLine().toLowerCase();

        int[] contador = new int[26];

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra >= 'a' && letra <= 'z') {
                int posicion = letra - 'a';
                contador[posicion]++;
            }
        }

        System.out.println("Resultado:");
        for (int i = 0; i < contador.length; i++) {
            if (contador[i] > 0) {
                char letra = (char) ('a' + i);
                System.out.println(letra + ": " + contador[i]);
            }
        }

        sc.close();
    }
}