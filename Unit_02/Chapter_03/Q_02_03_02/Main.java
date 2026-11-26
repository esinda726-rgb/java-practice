package Unit_02.Chapter_03.Q_02_03_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().toUpperCase();

        int r = 0, s = 0, t = 0, l = 0, n = 0, e = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'R') {
                r++;
            } else if (ch == 'S') {
                s++;
            } else if (ch == 'T') {
                t++;
            } else if (ch == 'L') {
                l++;
            } else if (ch == 'N') {
                n++;
            } else if (ch == 'E') {
                e++;
            }
        }

        System.out.println("R: " + r);
        System.out.println("S: " + s);
        System.out.println("T: " + t);
        System.out.println("L: " + l);
        System.out.println("N: " + n);
        System.out.println("E: " + e);

        scanner.close();
    }
}