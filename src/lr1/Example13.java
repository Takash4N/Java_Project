package lr1;

import java.util.Scanner;

// Задание 8: вычисление суммы двух чисел с помощью оператора +
public class Example13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        double a = in.nextDouble();

        System.out.print("Введите второе число: ");
        double b = in.nextDouble();

        double sum = a + b;
        System.out.println("Сумма чисел: " + sum);
        in.close();
    }
}
