package Unit_02.Chapter_03.Q_02_03_06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        String sub = scanner.nextLine();

        int count = 0;
        int firstIndex = -1;
        int thirdIndex = -1;

        for (int i = 0; i <= s.length() - sub.length(); i++) {
            if (s.substring(i, i + sub.length()).equals(sub)) {
                count++;
                if (count == 1) {
                    firstIndex = i;
                } else if (count == 3) {
                    thirdIndex = i;
                    break;
                }
            }
        }

        System.out.println("First occurrence: " + firstIndex);
        System.out.println("Third occurrence: " + thirdIndex);

        scanner.close();
    }
}