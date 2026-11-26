package Unit_02.Chapter_03.Q_02_03_04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int k = scanner.nextInt();

        for (int i = a; i <= b; i += k) {
            System.out.println(i);
        }

        scanner.close();
    }
}