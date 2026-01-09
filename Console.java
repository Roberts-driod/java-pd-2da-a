import java.util.InputMismatchException;
import java.util.Scanner;

public class Console {

    public static float readInput(String prompt) {
        float input = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print(prompt);
        input = scanner.nextFloat();
        return input;
    }

    public static float readInput(String prompt, int lowLimit, int highLimit, String errorMessage ) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print(prompt);
            float input = 0;

            try {
                input = scanner.nextFloat();

                if (input >= lowLimit && input <= highLimit)
                    return input;

                System.out.print(errorMessage);
            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next(); // Consume the invalid input
                continue;
            }
        }


    }
}