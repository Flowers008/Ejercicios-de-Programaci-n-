import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Map<Integer, String> mapa = new HashMap<>();
        int opcion;
        int numero;
        String nombre;

        do {
            opcion = llamarMenu();

            switch (opcion) {
                case 1:

                            System.out.print("Introduce el número de teléfono: ");
                            numero = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Introduce el nombre del contacto: ");
                            nombre = sc.nextLine();
                            mapa.put(numero, nombre);
                            System.out.println("Contacto añadido");
                            break;

                case 2:

                            System.out.print("Introduce el número que quieres borrar: ");
                            numero = sc.nextInt();
                            sc.nextLine();
                            if (mapa.containsKey(numero)) {
                                mapa.remove(numero);
                                System.out.println("Contacto borrado correctamente.");
                            } else {
                                System.out.println("No existe ningún contacto con ese número.");
                            }
                            break;

                case 3:

                    System.out.print("Introduce el número que quieres buscar: ");
                    numero = sc.nextInt();
                    sc.nextLine();
                    if (mapa.containsKey(numero)) {
                        System.out.println("Encontrado: Teléfono: " + numero + ", Nombre: " + mapa.get(numero));
                    } else {
                        System.out.println("El número no está en la agenda.");
                    }
                    break;

                case 4:

                    System.out.print("Introduce el nombre del contacto a eliminar: ");
                    sc.nextLine();
                    nombre = sc.nextLine();

                    Integer claveABorrar = null;
                    for (Integer tel : mapa.keySet()) {
                        if (mapa.get(tel).equalsIgnoreCase(nombre)) {
                            claveABorrar = tel;
                            break;
                        }
                    }

                    if (claveABorrar != null) {
                        mapa.remove(claveABorrar);
                        System.out.println("Contacto con nombre " + nombre + " borrado.");
                    } else {
                        System.out.println("No se encontró ningún contacto con ese nombre.");
                    }
                    break;

                case 5:

                    System.out.print("Introduce el nombre que quieres buscar: ");
                    sc.nextLine();
                    nombre = sc.nextLine();

                    boolean encontrado = false;
                    for (Integer tel : mapa.keySet()) {
                        if (mapa.get(tel).equalsIgnoreCase(nombre)) {
                            System.out.println("Encontrado: Teléfono: " + tel + ", Nombre: " + mapa.get(tel));
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("No se encontró ningún contacto con ese nombre.");
                    }
                    break;

                case 6:

                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);
    }

    public static int llamarMenu() {
        int opcion = 0;
        boolean control = false;

        do {
            try {
                System.out.println("\n-- MENU --");
                System.out.println("1. Añadir un número nuevo");
                System.out.println("2. Borrar un número");
                System.out.println("3. Buscar un número");
                System.out.println("4. Borrar por nombre");
                System.out.println("5. Buscar por nombre");
                System.out.println("6. Salir");

                System.out.print("Elige una opcion: ");
                opcion = sc.nextInt();
                control = true;

            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Introduzca una opción valida.");
                sc.next();
            }

        } while (!control);

        return opcion;
    }
}