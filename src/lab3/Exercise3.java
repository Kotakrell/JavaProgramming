package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise3 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите количество чисел.");
        out.flush();
        int number = in.nextInt();

        int a = 1;
        int b = 1;
        if (number == 1) {
            out.printf(a + " ");
        }
        else if (number == 2) {
            out.printf(a + " ");
            out.printf(b + " ");
        }
        else if (number > 2)
        {
            out.println("Вывод первым способом.");
            out.printf(a + " ");
            out.printf(b + " ");
            for (int i = number - 2; i > 0; i--) {
                int c = a + b;
                out.printf(c + " ");
                a = b;
                b = c;
            }
            out.println();
            out.println("Вывод вторым способом.");
            a = 1;
            b = 1;
            out.printf(a + " ");
            out.printf(b + " ");
            number-=2;
            while (number > 0) {
                int c = a + b;
                out.printf(c + " ");
                a = b;
                b = c;
                number--;
            }
        }
        out.flush();
        in.close();
    }
}
