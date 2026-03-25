package pl.pp;

import java.util.Scanner;

public class myFourthApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Task 2.1: Sum of Squares ---
        System.out.println("--- Task 2.1: Sum of Squares ---");
        while (true) {
            System.out.print("Enter lower and upper integer limits (e.g., 5 9): ");
            int lower = scanner.nextInt();
            int upper = scanner.nextInt();

            // Выход из цикла, если верхний предел меньше или равен нижнему
            if (upper <= lower) {
                System.out.println("Done");
                break;
            }

            long sum = 0;
            for (int i = lower; i <= upper; i++) {
                sum += (long) i * i;
            }

            System.out.println("The sums of the squares from " + (lower * lower) +
                    " to " + (upper * upper) + " is " + sum);
        }

        // --- Task 2.2: Simple Calculator ---
        System.out.println("\n--- Task 2.2: Simple Calculator ---");
        boolean continueCalc = true;
        while (continueCalc) {
            System.out.println("\nMenu:");
            System.out.println("1. Add (+)");
            System.out.println("2. Subtract (-)");
            System.out.println("3. Multiply (*)");
            System.out.println("4. Divide (/)");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            if (choice == 5) {
                continueCalc = false;
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Result: " + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Result: " + (num1 * num2));
                    break;
                case 4:
                    if (num2 != 0) {
                        System.out.println("Result: " + (num1 / num2));
                    } else {
                        System.out.println("Error: Division by zero!");
                    }
                    break;
            }
        }

        System.out.println("Calculator closed.");
        scanner.close();
    }
}