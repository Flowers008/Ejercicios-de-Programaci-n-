import java.util.Scanner;

void main() {


    Scanner teclado = new Scanner(System.in);

    // Pedimos el número de ciudades
    System.out.print("¿Cuántas ciudades vas a introducir? ");
    int numeroCiudades = teclado.nextInt();

    // Pedimos el número de días
    System.out.print("¿Cuántos días vas a registrar? ");
    int numeroDias = teclado.nextInt();

    // Pedimos el número de horas por día
    System.out.print("¿Cuántas horas por día vas a registrar? ");
    int numeroHoras = teclado.nextInt();

    // Creamos el array tridimensional:
    // [ciudad][día][hora]
    double[][][] temperaturas = new double[numeroCiudades][numeroDias][numeroHoras];

    // Creamos un array para guardar los nombres de las ciudades
    String[] ciudades = new String[numeroCiudades];

    // Pedimos los nombres de las ciudades
    for (int i = 0; i < numeroCiudades; i++) {
        System.out.print("Introduce el nombre de la ciudad " + (i + 1) + ": ");
        ciudades[i] = teclado.next();
    }

    // Pedimos las temperaturas
    for (int i = 0; i < numeroCiudades; i++) {

        System.out.println("\nCiudad: " + ciudades[i]);

        for (int j = 0; j < numeroDias; j++) {

            System.out.println("Día " + (j + 1) + ":");

            for (int k = 0; k < numeroHoras; k++) {

                System.out.print("  Temperatura de la hora " + (k + 1) + ": ");
                temperaturas[i][j][k] = teclado.nextDouble();
            }
        }
    }

    // Mostramos la temperatura media por ciudad
    System.out.println("\n--- TEMPERATURA MEDIA POR CIUDAD ---");

    for (int i = 0; i < numeroCiudades; i++) {

        double sumaCiudad = 0;

        for (int j = 0; j < numeroDias; j++) {

            for (int k = 0; k < numeroHoras; k++) {

                sumaCiudad = sumaCiudad + temperaturas[i][j][k];
            }
        }

        double mediaCiudad = sumaCiudad / (numeroDias * numeroHoras);

        System.out.println(ciudades[i] + ": " + mediaCiudad + " grados");
    }

    // Mostramos la temperatura media por día
    System.out.println("\n--- TEMPERATURA MEDIA POR DÍA ---");

    for (int j = 0; j < numeroDias; j++) {

        double sumaDia = 0;

        for (int i = 0; i < numeroCiudades; i++) {

            for (int k = 0; k < numeroHoras; k++) {

                sumaDia = sumaDia + temperaturas[i][j][k];
            }
        }

        double mediaDia = sumaDia / (numeroCiudades * numeroHoras);

        System.out.println("Día " + (j + 1) + ": " + mediaDia + " grados");
    }

    teclado.close();
}
