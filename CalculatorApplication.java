import java.util.Scanner;

public class CalculatorApplication {
    public static void main(String[] args) {
        CalculatorApplication obj = new CalculatorApplication();
        // Use a single Scanner object for the whole application
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Choose an operation: (*, +, -, /, %)");
            System.out.print("->");
            String input = sc.next();

            // Check for valid input length before processing
            if (input.length() != 1) {
                System.out.println("Wrong input, please try again.");
                continue; // Skip to the next iteration
            }

            char ch = input.charAt(0);
            obj.chooseOperation(ch, sc); // Pass the scanner

            // Check if the user wants to exit
            if (obj.exitProgram(sc)) { // Pass the scanner
                break;
            }

        } while (true);

        System.out.println("Thank you for using our services.");
        sc.close(); // Close the scanner when done
    }

    public boolean exitProgram(Scanner sc) {
        int retry = 5;
        for (int times = 0; times < retry; times++) {
            System.out.println("Do you want to exit? (y/n)");
            String exitInput = sc.next();
            if (exitInput.length() == 1) {
                char ch1 = exitInput.charAt(0);
                if (ch1 == 'y' || ch1 == 'Y') {
                    return true; // Return true to break the main loop
                } else if (ch1 == 'n' || ch1 == 'N') {
                    return false; // Return false to continue the main loop
                }
            }
            System.out.println("Wrong input, please try again.");
        }
        System.out.println("Maximum retry count exceeded! Exiting forcefully");
        return true; // Force exit after retries are exceeded
    }

    public int getInteger(Scanner sc) {
        // Loop until a valid integer is provided
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            sc.next(); // Consume the invalid input
        }
        return sc.nextInt();
    }

    public void chooseOperation(char ch, Scanner sc) {
        System.out.println("Enter two numbers:");

        // Corrected switch syntax
        switch (ch) {
            case '*':
                int num1 = getInteger(sc);
                int num2 = getInteger(sc);
                System.out.println("Multiply Result -> " + (num1 * num2));
                break;
            case '+':
                int num3 = getInteger(sc);
                int num4 = getInteger(sc);
                System.out.println("Addition Result -> " + (num3 + num4));
                break;
            case '-':
                int num5 = getInteger(sc);
                int num6 = getInteger(sc);
                System.out.println("Subtraction Result -> " + (num5 - num6));
                break;
            case '/':
                int num7 = getInteger(sc);
                int num8 = getInteger(sc);
                if (num8 == 0) {
                    System.out.println("Division by zero error.");
                    break;
                }
                System.out.println("Division Result -> " + (num7 / num8));
                break;
            case '%':
                int num9 = getInteger(sc);
                int num10 = getInteger(sc);
                if (num10 == 0) {
                    System.out.println("Modulus by zero error.");
                    break;
                }
                System.out.println("Modulus Result -> " + (num9 % num10));
                break;
            default:
                System.out.println("Unknown Operation");
        }
    }
}