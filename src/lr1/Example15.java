package lr1;

import java.util.Scanner;

// Задание 10: сумма и разность двух введённых чисел
public class Example15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        double a = in.nextDouble();

        System.out.print("Введите второе число: ");
        double b = in.nextDouble();

        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        in.close();
    }
}
