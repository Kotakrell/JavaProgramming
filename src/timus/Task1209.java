package timus;

import java.util.Scanner;

public class Task1209 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            long k = in.nextLong();

            long left = 0;
            long right = 65535;

            while (left < right) {
                long mid = (left + right) / 2;
                long total = (mid + 1) * (mid + 2) / 2;

                if (total >= k) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            long previous = left * (left + 1) / 2;
            long position = k - previous;

            if (position == 1) {
                System.out.print("1 ");
            } else {
                System.out.print("0 ");
            }}
        in.close();
    }
}
