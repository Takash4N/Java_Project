package lr1;

import java.util.Scanner;

// Задание 9: последовательность (n-1), n, (n+1) и квадрат суммы первых трёх чисел
public class Example14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        long n = in.nextLong();

        long prev = n - 1;
        long next = n + 1;
        long sum = prev + n + next;
        long fourth = sum * sum;

        System.out.printf("Последовательность: %d, %d, %d, %d%n", prev, n, next, fourth);
        in.close();
    }
}
