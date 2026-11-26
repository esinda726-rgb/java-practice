package Unit_02.Chapter_02.Q_02_02_07;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (scanner.hasNextInt()) {
            int year = scanner.nextInt();
            
            // A leap year is divisible by 4 AND (not divisible by 100 OR divisible by 400)
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("leap year");
            } else {
                System.out.println("not a leap year");
            }
        }
        
        scanner.close();
    }
}