package Unit_02.Chapter_04.Q_02_04_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int dartsThrown = 0;
        int distance = 0;

        while (true) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            dartsThrown++;
            distance = Math.abs(x) + Math.abs(y);

            if (distance <= 10) {
                break;
            }
        }

        System.out.println("Darts thrown: " + dartsThrown);
        System.out.println("Bullseye distance: " + distance);

        scanner.close();
    }
}
