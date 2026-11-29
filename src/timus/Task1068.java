package timus;

import java.io.PrintWriter;
import java.util.Scanner;

public class Task1068 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int a = in.nextInt();
        int result = 0;
        if (a >= 1) {
            while (a >= 1) {
                result+=a;
                a--;
            }
        }
        else {
            while (a <= 1) {
                result+=a;
                a++;
            }
        }
        out.println(result);
        out.flush();
        in.close();
    }
}
