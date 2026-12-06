package lab3;

import java.io.PrintWriter;

public class Exercise8 {
    static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out);

        int size = 10;
        char letter = 'A';
        char[] array = new char[size];
        for (int i = 0; i < size; i++) {
            if (letter == 'A' || letter == 'E' || letter == 'I') {
                letter++;
                array[i] = letter;
            }
            else {
                array[i] = letter;
            }
            letter++;
        }
        for (int i = 0; i < size; i++) {
            out.print(array[i] + " ");
        }
        out.flush();
    }
}
