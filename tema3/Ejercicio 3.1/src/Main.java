import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final Pattern patron =
            Pattern.compile("^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ]{1,15}\\s[A-Za-zÁÉÍÓÚÜÑáéíóúüñ]{1,20}$");

    public static void main(String[] args) {
        Set<String> porteros = new HashSet<>();
        Set<String> defensas = new HashSet<>();
        Set<String> centrocampistas = new HashSet<>();
        Set<String> delanteros = new HashSet<>();

        int opcion;

        do {
            mostrarMenu();

            try {
                opcion = leerEntero("Elige una opción: ");

                switch (opcion) {
                    case 1 -> altaJugador(porteros, defensas, centrocampistas, delanteros);
                    case 2 -> bajaJugador(porteros, defensas, centrocampistas, delanteros);
                    case 3 -> modificarJugador(porteros, defensas, centrocampistas, delanteros);
                    case 4 -> mostrarMercado(porteros, defensas, centrocampistas, delanteros);
                    case 0 -> System.out.println("Fin del programa");
                    default -> System.out.println("Opción no válida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: debes introducir un número entero.");
                sc.nextLine();
                opcion = -1;
            } catch (Exception e) {
                System.out.println("Error inesperado");
                opcion = -1;
            }

        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MERCADO DE INVIERNO =====");
        System.out.println("1. Dar de alta un jugador");
        System.out.println("2. Dar de baja un jugador");
        System.out.println("3. Modificar un jugador");
        System.out.println("4. Mostrar tus jugadores");
        System.out.println("0. Salir");
    }

    private static void altaJugador(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        Set<String> conjunto = elegirRol(porteros, defensas, centrocampistas, delanteros);

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (conjunto.contains(nombre)) {
            System.out.println("Ese jugador ya está disponible en ese rol.");
        } else {
            conjunto.add(nombre);
            System.out.println("Jugador añadido correctamente.");
        }
    }

    private static void bajaJugador(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        Set<String> conjunto = elegirRol(porteros, defensas, centrocampistas, delanteros);

        if (conjunto == null) {
            return;
        }

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (conjunto.contains(nombre)) {
            conjunto.remove(nombre);
            System.out.println("Jugador eliminado correctamente.");
        } else {
            System.out.println("Ese jugador no está disponible en ese rol.");
        }
    }

    private static void modificarJugador(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        System.out.println("¿Qué tipo de modificación quieres hacer?");
        System.out.println("1. Cambiar el nombre dentro del mismo rol");
        System.out.println("2. Cambiar el rol del jugador");

        int tipo = leerEntero("Elige una opción: ");

        if (tipo == 1) {
            modificarNombre(porteros, defensas, centrocampistas, delanteros);
        } else if (tipo == 2) {
            cambiarRol(porteros, defensas, centrocampistas, delanteros);
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private static void modificarNombre(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        Set<String> conjunto = elegirRol(porteros, defensas, centrocampistas, delanteros);

        if (conjunto == null) {
            return;
        }

        String nombreAntiguo = leerNombre("Introduce el nombre actual: ");

        if (!conjunto.contains(nombreAntiguo)) {
            System.out.println("Ese jugador no está disponible en ese rol.");
            return;
        }

        String nombreNuevo = leerNombre("Introduce el nuevo nombre: ");

        if (conjunto.contains(nombreNuevo)) {
            System.out.println("El nuevo nombre ya existe en ese rol.");
            return;
        }

        conjunto.remove(nombreAntiguo);
        conjunto.add(nombreNuevo);

        System.out.println("Nombre modificado correctamente.");
    }

    private static void cambiarRol(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        System.out.println("ROL ACTUAL");
        Set<String> conjuntoActual = elegirRol(porteros, defensas, centrocampistas, delanteros);

        if (conjuntoActual == null) {
            return;
        }

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (!conjuntoActual.contains(nombre)) {
            System.out.println("Ese jugador no está disponible en ese rol.");
            return;
        }

        System.out.println("ROL NUEVO");
        Set<String> conjuntoNuevo = elegirRol(porteros, defensas, centrocampistas, delanteros);

        if (conjuntoNuevo == null) {
            return;
        }

        if (conjuntoNuevo.contains(nombre)) {
            System.out.println("Ese jugador ya está disponible en el nuevo rol.");
            return;
        }

        conjuntoActual.remove(nombre);
        conjuntoNuevo.add(nombre);

        System.out.println("Rol cambiado correctamente.");
    }

    private static Set<String> elegirRol(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        System.out.println("\nElige un rol:");
        System.out.println("1. Portero");
        System.out.println("2. Defensa");
        System.out.println("3. Centrocampista");
        System.out.println("4. Delantero");

        int opcion = leerEntero("Opción: ");

        return switch (opcion) {
            case 1 -> porteros;
            case 2 -> defensas;
            case 3 -> centrocampistas;
            case 4 -> delanteros;
            default -> {
                System.out.println("Rol no válido.");
                yield null;
            }
        };
    }

    private static String leerNombre(String mensaje) {
        String nombre;

        do {
            System.out.print(mensaje);
            nombre = sc.nextLine().trim();

            if (!patron.matcher(nombre).matches()) {
                System.out.println("Nombre no válido. Usa solo letras, espacios, guiones o apóstrofes.");
            }

        } while (!patron.matcher(nombre).matches());

        return nombre;
    }

    private static int leerEntero(String mensaje) {
        int numero = 0;
        boolean valido = false;

        do {
            try {
                System.out.print(mensaje);
                numero = Integer.parseInt(sc.nextLine().trim());
                valido = true;

            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero.");
            }

        } while (!valido);

        return numero;
    }

    private static void mostrarMercado(
            Set<String> porteros,
            Set<String> defensas,
            Set<String> centrocampistas,
            Set<String> delanteros) {

        System.out.println("\n===== JUGADORES DISPONIBLES =====");

        mostrarConjunto("PORTEROS", porteros);
        mostrarConjunto("DEFENSAS", defensas);
        mostrarConjunto("CENTROCAMPISTAS", centrocampistas);
        mostrarConjunto("DELANTEROS", delanteros);
    }

    private static void mostrarConjunto(String titulo, Set<String> jugadores) {
        System.out.println("\n" + titulo + ":");

        if (jugadores.isEmpty()) {
            System.out.println("- No hay jugadores disponibles.");
        } else {
            for (String jugador : jugadores) {
                System.out.println("- " + jugador);
            }
        }
    }
}