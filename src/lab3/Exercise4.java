package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise4 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите количество чисел.");
        out.flush();
        int number1 = in.nextInt();
        int number2 = in.nextInt();

        int big = 0;
        int small=  0;

        if (number1 == number2) {
            out.println(number1);
        }
        else if (number1 > number2) {
            big = number1;
            small = number2;
        }
        else {
            big = number2;
            small = number1;
        }
        out.println("Вывод первым способом.");
        for (int i = small; i <= big; i++) {
            out.printf(i + " ");
        }
        out.println();
        out.println("Вывод вторым способом.");
        while (small <= big) {
            out.printf(small + " ");
            small++;
        }
        out.flush();
        in.close();
    }
}
