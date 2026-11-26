package Unit_01.Chapter_01.Q_01_01_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double height = scanner.nextDouble();
        double width = scanner.nextDouble();

        double area = height * width;

        System.out.println(area);

        scanner.close();
    }
}
