package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise5  {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите количество чисел.");
        out.flush();
        int number = in.nextInt();

        int anotherNumber = 0;
        int result = 0;
        while (number > 0) {
            if (anotherNumber % 5 == 2 || anotherNumber % 3 == 1) {
                if (number != 1) {
                    out.printf(anotherNumber + " + ");
                }
                else {
                    out.print(anotherNumber);
                }
                result += anotherNumber;
                number--;
            }
            anotherNumber++;
        }
        out.printf(" = " + result);
        out.println();
        out.println("Введите другое количество чисел.");
        out.flush();
        number = in.nextInt();

        anotherNumber = 0;
        result = 0;
        do {
            if (anotherNumber % 5 == 2 || anotherNumber % 3 == 1) {
                if (number != 1) {
                    out.printf(anotherNumber + " + ");
                }
                else {
                    out.print(anotherNumber);
                }
                result += anotherNumber;
                number--;
            }
            anotherNumber++;
        }
        while (number > 0);
        out.printf(" = " + result);

        out.flush();
        in.close();
    }
}