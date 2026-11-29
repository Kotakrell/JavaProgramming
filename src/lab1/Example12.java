package lab1;

import java.util.Scanner;

public class Example12 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите ваш возраст: ");
        int age = in.nextInt();

        System.out.printf("Вы родились в %d году.", 2026 - age);
        in.close();
    }
}
