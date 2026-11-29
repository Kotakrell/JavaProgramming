package lab1;

import java.util.Scanner;

public class Example10 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите ваш год рождения: ");
        int bornYear = in.nextInt();

        System.out.printf("Вам %d лет.", 2026 - bornYear);
        in.close();
    }
}
