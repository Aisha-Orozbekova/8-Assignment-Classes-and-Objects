import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        // 1. Правильные даты
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);   // 2024 — високосный
        System.out.print("d1: "); d1.printDate();
        System.out.print("d2: "); d2.printDate();

        // 2. Неправильные даты
        tryCreate(29, 2, 2023);   // 2023 не високосный
        tryCreate(31, 4, 2023);   // в апреле 30 дней
        tryCreate(10, 13, 2023);  // 13-го месяца нет

        // 3. Обновление даты
        d1.updateDate(15, 8, 2023);
        System.out.print("d1 after update: "); d1.printDate();
        try {
            d1.updateDate(32, 1, 2023);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4. День недели
        System.out.println(d1 + " is " + d1.getDayOfWeek());
        System.out.println(d2 + " is " + d2.getDayOfWeek());

        // 5. Разница в днях
        Date a = new Date(1, 1, 2024);
        Date b = new Date(1, 1, 2025);
        System.out.println("Days between " + a + " and " + b + ": "
                           + a.calculateDifference(b));

        // 6. Сортировка
        ArrayList<Date> list = new ArrayList<>();
        list.add(new Date(5, 3, 2022));
        list.add(new Date(20, 12, 2021));
        list.add(new Date(5, 1, 2022));
        list.add(new Date(1, 3, 2022));
        Collections.sort(list);
        System.out.println("Sorted dates:");
        for (Date d : list) {
            System.out.println("  " + d);
        }

        // 7. Ввод с клавиатуры с обработкой ошибок
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day month year: ");
        try {
            int d = sc.nextInt(), m = sc.nextInt(), y = sc.nextInt();
            Date user = new Date(d, m, y);
            System.out.println("You entered: " + user + " (" + user.getDayOfWeek() + ")");
        } catch (InputMismatchException e) {
            System.out.println("Error: please enter numbers only");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void tryCreate(int d, int m, int y) {
        try {
            Date date = new Date(d, m, y);
            System.out.println("Created: " + date);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
