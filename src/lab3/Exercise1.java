package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise1 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите число от 1 до 7: ");
        out.flush();
        int number = in.nextInt();
        switch (number) {
            case 1:
                out.println("Это понедельник.");
                break;
            case 2:
                out.println("Это вторник.");
                break;
            case 3:
                out.println("Это среда.");
                break;
            case 4:
                out.println("Это четверг.");
                break;
            case 5:
                out.println("Это пятница.");
                break;
            case 6:
                out.println("Это суббота.");
                break;
            case 7:
                out.println("Это воскресенье.");
                break;
            default:
                out.println("Всего 7 дней недели.");
        }
        out.flush();
        in.close();
    }
}
