package timus.task_1409;

import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int harry = in.nextInt();
        int larry = in.nextInt();

        int notShotByHarry = larry - 1;
        int notShotByLarry = harry - 1;

        out.println(notShotByHarry + " " + notShotByLarry);
        out.flush();
        in.close();
    }
}
