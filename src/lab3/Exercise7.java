package lab3;

import java.io.PrintWriter;

public class Exercise7 {
    static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out);

        int size = 10;
        char letter = 'a';
        char[] array = new char[size];
        for (int i = 0; i < size; i++) {
            array[i] = letter;
            letter++;
            letter++;
        }
        for (int i = 0; i < size; i++) {
            out.print(array[i] + " ");
        }
        out.println();
        for (int i = size - 1; i >= 0; i--) {
            out.print(array[i] + " ");
        }
        out.flush();
    }
}
