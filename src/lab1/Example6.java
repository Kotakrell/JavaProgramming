package lab1;

import java.util.Scanner;

public class Example6 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите фамилию: ");
        String surname = in.nextLine();

        System.out.println("Введите имя: ");
        String name = in.nextLine();

        System.out.println("Введите отчество: ");
        String fathername = in.nextLine();

        System.out.printf("Hello %s %s %s !", surname, name, fathername);
        in.close();
    }
}
