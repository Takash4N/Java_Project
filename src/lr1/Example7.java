package lr1;

import java.util.Scanner;

// Задание 2: ввод имени и возраста -> вывод сообщения об имени и возрасте
public class Example7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = in.nextLine();

        System.out.print("Введите возраст: ");
        int age = in.nextInt();

        System.out.printf("Имя пользователя: %s, возраст: %d лет%n", name, age);
        in.close();
    }
}
