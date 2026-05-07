import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;

public class FilmFilter {

    public static List<Film> filter(List<Film> list, Predicate<Film> predicate) {
        List<Film> result = new ArrayList<>();
        for (Film f : list) {
            if (predicate.test(f)) {
                result.add(f);
            }
        }
        return result;
    }
}
