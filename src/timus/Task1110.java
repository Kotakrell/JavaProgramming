package timus;

import java.io.PrintWriter;
import java.util.Scanner;

public class Task1110 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int n = in.nextInt();
        int m = in.nextInt();
        int y = in.nextInt();
        int working = -1;
        for (int i = 0; i < m; i++) {
            int result = i;
            for (int j = 1; j < n; j++) {
                result = (result * i) % m;
            }
            if (result == y) {
                out.print(i + " ");
                working = 0;
            }
        }
        if (working == -1) {
            out.print(working);
        }
        out.flush();
        in.close();
    }
}
