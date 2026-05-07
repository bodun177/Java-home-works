import java.util.ArrayList;
import java.util.List;

public class FilmUtils {

    public static List<Integer> extractYears(List<Film> films, FilmYearExtractor extractor) {
        List<Integer> years = new ArrayList<>();

        for (Film f : films) {
            years.add(extractor.getYear(f));
        }

        return years;
    }
}
