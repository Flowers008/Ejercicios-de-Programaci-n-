import java.util.ArrayList;

public class Agenda {

        private ArrayList<Alumno> listaAlumnos;

        public Agenda() {
            this.listaAlumnos = new ArrayList<>();
        }


        public void agregarAlumno(Alumno alumno) {
            listaAlumnos.add(alumno);
        }

        public Alumno buscarPorCodigo(String codigoBuscado) {
            for (Alumno a : listaAlumnos) {
                if (a.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                    return a;
                }
            }
            return null;
        }
    }
