import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();

        try {
            personas.add(new Persona("Ana Martínez", 14, 5, 1985, "Calle Mayor 12", "03201", "Elche"));
            personas.add(new Persona("Carlos Gómez", 22, 11, 2012, "Av. de la Libertad 45", "03204", "Elche"));
            personas.add(new Persona("Elena Ruiz", 3, 2, 1978, "Gran Vía 8", "28013", "Madrid"));
            personas.add(new Persona("Javier López", 19, 8, 2008, "Calle Real 30", "46001", "Valencia"));
            personas.add(new Persona("Lucía Fernández", 29, 2, 2000, "Plaza Baix 4", "03202", "elche"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear persona: " + e.getMessage());
            return;
        }

        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }

        Persona mayor = personas.get(0);
        for (Persona p : personas) {
            if (p.getFechaNacimiento().isBefore(mayor.getFechaNacimiento())) {
                mayor = p;
            }
        }
        System.out.println("Persona de mayor edad: " + mayor.getNombre() + " (" + mayor.getEdad() + " años)");

        System.out.println("\nPersonas que viven en Elche:");
        for (Persona p : personas) {
            if (p.getCiudad().equalsIgnoreCase("Elche")) {
                System.out.println("- " + p.getNombre());
            }
        }

        int contadorMayoresEdad = 0;
        for (Persona p : personas) {
            if (p.esMayorDeEdad()) {
                contadorMayoresEdad++;
            }
        }
        System.out.println("\nNúmero de personas mayores de edad: " + contadorMayoresEdad);
    }
}