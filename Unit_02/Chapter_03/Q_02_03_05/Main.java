package Unit_02.Chapter_03.Q_02_03_05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int s = scanner.nextInt();

        for (int i = s; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Lift off! We have lift off! Good luck Luna!");
        scanner.close();
    }
}