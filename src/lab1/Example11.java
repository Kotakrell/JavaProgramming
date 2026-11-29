package lab1;

import java.util.Scanner;

public class Example11 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите ваше имя: ");
        String name = in.nextLine();

        System.out.println("Введите ваш год рождения: ");
        int bornYear = in.nextInt();

        System.out.printf("Вас зовут %s, вам %d лет.", name, 2026 - bornYear);
        in.close();
    }
}
