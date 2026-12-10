import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static Set<String> porteros = new HashSet<>();
    private static Set<String> defensas = new HashSet<>();
    private static Set<String> centrocampistas = new HashSet<>();
    private static Set<String> delanteros = new HashSet<>();

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();

            opcion = leerEntero("Elige una opción: ");

            if (opcion == 1) {
                altaJugador();
            } else if (opcion == 2) {
                bajaJugador();
            } else if (opcion == 3) {
                modificarJugador();
            } else if (opcion == 4) {
                mostrarJugadores();
            } else if (opcion == 0) {
                System.out.println("Fin del programa.");
            } else {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n===== MERCADO DE INVIERNO =====");
        System.out.println("1. Dar de alta un jugador");
        System.out.println("2. Dar de baja un jugador");
        System.out.println("3. Modificar un jugador");
        System.out.println("4. Mostrar tus jugadores");
        System.out.println("0. Salir");
    }

    public static void altaJugador() {

        Set<String> conjunto = elegirRol();

        if (conjunto == null) {
            return;
        }

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (conjunto.contains(nombre)) {
            System.out.println("Ese jugador ya está en ese rol.");
        } else {
            conjunto.add(nombre);
            System.out.println("Jugador añadido correctamente.");
        }
    }

    public static void bajaJugador() {

        Set<String> conjunto = elegirRol();

        if (conjunto == null) {
            return;
        }

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (conjunto.contains(nombre)) {
            conjunto.remove(nombre);
            System.out.println("Jugador eliminado correctamente.");
        } else {
            System.out.println("Ese jugador no está en ese rol.");
        }
    }

    public static void modificarJugador() {

        System.out.println("\n¿Qué quieres modificar?");
        System.out.println("1. Cambiar el nombre del jugador");
        System.out.println("2. Cambiar el rol del jugador");

        int opcion = leerEntero("Elige una opción: ");

        if (opcion == 1) {
            modificarNombre();
        } else if (opcion == 2) {
            cambiarRol();
        } else {
            System.out.println("Opción no válida.");
        }
    }

    public static void modificarNombre() {

        Set<String> conjunto = elegirRol();

        if (conjunto == null) {
            return;
        }

        String nombreAntiguo = leerNombre("Introduce el nombre actual: ");

        if (!conjunto.contains(nombreAntiguo)) {
            System.out.println("Ese jugador no está en ese rol.");
            return;
        }

        String nombreNuevo = leerNombre("Introduce el nuevo nombre: ");

        if (conjunto.contains(nombreNuevo)) {
            System.out.println("Ese nombre ya está en ese rol.");
            return;
        }

        conjunto.remove(nombreAntiguo);
        conjunto.add(nombreNuevo);

        System.out.println("Nombre modificado correctamente.");
    }

    public static void cambiarRol() {

        System.out.println("\nROL ACTUAL");
        Set<String> conjuntoActual = elegirRol();

        if (conjuntoActual == null) {
            return;
        }

        String nombre = leerNombre("Introduce el nombre del jugador: ");

        if (!conjuntoActual.contains(nombre)) {
            System.out.println("Ese jugador no está en ese rol.");
            return;
        }

        System.out.println("\nROL NUEVO");
        Set<String> conjuntoNuevo = elegirRol();

        if (conjuntoNuevo == null) {
            return;
        }

        if (conjuntoNuevo.contains(nombre)) {
            System.out.println("Ese jugador ya está en el nuevo rol.");
            return;
        }

        conjuntoActual.remove(nombre);
        conjuntoNuevo.add(nombre);

        System.out.println("Rol cambiado correctamente.");
    }

    public static Set<String> elegirRol() {

        System.out.println("\nElige un rol:");
        System.out.println("1. Portero");
        System.out.println("2. Defensa");
        System.out.println("3. Centrocampista");
        System.out.println("4. Delantero");

        int opcion = leerEntero("Opción: ");

        if (opcion == 1) {
            return porteros;
        } else if (opcion == 2) {
            return defensas;
        } else if (opcion == 3) {
            return centrocampistas;
        } else if (opcion == 4) {
            return delanteros;
        } else {
            System.out.println("Rol no válido.");
            return null;
        }
    }

    public static String leerNombre(String mensaje) {

        String nombre;

        do {
            System.out.print(mensaje);
            nombre = sc.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }

        } while (nombre.isEmpty());

        return nombre;
    }

    public static int leerEntero(String mensaje) {

        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();

            try {
                numero = Integer.parseInt(texto);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero.");
            }
        }

        return numero;
    }

    public static void mostrarJugadores() {

        System.out.println("\n===== JUGADORES DISPONIBLES =====");

        mostrarConjunto("PORTEROS", porteros);
        mostrarConjunto("DEFENSAS", defensas);
        mostrarConjunto("CENTROCAMPISTAS", centrocampistas);
        mostrarConjunto("DELANTEROS", delanteros);
    }

    public static void mostrarConjunto(String titulo, Set<String> jugadores) {

        System.out.println("\n" + titulo + ":");

        if (jugadores.isEmpty()) {
            System.out.println("- No hay jugadores.");
        } else {
            for (String jugador : jugadores) {
                System.out.println("- " + jugador);
            }
        }
    }
}