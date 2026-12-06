package lab3;

import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Random;

public class Exercise9 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        Random random = new Random();

        out.println("Введите размер массива.");
        out.flush();
        int size = in.nextInt();
        int[] ints = new int[size];
        int min = 200;

        for (int i = 0; i < size; i++) {
            int a = random.nextInt(200);
            ints[i] = a;
            out.print(a + " ");
            if (a < min) {
                min = a;
            }
        }
        out.println();
        out.print("Наименьшее число - " + min + " под ");
        int index = 0;
        for (int i : ints) {
            if (i == min) {
                out.print(index + " ");
            }
            index++;
        }
        out.print("индексом/индексами.");
        out.flush();
        in.close();
    }
}
