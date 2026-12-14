import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Deque<String> pilaLibros = new ArrayDeque<>();
        String opcion = "";

        while (!opcion.equals("f")) {
            System.out.println("\n--- GESTIÓN DE PILA DE LIBROS ---");
            System.out.println("a) Añadir un libro a la pila");
            System.out.println("b) Consultar el libro en la parte superior");
            System.out.println("c) Retirar el libro en la parte superior");
            System.out.println("d) Mostrar todos los libros en la pila");
            System.out.println("e) Verificar si la pila está vacía");
            System.out.println("f) Salir del programa");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextLine().trim().toLowerCase();

            switch (opcion) {

                case "a":

                    System.out.print("Introduce el título del libro: ");
                    String titulo = scanner.nextLine().trim();
                        if (!titulo.isEmpty()) {
                        pilaLibros.push(titulo);
                    System.out.println("Libro añadido: " + titulo);
                } else {
                    System.out.println("El título no puede estar vacío.");
                }
                break;

                case "b":

                    System.out.println("El libro de la parte superior es " + pilaLibros.peek());
                break;

                case "c":

                    System.out.println("El libro " + pilaLibros.pop() + " ha sido retirado correctamente");
                break;

                case "d":

                    System.out.println("Estos son todos los libros de la pila: " + pilaLibros);
                break;

                case "e":

                    if (pilaLibros.isEmpty()) {
                        System.out.println("La pila de libros está vacía");
                    } else {
                        System.out.println("La pila de libros no está vacía");
                    }
                break;

                case "f":

                    System.out.println("Programa finalizado");
                break;

                default:

                    System.out.println("La opcion elegida no es válida");
                break;

            }
        }
    }
}