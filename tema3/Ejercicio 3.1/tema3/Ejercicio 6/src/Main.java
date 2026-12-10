import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int[] codigos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};

        int[] unidades = new int[codigos.length];

        String continuar;

        do {
            System.out.print("Introduce el código del producto: ");
            int codigo = sc.nextInt();

            int posicion = -1;
            for (int i = 0; i < codigos.length; i++) {
                if (codigos[i] == codigo) {
                    posicion = i;
                }
            }

            if (posicion == -1) {
                System.out.println("Código no válido. Inténtalo de nuevo.");
            } else {
                System.out.print("Introduce el número de unidades vendidas: ");
                int cantidad = sc.nextInt();

                if (cantidad < 0) {
                    System.out.println("El número de unidades debe ser positivo.");
                } else {
                    unidades[posicion] += cantidad;
                }
            }

            System.out.print("¿Quieres introducir otra venta? (s/n): ");
            continuar = sc.next();

        } while (continuar.equalsIgnoreCase("s"));

        for (int x = 0; x < unidades.length - 1; x++) {
            for (int y = 0; y < unidades.length - 1 - x; y++) {

                if (unidades[y] > unidades[y + 1]) {
                    
                    // Intercambiar unidades
                    int auxUnidades = unidades[y];
                    unidades[y] = unidades[y + 1];
                    unidades[y + 1] = auxUnidades;

                    // Intercambiar también el código
                    int auxCodigo = codigos[y];
                    codigos[y] = codigos[y + 1];
                    codigos[y + 1] = auxCodigo;
                }
            }
        }

        System.out.println("Ventas del día (ordenadas de menor a mayor):");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("Producto " + codigos[i] + ": " + unidades[i] + " unidades");
        }

        sc.close();
    }
}