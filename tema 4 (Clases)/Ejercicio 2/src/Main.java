import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Agenda miAgenda = new Agenda();

        System.out.print("¿Cuántos alumnos vas a introducir?: ");
        int numAlumnos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numAlumnos; i++) {
            System.out.println("\nDatos del alumno " + (i + 1) + ":");
            System.out.print("Código: ");
            String codigo = sc.nextLine();

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Domicilio: ");
            String domicilio = sc.nextLine();

            System.out.print("Teléfono: ");
            String telefono = sc.nextLine();

            Alumno nuevo = new Alumno(codigo, nombre, domicilio, telefono);
            miAgenda.agregarAlumno(nuevo);
        }

        System.out.print("\nIntroduce el código del alumno a buscar: ");
        String codigoBuscado = sc.nextLine();

        Alumno encontrado = miAgenda.buscarPorCodigo(codigoBuscado);

        if (encontrado != null) {
            encontrado.mostrarDatos();
        } else {
            System.out.println("No se encontró ningún alumno con el código: " + codigoBuscado);
        }

        sc.close();
    }
}