import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        List<Film> films = new ArrayList<>();
        films.add(new Fantacy(1, "The Witcher", 2019, "Netflix", "Lauren Schmidt", Genre.FANTASY, "The Continent"));
        films.add(new Fantacy(2, "Avatar", 2009, "20th Century Fox", "James Cameron", Genre.FANTASY, "Pandora"));
        films.add(new Action(3, "John Wick", 2014, "Summit", "Chad Stahelski", Genre.ACTION, 10));
        films.add(new Action(4, "Die Hard", 1988, "Fox", "John McTiernan", Genre.ACTION, 3));


        Film film = new Film(1, "The Witcher", 2019, "Netflix", "Lauren Schmidt", Genre.ACTION);
        System.out.println("All films:");
        for (Film film : films) {
            System.out.println(film);
        }

        Collections.sort(films);
        System.out.println("\nSorted by year:");
        for (Film film : films) {
            System.out.println(film);
        }

        System.out.println("\nGenres:");
        for (Genre genre : Genre.values()) {
            System.out.println(genre);

        }
    }
}
