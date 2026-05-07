import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Film flm1 = new Film("Iron Man", 2008, "Marvel", "Kevin Feige");
        Film flm2 = new Film("Avatar", 2009, "20th Century Fox", "James Cameron");
        Film flm3 = new Film(); // default constructor
        Film flm4 = new Film(); // default constructor


        ArrayList<Film> flms = new ArrayList<>();
        flms.add(flm1);
        flms.add(flm2);
        flms.add(flm3);
        flms.add(flm4);

        ArrayList<Integer> nums;

        System.out.println("ARRAYLIST:");
        for (Film f : flms) {
            System.out.println(f);
        }

        flms.remove(flm3);
        flms.add(new Film("Inception", 2010, "Warner Bros", "Christopher Nolan"));
        flms.get(0).setTitle("Iron Man 1"); // зміна параметра
        flms.size();


        System.out.println("\nMODIFIED ARRAYLIST:");
        for (Film f : flms) {
            System.out.println(f);
        }


        EnumMap<FilmKey, Film> filmMap = new EnumMap<>(FilmKey.class);
        filmMap.put(FilmKey.FIRST, flm1);
        filmMap.put(FilmKey.SECOND, flm2);
        filmMap.put(FilmKey.THIRD, flm3);
        filmMap.put(FilmKey.FOURTH, flm4);

        System.out.println("\nENUMMAP:");
        for (Map.Entry<FilmKey, Film> entry : filmMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        filmMap.put(FilmKey.FIRST, new Film("Dune", 2021, "Legendary", "Denis Villeneuve"));
        filmMap.remove(FilmKey.SECOND);
        filmMap.get(FilmKey.THIRD).setYear(2022);

        System.out.println("\nMODIFIED ENUMMAP:");
        for (Film f : filmMap.values()) {
            System.out.println(f);
        }


        Film[] filmArray = {flm1, flm2, flm3, flm4};
        System.out.println("\nARRAY OF FILMS:");
        for (Film f : filmArray) {
            System.out.println(f);
        }
    }
}
