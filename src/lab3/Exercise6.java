package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise6 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите размер массива.");
        out.flush();
        int size = in.nextInt();
        int[] numbers = new int[size];
        int i = 0;
        int number = 0;

        if (size <= 0) {
            out.println("Размер массива должен быть больше 0.");
        }
        else {
            while (i < size) {
                if (number % 5 == 2) {
                    numbers[i] = number;
                    i++;
                }
                number++;
            }
        }
        out.flush();
        in.close();
    }
}
