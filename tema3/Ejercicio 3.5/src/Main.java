import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] especiesAceptadas = {"perro", "gato", "conejo", "loro", "tortuga"};
        ArrayList<String> rescatados = new ArrayList<>();
        Map<String, String> cuidadores = new HashMap<>();
        Queue<String> colaAdopcion = new LinkedList<>();
        char opcion = 0;

        do {
            System.out.println("\n--- GESTIÓN DE REFUGIO DE ANIMALES ---");
            System.out.println("a) Ver especies aceptadas");
            System.out.println("b) Agregar un nuevo animal al listado de rescatados");
            System.out.println("c) Asignar un cuidador a un animal");
            System.out.println("d) Pasar un animal a la cola de espera de adopción");
            System.out.println("e) Adoptar un animal");
            System.out.println("f) Listar todos los animales y sus cuidadores actuales");
            System.out.println("g) Salir");
            System.out.print("Elige una opción: ");

            String input = sc.nextLine().toLowerCase();
            opcion = input.charAt(0);

            switch (opcion) {
                case 'a':
                    System.out.println("\n--- Especies Aceptadas ---");
                    for (String especie : especiesAceptadas) {
                        System.out.println("- " + especie);
                    }
                    break;

                case 'b':
                    System.out.print("Introduce el nombre del animal: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Introduce la especie (perro, gato, conejo, loro, tortuga): ");
                    String especie = sc.nextLine().trim().toLowerCase();

                    boolean aceptada = false;
                    for (String esp : especiesAceptadas) {
                        if (esp.equals(especie)) {
                            aceptada = true;
                            break;
                        }
                    }

                    if (aceptada) {
                        String registro = nombre + " - " + especie;
                        rescatados.add(registro);
                        System.out.println("¡Animal agregado correctamente: " + registro + "!");
                    } else {
                        System.out.println("Error: Esa especie no está aceptada en este refugio.");
                    }
                    break;

                case 'c':
                    System.out.print("Introduce el nombre del animal: ");
                    String animalMap = sc.nextLine().trim();
                    System.out.print("Introduce el nombre del cuidador/a: ");
                    String cuidador = sc.nextLine().trim();

                    cuidadores.put(animalMap, cuidador);
                    System.out.println("¡Cuidador/a asignado/a correctamente!");
                    break;

                case 'd':
                    if (rescatados.isEmpty()) {
                        System.out.println("No hay animales rescatados actualmente.");
                        break;
                    }
                    System.out.println("\n--- Animales Rescatados ---");
                    for (int i = 0; i < rescatados.size(); i++) {
                        System.out.println((i + 1) + ". " + rescatados.get(i));
                    }
                    System.out.print("Introduce el número del animal que pasa a adopción: ");
                    try {
                        int index = Integer.parseInt(sc.nextLine()) - 1;
                        if (index >= 0 && index < rescatados.size()) {
                            String animalSeleccionado = rescatados.remove(index);
                            colaAdopcion.add(animalSeleccionado);
                            System.out.println("El animal '" + animalSeleccionado + "' ha pasado a la cola de adopción.");
                        } else {
                            System.out.println("Número no válido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Por favor, introduce un número válido.");
                    }
                    break;

                case 'e':
                    if (colaAdopcion.isEmpty()) {
                        System.out.println("No hay animales en la cola de adopción en este momento.");
                    } else {
                        // Saca al primer animal de la cola (FIFO)
                        String adoptado = colaAdopcion.poll();
                        System.out.println("¡Proceso exitoso! El animal ha sido adoptado: " + adoptado);
                    }
                    break;

                case 'f':
                    if (cuidadores.isEmpty()) {
                        System.out.println("No hay registros de cuidadores asignados.");
                    } else {
                        System.out.println("\n--- Relación Animales - Cuidadores ---");
                        for (Map.Entry<String, String> entry : cuidadores.entrySet()) {
                            System.out.println("Animal: " + entry.getKey() + " | Cuidador/a: " + entry.getValue());
                        }
                    }
                    break;

                case 'g':
                    System.out.println("Saliendo del programa. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, selecciona una letra entre la 'a' y la 'g'.");
            }
        } while (opcion != 'g');

        sc.close();
    }
}