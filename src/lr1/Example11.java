package lr1;

import java.time.Year;
import java.util.Scanner;

// Задание 6: ввод имени и года рождения -> вывод имени и возраста
public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = in.nextLine();

        System.out.print("Введите год рождения: ");
        int birthYear = in.nextInt();

        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;

        System.out.printf("Пользователь %s, возраст: %d лет%n", name, age);
        in.close();
    }
}
