package lab1;

import java.util.Scanner;

public class Example13 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        int number1 = in.nextInt();

        System.out.println("Введите второе число: ");
        int number2 = in.nextInt();

        System.out.printf("%d + %d = %d", number1, number2, number1 + number2);
        in.close();
    }
}
