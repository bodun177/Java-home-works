import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        List<Film> films = Arrays.asList(
                new Film("Interstellar", 2014),
                new Film("The Matrix", 1999),
                new Film("Oppenheimer", 2023),
                new Film("Avatar", 2009)
        );


        FilmYearExtractor extractor = film -> film.getYear();

        List<Integer> years = FilmUtils.extractYears(films, extractor);
        System.out.println("Роки виходу фільмів: " + years);


        int yearLimit = 2010;

        Predicate<Film> afterYear = f -> f.getYear() > yearLimit;

        List<Film> filtered = FilmFilter.filter(films, afterYear);
        System.out.println("Фільми після " + yearLimit + ": " + filtered);
    }
}
