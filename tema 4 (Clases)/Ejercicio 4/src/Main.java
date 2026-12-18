import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Creamos los estudios de ejemplo
        Estudio warner = new Estudio(
                "Warner Bros. Pictures",
                "Burbank",
                "4000 Warner Blvd",
                "https://www.warnerbros.com",
                LocalDate.of(1923, 4, 4),
                "Estados Unidos",
                List.of("+1-818-954-6000", "+1-818-954-6001")
        );

        Estudio universal = new Estudio(
                "Universal Pictures",
                "Universal City",
                "100 Universal City Plaza",
                "https://www.universalpictures.com",
                LocalDate.of(1912, 4, 30),
                "Estados Unidos",
                List.of("+1-818-777-1000")
        );

        Estudio elDeseo = new Estudio(
                "El Deseo",
                "Madrid",
                "Calle de Ruiz Perelló, 15",
                "https://www.eldeseo.es",
                LocalDate.of(1985, 1, 1),
                "España",
                List.of("+34-91-724-81-99")
        );

        Estudio ghibli = new Estudio(
                "Studio Ghibli",
                "Koganei",
                "1-4-25 Kajino-cho",
                "https://www.ghibli.jp",
                LocalDate.of(1985, 6, 15),
                "Japón",
                List.of("+81-422-53-1111")
        );

        // 2. Creamos las películas de ejemplo
        List<Pelicula> peliculas = List.of(
                new Pelicula("Horizonte Eterno", 2022, 165, "Ciencia Ficción", List.of(warner, universal)),
                new Pelicula("Sombras de Madrid", 2021, 118, "Drama", List.of(elDeseo)),
                new Pelicula("El Bosque de Cristal", 2020, 124, "Animación", List.of(ghibli)),
                new Pelicula("Código Cero", 2023, 142, "Thriller", List.of(warner, elDeseo)),
                new Pelicula("Marea Alta", 2024, 130, "Acción", List.of(warner))
        );

        // 3. Estudio(s) en los que se ha producido la película más larga
        Pelicula peliculaMasLarga = peliculas.getFirst();
        for (Pelicula p : peliculas) {
            if (p.getDuracionMinutos() > peliculaMasLarga.getDuracionMinutos()) {
                peliculaMasLarga = p;
            }
        }

        List<String> nombresEstudiosMasLarga = new ArrayList<>();
        for (Estudio e : peliculaMasLarga.getEstudios()) {
            nombresEstudiosMasLarga.add(e.getNombre());
        }

        System.out.println("Película más larga: " + peliculaMasLarga);
        System.out.println("Estudio(s) que la produjeron: " + String.join(", ", nombresEstudiosMasLarga));

        // 4. Estudio que más películas ha producido
        Map<String, Integer> contadorEstudios = new HashMap<>();
        for (Pelicula p : peliculas) {
            for (Estudio e : p.getEstudios()) {
                contadorEstudios.put(e.getNombre(), contadorEstudios.getOrDefault(e.getNombre(), 0) + 1);
            }
        }

        int maxPeliculas = Collections.max(contadorEstudios.values());
        List<String> estudiosMasProductivos = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : contadorEstudios.entrySet()) {
            if (entry.getValue() == maxPeliculas) {
                estudiosMasProductivos.add(entry.getKey());
            }
        }

        System.out.println("\nEstudio que más películas ha producido (" + maxPeliculas + " películas): "
                + String.join(", ", estudiosMasProductivos));
    }
}