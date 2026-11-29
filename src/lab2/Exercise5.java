package lab2;

import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();

        System.out.printf("В числе %d %d тысяч.", number, number / 1000 );
        in.close();

    }
}
