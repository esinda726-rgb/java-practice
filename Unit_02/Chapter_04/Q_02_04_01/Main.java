package Unit_02.Chapter_04.Q_02_04_01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String name = scanner.nextLine();

            if (name.equals("A girl has no name")) {
                System.out.println("*sweats profusely*");
                break;
            }

            System.out.println("hello " + name + "!");
            System.out.println("NEXT!");
        }

        scanner.close();
    }
}