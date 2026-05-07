

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Введіть дату у форматі yyyy-MM-dd:");
//
//        String input = scanner.nextLine();
//
//        try {
//            LocalDate date = LocalDate.parse(input);
//
//            int year = date.getYear();
//            int month = date.getMonthValue();
//            int day = date.getDayOfMonth();
//            DayOfWeek dayOfWeek = date.getDayOfWeek();
//
//            System.out.println("Введена дата коректна");
//            System.out.println("Рік: " + year);
//            System.out.println("Місяць: " + month);
//            System.out.println("День місяця: " + day);
//            System.out.println("День тижня: " + dayOfWeek);
//
//            LocalDate futureDate = date.plusDays(7);
//            LocalDate pastDate = date.minusMonths(3);
//
//            System.out.println("Дата через 7 днів: " + futureDate);
//            System.out.println("Дата 3 місяці тому: " + pastDate);
//
//            LocalDate now = LocalDate.now();
//            System.out.println("Введена дата раніше сьогоднішньої: " +
//                    date.isBefore(now));
//            System.out.println("Введена дата пізніше сьогоднішньої: " +
//                    date.isAfter(now));
//
//            DateTimeFormatter formatter =
//                    DateTimeFormatter.ofPattern("dd/MM/yyyy");
//            String formattedDate = date.format(formatter);
//            System.out.println("Форматована дата: " + formattedDate);
//
//        } catch (DateTimeParseException e) {
//            System.out.println("Помилка! Введено некоректну дату.");
//        }
//
//        scanner.close();
//
        LocalDate nowDate = LocalDate.now();
        LocalDate NewYearDay = LocalDate.parse("2026-01-01");
        Period period = Period.between(nowDate, NewYearDay);

        System.out.println(period);
    }
}
