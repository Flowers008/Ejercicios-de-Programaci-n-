import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Period;

public class Persona {

        private String nombre;
        private int dNacimiento;
        private int mNacimiento;
        private int aNacimiento;
        private String direccion;
        private String codigoPostal;
        private String ciudad;

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

        public Persona(String nombre, int dNacimiento, int mNacimiento, int aNacimiento,
                       String direccion, String codigoPostal, String ciudad) {
            setNombre(nombre);
            setFechaNacimiento(dNacimiento, mNacimiento, aNacimiento);
            setDireccion(direccion);
            setCodigoPostal(codigoPostal);
            setCiudad(ciudad);
        }

    public void setFechaNacimiento(int dia, int mes, int anio) {
        int anioActual = LocalDate.now().getYear();
        if (anio < 1900 || anio > anioActual) {
            throw new IllegalArgumentException("El año de nacimiento debe estar entre 1900 y " + anioActual + ".");
        }
        try {

            LocalDate fecha = LocalDate.of(anio, mes, dia);
            if (fecha.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura.");
            }
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Fecha de nacimiento no válida: " + dia + "/" + mes + "/" + anio);
        }
        this.dNacimiento = dia;
        this.mNacimiento = mes;
        this.aNacimiento = anio;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }
        this.direccion = direccion.trim();
    }

    public void setCodigoPostal(String codigoPostal) {
        if (codigoPostal == null || !codigoPostal.trim().matches("[0-9]{5}")) {
            throw new IllegalArgumentException("El código postal debe tener exactamente 5 dígitos numéricos.");
        }
        this.codigoPostal = codigoPostal.trim();
    }

    public void setCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía.");
        }
        this.ciudad = ciudad.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public LocalDate getFechaNacimiento() {
        return LocalDate.of(aNacimiento, mNacimiento, dNacimiento);
    }

    public int getEdad() {
        return Period.between(getFechaNacimiento(), LocalDate.now()).getYears();
    }

    public boolean esMayorDeEdad() {
        return getEdad() >= 18;
    }
}
