package pl.pp;

import java.util.Scanner;

public class myThirdApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Task 2.1: Days to Weeks Converter ---
        while (true) {
            System.out.print("Enter the number of days (enter a non-positive value to exit): ");
            int totalDays = scanner.nextInt();

            // End the program when a non-positive value is entered
            if (totalDays <= 0) {
                break;
            }

            int weeks = totalDays / 7;
            int days = totalDays % 7;

            // Displays the result in the requested format
            System.out.println(totalDays + " days is " + weeks + " weeks and " + days + " days");
        }

        // --- Task 2.2: Temperature Converter ---
        while (true) {
            System.out.print("\nEnter the temperature in Celsius (enter -1 to exit): ");
            double celsius = scanner.nextDouble();

            // Stop the program when a value of -1 is entered
            if (celsius == -1.0) {
                break;
            }

            // Calculation formulas
            double fahrenheit = 1.8 * celsius + 32.0;
            double kelvin = celsius + 273.16;

            // Display all three temperatures with an accuracy of two decimal places
            System.out.printf("Celsius: %.2f, Fahrenheit: %.2f, Kelvin: %.2f\n", celsius, fahrenheit, kelvin);
        }

        scanner.close();
    }
}