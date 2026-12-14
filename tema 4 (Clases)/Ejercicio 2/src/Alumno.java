public class Alumno {

        private String codigo;
        private String nombre;
        private String domicilio;
        private String telefono;

        public Alumno(String codigo, String nombre, String domicilio, String telefono) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.domicilio = domicilio;
            this.telefono = telefono;
        }

        public String getCodigo() {
            return codigo;
        }

        public void mostrarDatos() {
            System.out.println("\n--- Ficha del Alumno ---");
            System.out.println("Código:    " + codigo);
            System.out.println("Nombre:    " + nombre);
            System.out.println("Domicilio: " + domicilio);
            System.out.println("Teléfono:  " + telefono);
        }
    }
