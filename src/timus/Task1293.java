package timus;

import java.io.PrintWriter;
import java.util.Scanner;

public class Task1293 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int result = (b*c)*2*a;

        out.println(result);
        out.flush();
        in.close();
    }
}
