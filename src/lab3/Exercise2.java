package lab3;

import java.io.PrintWriter;
import java.util.Scanner;

public class Exercise2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        out.println("Введите названия дня недели.");
        out.flush();
        String day = in.nextLine();
        switch (day) {
            case "Понедельник":
                out.println("Это первый день недели.");
                break;
            case "Вторник":
                out.println("Это второй день недели.");
                break;
            case "Среда":
                out.println("Это третий день недели.");
                break;
            case "Четверг":
                out.println("Это четвертый день недели.");
                break;
            case "Пятница":
                out.println("Это пятый день недели.");
                break;
            case "Суббота":
                out.println("Это шестой день недели.");
                break;
            case "Воскресенье":
                out.println("Это седьмой день недели.");
                break;
            default:
                out.println("Такого дня недели не существует.");
        }
        out.flush();
        in.close();
    }
}
