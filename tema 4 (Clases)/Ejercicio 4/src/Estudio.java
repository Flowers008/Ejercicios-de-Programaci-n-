import java.time.LocalDate;
import java.util.List;

public class Estudio {
    private String nombre;
    private String ciudad;
    private String direccion;
    private String direccionWeb;
    private LocalDate fechaFundacion;
    private String pais;
    private List<String> telefonos;

    public Estudio(String nombre, String ciudad, String direccion, String direccionWeb,
                   LocalDate fechaFundacion, String pais, List<String> telefonos) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.direccionWeb = direccionWeb;
        this.fechaFundacion = fechaFundacion;
        this.pais = pais;
        this.telefonos = telefonos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getDireccionWeb() {
        return direccionWeb;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public String getPais() {
        return pais;
    }

    public List<String> getTelefonos() {
        return telefonos;
    }

    @Override
    public String toString() {
        return nombre + " (" + ciudad + ", " + pais + ")";
    }
}
