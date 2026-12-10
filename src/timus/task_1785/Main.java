package timus.task_1785;

import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int n = in.nextInt();
        String word;

        if (n <= 4) {
            word = "few";
        } else if (n <= 9) {
            word = "several";
        } else if (n <= 19) {
            word = "pack";
        } else if (n <= 49) {
            word = "lots";
        } else if (n <= 99) {
            word = "horde";
        } else if (n <= 249) {
            word = "throng";
        } else if (n <= 499) {
            word = "swarm";
        } else if (n <= 999) {
            word = "zounds";
        } else {
            word = "legion";
        }

        out.println(word);
        out.flush();
        in.close();
    }
}
