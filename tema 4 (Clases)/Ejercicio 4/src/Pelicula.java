import java.util.List;

public class Pelicula {
    private String titulo;
    private int anio;
    private int duracionMinutos;
    private String tipo;
    private List<Estudio> estudios; // Relación: 1 o más estudios

    public Pelicula(String titulo, int anio, int duracionMinutos, String tipo, List<Estudio> estudios) {
        if (estudios == null || estudios.isEmpty()) {
            throw new IllegalArgumentException("Una película debe ser producida en al menos un estudio.");
        }
        this.titulo = titulo;
        this.anio = anio;
        this.duracionMinutos = duracionMinutos;
        this.tipo = tipo;
        this.estudios = estudios;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnio() {
        return anio;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getTipo() {
        return tipo;
    }

    public List<Estudio> getEstudios() {
        return estudios;
    }

    @Override
    public String toString() {
        return titulo + " (" + anio + ") - " + duracionMinutos + " min [" + tipo + "]";
    }
}
