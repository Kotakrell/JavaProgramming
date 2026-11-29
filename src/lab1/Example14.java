package lab1;

import java.util.Scanner;

public class Example14 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();
        int numberMinus = number - 1;
        int numberPlus = number + 1;
        int numberAll = (number + numberMinus + numberPlus) * (number + numberMinus + numberPlus);

        System.out.printf("Число - %d, на единицу меньше - %d, на единицу больше - %d, квадрат суммы трех чисел - %d", number, numberMinus, numberPlus, numberAll);
        in.close();
    }
}
