package lr2;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        int num = in.nextInt();

        if (num >= 5 && num <= 10) {
            System.out.println("Число " + num + " попадает в диапазон от 5 до 10 включительно.");
        } else {
            System.out.println("Число " + num + " не попадает в диапазон от 5 до 10.");
        }
        in.close();
    }
}
