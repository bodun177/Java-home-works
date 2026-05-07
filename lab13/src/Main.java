import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<String> languages = Arrays.asList(
                "Java", "Python", "JavaScript",
                "C#", "Rubyj", "Swift", "Kotlin"
        );



        List<String> newLanguagesInUpperCase = languages.stream()
                .map(String::toUpperCase)
                .toList();


        for (String s : newLanguagesInUpperCase) {
            System.out.println(s);
    }
}}
