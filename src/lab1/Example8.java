package lab1;

import java.util.Scanner;

public class Example8 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текущий день недели: ");
        String week = in.nextLine();

        System.out.println("Введите текущий месяц (числом): ");
        int month = in.nextInt();

        System.out.println("Введите текущую дату: ");
        int day = in.nextInt();

        System.out.printf("Сегодня - %s, %d.%d.2026", week, day, month);
        in.close();
    }
}
