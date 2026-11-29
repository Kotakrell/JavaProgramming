package lab2;

import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();

        if (number % 4 == 0 && number >= 9) {
            System.out.printf("Число %d делится на 4 и не менее 9.", number);
        }
        else {
            System.out.printf("Число %d не делится на 4 или менее 9.", number);
        }
        in.close();

    }
}
