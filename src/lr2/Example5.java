package lr2;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        long num = in.nextLong();

        long thousandsDigit = (Math.abs(num) / 1000) % 10;
        System.out.println("Количество тысяч (четвертая цифра справа): " + thousandsDigit);
        in.close();
    }
}
