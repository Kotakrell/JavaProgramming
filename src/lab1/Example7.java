package lab1;

import java.util.Scanner;

public class Example7 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите имя: ");
        String name = in.nextLine();

        System.out.println("Введите возраст: ");
        int age = in.nextInt();

        System.out.printf("Вас зовут %s, вам %d лет.", name, age);
        in.close();
    }
}
