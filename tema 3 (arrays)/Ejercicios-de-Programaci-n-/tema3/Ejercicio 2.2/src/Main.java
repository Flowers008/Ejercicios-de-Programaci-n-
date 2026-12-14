import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

class main {

        static final String[] asignaturasValidas =
                {"PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};

        static final Pattern PATRON_NOMBRE = Pattern.compile("^[A-ZÁÉÍÓÚÑ][A-Za-zÁÉÍÓÚáéíóúñÑ0-9]{2,19}$");
        static final Pattern PATRON_NOTA = Pattern.compile("^(10|[0-9])$");

        static ArrayList<String> nombres = new ArrayList<>();
        static ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
        static ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

        static boolean esAsignaturaValida(String a) {
            for (String v : asignaturasValidas) {
                if (v.equals(a)) return true;
            }
            return false;
        }

        static void mostrarTodo() {
            if (nombres.isEmpty()) {
                System.out.println("No hay alumnos registrados.");
                return;
            }
            for (int i = 0; i < nombres.size(); i++) {
                System.out.println("\n" + nombres.get(i));
                for (int j = 0; j < asignaturas.get(i).size(); j++) {
                    System.out.println("  " + asignaturas.get(i).get(j) + " -> " + notas.get(i).get(j));
                }
                System.out.println("  Media: " + media(i));
            }
        }

        static double media(int i) {
            ArrayList<Integer> n = notas.get(i);
            if (n.isEmpty()) return 0;
            int suma = 0;
            for (int x : n) suma += x;
            return Math.round((double) suma / n.size() * 100.0) / 100.0;
        }

        static void anadirAlumno(Scanner sc) {
            System.out.print("Nombre del alumno: ");
            String nombre = sc.nextLine().trim();
            if (!PATRON_NOMBRE.matcher(nombre).matches()) {
                System.out.println("Nombre no válido (empieza en mayúscula, 3-20 caracteres alfanuméricos).");
                return;
            }

            ArrayList<String> listaAsig = new ArrayList<>();
            ArrayList<Integer> listaNotas = new ArrayList<>();

            System.out.println("Asignaturas válidas: " + String.join(", ", asignaturasValidas));
            while (true) {
                System.out.print("Asignatura (vacío para terminar): ");
                String asig = sc.nextLine().trim().toUpperCase();
                if (asig.isEmpty()) break;

                if (!esAsignaturaValida(asig)) {
                    System.out.println("Asignatura no existente.");
                    continue;
                }
                if (listaAsig.contains(asig)) {
                    System.out.println("Asignatura ya añadida.");
                    continue;
                }

                System.out.print("Nota (0-10): ");
                String txt = sc.nextLine().trim();
                try {
                    if (!PATRON_NOTA.matcher(txt).matches()) {
                        throw new IllegalArgumentException("Formato de nota incorrecto: " + txt);
                    }
                    int nota = Integer.parseInt(txt);
                    listaAsig.add(asig);
                    listaNotas.add(nota);
                } catch (NumberFormatException e) {
                    System.out.println("No es un número: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            nombres.add(nombre);
            asignaturas.add(listaAsig);
            notas.add(listaNotas);
            System.out.println("Alumno añadido.");
        }

        static void consultarNota(Scanner sc) {
            try {
                System.out.print("Índice de alumno (i): ");
                int i = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Índice de asignatura (j): ");
                int j = Integer.parseInt(sc.nextLine().trim());

                System.out.println(nombres.get(i) + " - "
                        + asignaturas.get(i).get(j) + " = "
                        + notas.get(i).get(j));
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número entero.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Índice fuera de rango: " + e.getMessage());
            } finally {
                System.out.println("(consulta finalizada)");
            }
        }

        static void buscarPorRegex(Scanner sc) {
            System.out.print("Patrón regex para buscar alumno (ej. ^Alumno(Uno|Dos)$): ");
            String patron = sc.nextLine();
            try {
                Pattern p = Pattern.compile(patron, Pattern.CASE_INSENSITIVE);
                boolean hay = false;
                for (int i = 0; i < nombres.size(); i++) {
                    if (p.matcher(nombres.get(i)).find()) {
                        System.out.println("Encontrado [" + i + "]: " + nombres.get(i));
                        hay = true;
                    }
                }
                if (!hay) System.out.println("Sin coincidencias.");
            } catch (java.util.regex.PatternSyntaxException e) {
                System.out.println("Regex inválida: " + e.getDescription());
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int opcion = -1;

            do {
                System.out.println("\n--- MENÚ ---");
                System.out.println("1. Mostrar todo");
                System.out.println("2. Añadir alumno");
                System.out.println("3. Consultar nota (i, j)");
                System.out.println("4. Buscar alumno con regex");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                try {
                    opcion = Integer.parseInt(sc.nextLine().trim());
                    switch (opcion) {
                        case 1 -> mostrarTodo();
                        case 2 -> anadirAlumno(sc);
                        case 3 -> consultarNota(sc);
                        case 4 -> buscarPorRegex(sc);
                        case 0 -> System.out.println("Adiós.");
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un número.");
                }
            } while (opcion != 0);

            sc.close();
        }
    }

