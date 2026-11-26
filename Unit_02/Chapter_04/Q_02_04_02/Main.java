package Unit_02.Chapter_04.Q_02_04_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int turns = 0;
        int totalPoints = 0;

        while (true) {
            int dart1 = scanner.nextInt();
            int dart2 = scanner.nextInt();
            int dart3 = scanner.nextInt();

            int turnScore = dart1 + dart2 + dart3;
            turns++;
            totalPoints += turnScore;

            if (turnScore == 180) {
                break;
            }
        }

        String turnWord = (turns == 1) ? "turn" : "turns";
        System.out.println("It took " + turns + " " + turnWord + " to hit 180.");
        System.out.println("Total points thrown: " + totalPoints);

        scanner.close();
    }
}
