import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //part1
        Scanner input = new Scanner(System.in);
        String phrase;

        System.out.println("Write some text: ");
        try {
            phrase = input.nextLine();

            if (phrase.trim().isEmpty()) {
                throw new Exception("cant be empty");
            }
        } catch (Exception e) {
            System.out.println("some thing went wrong: " + e.getMessage());
        } finally {
            System.out.println("End of try catch block");
        }


        //part2

        Methods m = new Methods();

        int[][] tests = {
                {-5, -3},
                {0, 7},
                {8, 0},
                {0, 0},
                {5, 4}
        };

        for (int[] t : tests) {
            int a = t[0];
            int b = t[1];
            System.out.println("\nТест: a = " + a + ", b = " + b);

            try {
                m.sum(a, b);
                m.sub(a, b);
                m.mul(a, b);
                m.div(a, b);
            } catch (Exception | MyException e) {
                System.out.println("Sum exception: " + e);
            }

            try {

            } catch (Exception e) {
                System.out.println("Sub exception: " + e);
            }

            try {

            } catch (Exception e) {
                System.out.println("Mul exception: " + e);
            }

            try {

            } catch (Exception e) {
                System.out.println("Div exception: " + e);
            }


        }
    }
}