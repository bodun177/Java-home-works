import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //part 1
        System.out.println("Enter some text:");
        String text = sc.nextLine();

        System.out.println("Enter number of k:");
        int k = sc.nextInt();
        sc.nextLine();


        System.out.println("Enter sumbol for change:");
        char replaceChar = sc.nextLine().charAt(0);

        String[] words = text.split(" ");
        StringBuilder result = new StringBuilder();

        for (String w : words) {
            if (w.length() >= k) {
                String newWord = w.substring(0, k - 1) + replaceChar + w.substring(k);
                result.append(newWord).append(" ");
            } else {
                result.append(w).append(" ");
            }
        }

        System.out.println("Result: " + result.toString().trim());

        //part 2
        System.out.println("\nEnter line for check GUID:");
        String guid = sc.nextLine();

        String regex = "^\\{?[0-9a-fA-F]{8}(-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}\\}?$";
        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(guid);

        if (m.matches()) {
            System.out.println("Line is correct GUID.");
        } else {
            System.out.println("Line isnt correct GUID.");
        }
    }
}
