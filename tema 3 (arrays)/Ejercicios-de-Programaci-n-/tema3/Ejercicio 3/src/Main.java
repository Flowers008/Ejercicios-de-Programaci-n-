import java.util.Scanner;

class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] letras = new char[26];

        for (int i = 0; i < letras.length; i++) {
            letras[i] = (char) ('A' + i);
        }

        StringBuilder cadena = new StringBuilder();
        int posicion;

        System.out.println("Introduce posiciones (0-25). Escribe -1 para terminar:");

        do {
            System.out.print("Posición: ");
            posicion = sc.nextInt();

            if (posicion != -1) {
                if (posicion >= 0 && posicion < letras.length) {
                    cadena.append(letras[posicion]);
                } else {
                    System.out.println("Error, inserte otro número.");
                }
            }

        } while (posicion != -1);

        System.out.println("Cadena resultante: " + cadena);

        sc.close();
    }
}