package lab3;

import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class Exercise10 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        Random random = new Random();

        out.println("Введите размер массива.");
        out.flush();
        int size = in.nextInt();
        int[] ints = new int[size];
        for (int i = 0; i < size; i++) {
            ints[i] = random.nextInt(200);
        }

        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (ints[i] < ints[j]) {
                    int temp = ints[i];
                    ints[i] = ints[j];
                    ints[j] = temp;
                }
            }
        }
        out.print("Отсортированный массив: ");
        for (int i = 0; i < size; i++) {
            out.print(ints[i] + " ");
        }
        out.flush();
        in.close();
    }
}
