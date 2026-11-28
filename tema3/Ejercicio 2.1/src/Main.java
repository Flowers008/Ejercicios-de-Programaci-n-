import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

void main() {

    Scanner sc = new Scanner(System.in);

    ArrayList<Double> numeros = new ArrayList<>();

    String continuar;
    boolean numeroValido;

    do {
        double numero = 0;
        numeroValido = false;

        do {
            try {
                System.out.print("Introduce un número real: ");
                numero = sc.nextDouble();

                numeroValido = true;

            } catch (InputMismatchException e) {
                System.out.println("Error: debes introducir un número válido.");
                sc.nextLine();
            }

        } while (!numeroValido);

        numeros.add(numero);

        System.out.print("¿Quieres introducir otro número? (s/n): ");
        continuar = sc.next();

    } while (continuar.equalsIgnoreCase("s"));

    int opcion;
    boolean salir = false;

    // 2. Menú de operaciones
    do {
        System.out.println("\n===== MENÚ =====");
        System.out.println("a) Ver valor máximo y mínimo");
        System.out.println("b) Buscar un número");
        System.out.println("c) Buscar y borrar un número");
        System.out.println("d) Convertir el ArrayList en un array");
        System.out.println("e) Mostrar número de elementos");
        System.out.println("f) Insertar un número al final");
        System.out.println("g) Insertar un número en una posición");
        System.out.println("h) Borrar un número de una posición");
        System.out.println("i) Calcular suma y media");
        System.out.println("j) Finalizar");
        System.out.print("Elige una opción: ");

        String opcionTexto = sc.next();
        opcion = opcionTexto.charAt(0);

        switch (opcion) {

            case 'a':
                if (numeros.isEmpty()) {
                    System.out.println("El ArrayList está vacío.");
                } else {

                    double maximo = numeros.getFirst();
                    double minimo = numeros.getFirst();

                    for (double numeroActual : numeros) {

                        if (numeroActual > maximo) {
                            maximo = numeroActual;
                        }

                        if (numeroActual < minimo) {
                            minimo = numeroActual;
                        }
                    }

                    System.out.println("Valor máximo: " + maximo);
                    System.out.println("Valor mínimo: " + minimo);
                }
                break;

            case 'b':
                buscarNumero(sc, numeros);
                break;

            case 'c':
                borrarNumero(sc, numeros);
                break;

            case 'd':
                convertirEnArray(numeros);
                break;

            case 'e':
                if (numeros.isEmpty()) {
                    System.out.println("El ArrayList está vacío.");
                } else {
                    System.out.println("El ArrayList contiene " + numeros.size() + " elementos.");
                }
                break;

            case 'f':
                insertarAlFinal(sc, numeros);
                break;

            case 'g':
                insertarEnPosicion(sc, numeros);
                break;

            case 'h':
                borrarEnPosicion(sc, numeros);
                break;

            case 'i':
                calcularSumaYMedia(numeros);
                break;

            case 'j':
                System.out.println("Programa finalizado.");
                salir = true;
                break;

            default:
                System.out.println("Opción no válida.");
        }

    } while (!salir);

    sc.close();
}

public static void buscarNumero(Scanner teclado, ArrayList<Double> numeros) {

    double numeroBuscado = pedirNumero(teclado, "Introduce el número que quieres buscar: ");

    boolean encontrado = false;

    for (Double numero : numeros) {

        if (numero == numeroBuscado) {
            encontrado = true;
            break;
        }
    }

    if (encontrado) {
        System.out.println("El número " + numeroBuscado + " se encuentra en el ArrayList.");
    } else {
        System.out.println("El número " + numeroBuscado + " no se encuentra en el ArrayList.");
    }
}

public static void borrarNumero(Scanner teclado, ArrayList<Double> numeros) {

    double numeroBuscado = pedirNumero(teclado, "Introduce el número que quieres borrar: ");

    boolean borrado = numeros.remove(numeroBuscado);

    if (borrado) {
        System.out.println("El número " + numeroBuscado + " ha sido borrado.");
    } else {
        System.out.println("Error: el número " + numeroBuscado + " no se encuentra en el ArrayList.");
    }
}

public static void convertirEnArray(ArrayList<Double> numeros) {

    if (numeros.isEmpty()) {
        System.out.println("El ArrayList está vacío.");
        return;
    }

    Double[] arrayNumeros = numeros.toArray(new Double[0]);

    System.out.println("Contenido del array:");

    for (int i = 0; i < arrayNumeros.length; i++) {
        System.out.println("Posición " + i + ": " + arrayNumeros[i]);
    }
}

public static void insertarAlFinal(Scanner teclado, ArrayList<Double> numeros) {

    double numeroNuevo = pedirNumero(teclado, "Introduce el número que quieres añadir al final: ");

    numeros.add(numeroNuevo);

    System.out.println("Número añadido correctamente.");
}

public static void insertarEnPosicion(Scanner teclado, ArrayList<Double> numeros) {

    double numeroNuevo = pedirNumero(teclado, "Introduce el número que quieres insertar: ");

    int posicion = pedirPosicion(teclado, "Introduce la posición donde quieres insertarlo: ");

    if (posicion >= 0 && posicion <= numeros.size()) {
        numeros.add(posicion, numeroNuevo);
        System.out.println("Número insertado correctamente.");
    } else {
        System.out.println("Error: la posición debe estar entre 0 y " + numeros.size() + ".");
    }
}

public static void borrarEnPosicion(Scanner teclado, ArrayList<Double> numeros) {

    if (numeros.isEmpty()) {
        System.out.println("El ArrayList está vacío.");
        return;
    }

    int posicion = pedirPosicion(teclado, "Introduce la posición del número que quieres borrar: ");

    if (posicion >= 0 && posicion < numeros.size()) {

        double numeroBorrado = numeros.remove(posicion);

        System.out.println("Se ha borrado el número " + numeroBorrado + ".");

    } else {
        System.out.println("Error: la posición debe estar entre 0 y " + (numeros.size() - 1) + ".");
    }
}

public static void calcularSumaYMedia(ArrayList<Double> numeros) {

    if (numeros.isEmpty()) {
        System.out.println("El ArrayList está vacío.");
        return;
    }

    double suma = 0;

    for (Double numero : numeros) {
        suma += numero;
    }

    double media = suma / numeros.size();

    System.out.println("Suma de los números: " + suma);
    System.out.println("Media aritmética: " + media);
}

public static double pedirNumero(Scanner teclado, String mensaje) {

    double numero = 0;
    boolean valido = false;

    do {
        try {
            System.out.print(mensaje);
            numero = teclado.nextDouble();
            valido = true;

        } catch (InputMismatchException e) {
            System.out.println("Error: debes introducir un número válido.");
            teclado.nextLine();
        }

    } while (!valido);

    return numero;
}

public static int pedirPosicion(Scanner teclado, String mensaje) {

    int posicion = 0;
    boolean valido = false;

    do {
        try {
            System.out.print(mensaje);
            posicion = teclado.nextInt();
            valido = true;

        } catch (InputMismatchException e) {
            System.out.println("Error: debes introducir un número entero.");
            teclado.nextLine();
        }

    } while (!valido);

    return posicion;
}

