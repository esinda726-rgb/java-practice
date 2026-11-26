package Unit_02.Chapter_03.Q_02_03_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int first = scanner.nextInt();
        int min = first;
        int max = first;

        for (int i = 1; i < n; i++) {
            int num = scanner.nextInt();
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }

        System.out.println("min: " + min);
        System.out.println("max: " + max);

        scanner.close();
    }
}