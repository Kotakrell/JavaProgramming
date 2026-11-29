package timus;

import java.io.PrintWriter;
import java.util.Scanner;

public class Task1409 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int a = in.nextInt();
        int b = in.nextInt();

        int result = a+b-1;
        int a1 = result-a;
        int b1 = result-b;

        out.println(a1);
        out.println();
        out.println(b1);
        out.flush();
        in.close();
    }
}
