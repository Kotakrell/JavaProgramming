package lab2;

import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();

        if (number % 5 == 2) {
            System.out.printf("Число %d при делении на 5 в остатке даёт 2, а также", number);
        } else {
            System.out.printf("Число %d при делении на 5 в остатке даёт не 2, а также", number);
        }

        if (number % 7 == 1) {
            System.out.println(" при делении на 7 в остатке даёт 1.");
        } else {
            System.out.println(" при делении на 7 в остатке даёт не 1.");
        }
        in.close();
    }
}
