import java.util.InputMismatchException;
import java.util.Scanner;

void main() {

            Scanner sc = new Scanner(System.in);

            int numeroAlumnos = 0;
            int numeroAsignaturas = 0;
            boolean datosCorrectos = false;

            // Pedimos el número de alumnos con control de errores
            do {
                try {
                    System.out.print("Introduce el número de alumnos: ");
                    numeroAlumnos = sc.nextInt();

                    if (numeroAlumnos <= 0) {
                        throw new IllegalArgumentException("El número de alumnos debe ser mayor que 0.");
                    }

                    datosCorrectos = true;

                } catch (InputMismatchException e) {
                    System.out.println("Error: debes introducir un número entero.");
                    sc.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } while (!datosCorrectos);

            datosCorrectos = false;

            // Pedir el número de asignaturas
            do {
                try {
                    System.out.print("Introduce el número de asignaturas: ");
                    numeroAsignaturas = sc.nextInt();

                    if (numeroAsignaturas <= 0) {
                        throw new IllegalArgumentException("El número de asignaturas debe ser mayor que 0.");
                    }

                    datosCorrectos = true;

                } catch (InputMismatchException e) {
                    System.out.println("Error: debes introducir un número entero.");
                    sc.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } while (!datosCorrectos);

            // Creamos la matriz de notas
            double[][] notas = new double[numeroAlumnos][numeroAsignaturas];

            // Pedimos las notas
            for (int alumno = 0; alumno < numeroAlumnos; alumno++) {

                System.out.println("\nNotas del alumno " + (alumno + 1));

                for (int asignatura = 0; asignatura < numeroAsignaturas; asignatura++) {

                    boolean notaValida = false;

                    do {
                        try {
                            System.out.print("Introduce la nota de la asignatura " + (asignatura + 1) + ": ");
                            double nota = sc.nextDouble();

                            if (nota < 0 || nota > 10) {
                                throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
                            }

                            notas[alumno][asignatura] = nota;
                            notaValida = true;

                        } catch (InputMismatchException e) {
                            System.out.println("Error: debes introducir un número.");
                            sc.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }

                    } while (!notaValida);
                }
            }

            // Calculamos la media de cada alumno
            System.out.println("\nMedia de cada alumno:");

            for (int alumno = 0; alumno < numeroAlumnos; alumno++) {

                double suma = 0;

                for (int asignatura = 0; asignatura < numeroAsignaturas; asignatura++) {
                    suma += notas[alumno][asignatura];
                }

                double media = suma / numeroAsignaturas;

                System.out.println("Alumno " + (alumno + 1) + ": " + media);
            }

            // Calculamos la media de cada asignatura
            System.out.println("\nMedia de cada asignatura:");

            for (int asignatura = 0; asignatura < numeroAsignaturas; asignatura++) {

                double suma = 0;

                for (int alumno = 0; alumno < numeroAlumnos; alumno++) {
                    suma += notas[alumno][asignatura];
                }

                double media = suma / numeroAlumnos;

                System.out.println("Asignatura " + (asignatura + 1) + ": " + media);
            }

            // Calculamos la nota más alta y la más baja
            double notaMasAlta = notas[0][0];
            double notaMasBaja = notas[0][0];

            for (int alumno = 0; alumno < numeroAlumnos; alumno++) {

                for (int asignatura = 0; asignatura < numeroAsignaturas; asignatura++) {

                    double notaActual = notas[alumno][asignatura];

                    if (notaActual > notaMasAlta) {
                        notaMasAlta = notaActual;
                    }

                    if (notaActual < notaMasBaja) {
                        notaMasBaja = notaActual;
                    }
                }
            }

            System.out.println("\nNota más alta de toda la clase: " + notaMasAlta);
            System.out.println("Nota más baja de toda la clase: " + notaMasBaja);

            sc.close();
        }
