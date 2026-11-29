package lab2;

import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();

        if (number >= 5 && number <= 10) {
            System.out.printf("Число %d входит в диапазон от 5 до 10.", number);
        }
        else {
            System.out.printf("Число %d не входит в диапазон от 5 до 10.", number);
        }
        in.close();

    }
}
