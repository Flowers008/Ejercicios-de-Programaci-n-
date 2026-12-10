import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Queue<String> colaProductos = new LinkedList<>();
        Queue<LocalDate> colaCaducidades = new LinkedList<>();

        colaProductos.add("Leche");
        colaCaducidades.add(LocalDate.parse("15/10/2026", formato));

        colaProductos.add("Yogur");
        colaCaducidades.add(LocalDate.parse("01/12/2026", formato));

        colaProductos.add("Arroz");
        colaCaducidades.add(LocalDate.parse("20/05/2027", formato));

        colaProductos.add("Pan de molde");
        colaCaducidades.add(LocalDate.parse("04/12/2026", formato));

        colaProductos.add("Conservas");
        colaCaducidades.add(LocalDate.parse("10/08/2028", formato));

        System.out.println("--- ESTADO INICIAL DE LAS COLAS ---");
        mostrarInventario(colaProductos, colaCaducidades, formato);

                LocalDate fechaReferencia = null;
                while (fechaReferencia == null) {
                    System.out.print("\nIntroduce la fecha actual o de referencia (dd/MM/yyyy): ");
                    String fecha = sc.nextLine();
                    try {
                        fechaReferencia = LocalDate.parse(fecha, formato);
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato incorrecto. Por favor, usa el formato dd/MM/yyyy (ej. 04/12/2026)");
            }
        }

        int totalElementos = colaProductos.size();
        System.out.println("\n--- ALIMENTOS CADUCADOS ---");

        for (int i = 0; i < totalElementos; i++) {
            String productoActual = colaProductos.poll();
            LocalDate fechaActual = colaCaducidades.poll();

            if (fechaActual.isBefore(fechaReferencia)) {
                System.out.println("ELIMINADO: " + productoActual + " (" + fechaActual.format(formato) + ")");
            } else {
                colaProductos.add(productoActual);
                colaCaducidades.add(fechaActual);
            }
        }

        System.out.println("\n--- ESTADO FINAL ---");
        mostrarInventario(colaProductos, colaCaducidades, formato);

        sc.close();
    }

    public static void mostrarInventario(Queue<String> productos, Queue<LocalDate> fechas, DateTimeFormatter formato) {
        if (productos.isEmpty()) {
            System.out.println("Las colas están vacías.");
            return;
        }

        int tamano = productos.size();
        for (int i = 0; i < tamano; i++) {
            String prod = productos.poll();
            LocalDate fec = fechas.poll();

            System.out.println("- " + prod + " (Caduca el " + fec.format(formato) + ")");

            productos.add(prod);
            fechas.add(fec);
        }
    }
}