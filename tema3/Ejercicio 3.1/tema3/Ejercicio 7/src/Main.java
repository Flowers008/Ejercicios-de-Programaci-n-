import javax.swing.*;

void main() {

    int[][] matriz = new int[4][4];
    boolean rellenada = false;
    int opcion;

    do {

        opcion = mostrarMenu();

        switch (opcion) {

            case 1:
                rellenarMatriz(matriz);
                rellenada = true;
                break;

            case 2:
                if (!rellenada) {
                    JOptionPane.showMessageDialog(null, "Primero debes rellenar la matriz.");
                } else {
                    sumarFila(matriz);
                }
                break;

            case 3:
                if (!rellenada) {
                    JOptionPane.showMessageDialog(null, "Primero debes rellenar la matriz.");
                } else {
                    sumarColumna(matriz);
                }
                break;

            case 4:
                if (!rellenada) {
                    JOptionPane.showMessageDialog(null, "Primero debes rellenar la matriz.");
                } else {
                    sumarDiagonalPrincipal(matriz);
                }
                break;

            case 5:
                if (!rellenada) {
                    JOptionPane.showMessageDialog(null, "Primero debes rellenar la matriz.");
                } else {
                    sumarDiagonalInversa(matriz);
                }
                break;

            case 6:
                if (!rellenada) {
                    JOptionPane.showMessageDialog(null, "Primero debes rellenar la matriz.");
                } else {
                    calcularMedia(matriz);
                }
                break;

            case 7:
                JOptionPane.showMessageDialog(null, "¡Hasta luego!");
                break;

            default:
                JOptionPane.showMessageDialog(null, "Opción no válida");
                break;
        }

    } while (opcion != 7);
}

public static int mostrarMenu() {

    int opcion = Integer.parseInt(
            JOptionPane.showInputDialog(
                    opcion = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    null,
                                    "1. Rellenar la matriz con números\n"
                                            + "2. Calcular la suma de una fila\n"
                                            + "3. Calcular la suma de una columna\n"
                                            + "4. Calcular la suma de la diagonal principal\n"
                                            + "5. Calcular la suma de la diagonal inversa\n"
                                            + "6. Calcular la media de todos los números\n"
                                            + "7. Salir del programa\n\n"
                                            + "Escribe el número de la opción que quieres realizar:",
                                    "MENÚ PRINCIPAL",
                                    JOptionPane.QUESTION_MESSAGE
                            )
                    )
            )
    );

    return opcion;
}

public static void rellenarMatriz(int[][] matriz) {

    for (int fila = 0; fila < 4; fila++) {

        for (int columna = 0; columna < 4; columna++) {

            matriz[fila][columna] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Introduce el valor de la fila " + (fila + 1)
                                    + " y columna " + (columna + 1) + ":"
                    )
            );
        }
    }

    JOptionPane.showMessageDialog(null, "Matriz rellenada correctamente");
}

public static void sumarFila(int[][] matriz) {

    int fila = Integer.parseInt(
            JOptionPane.showInputDialog("Introduce el número de fila (1 a 4):")
    );

    if (fila < 1 || fila > 4) {
        JOptionPane.showMessageDialog(null, "Fila incorrecta");
        return;
    }

    int suma = 0;

    for (int columna = 0; columna < 4; columna++) {
        suma += matriz[fila - 1][columna];
    }

    JOptionPane.showMessageDialog(null,
            "La suma de la fila " + fila + " es: " + suma
    );
}

public static void sumarColumna(int[][] matriz) {

    int columna = Integer.parseInt(
            JOptionPane.showInputDialog("Introduce el número de columna (1 a 4):")
    );

    if (columna < 1 || columna > 4) {
        JOptionPane.showMessageDialog(null, "Columna incorrecta");
        return;
    }

    int suma = 0;

    for (int fila = 0; fila < 4; fila++) {
        suma += matriz[fila][columna - 1];
    }

    JOptionPane.showMessageDialog(null,
            "La suma de la columna " + columna + " es: " + suma
    );
}

public static void sumarDiagonalPrincipal(int[][] matriz) {

    int suma = 0;

    for (int i = 0; i < 4; i++) {
        suma += matriz[i][i];
    }

    JOptionPane.showMessageDialog(null,
            "La suma de la diagonal principal es: " + suma
    );
}

public static void sumarDiagonalInversa(int[][] matriz) {

    int suma = 0;

    for (int i = 0; i < 4; i++) {
        suma += matriz[i][3 - i];
    }

    JOptionPane.showMessageDialog(null,
            "La suma de la diagonal inversa es: " + suma
    );
}

public static void calcularMedia(int[][] matriz) {

    int sumaTotal = 0;
    double media;

    for (int fila = 0; fila < 4; fila++) {

        for (int columna = 0; columna < 4; columna++) {
            sumaTotal += matriz[fila][columna];
        }
    }

    media = (double) sumaTotal / 16;

    JOptionPane.showMessageDialog(null,
            "La media de todos los valores es: " + media
    );
}
