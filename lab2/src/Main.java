import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Введіть число: ");
            Scanner input = new Scanner(System.in);
            int num = input.nextInt();
            System.out.println((num % 2 == 0) ? "Число парне" : "Число непарне");
        } catch (Exception e) {
            System.out.println("Вводіть тільки числа");
        }
    }
}
