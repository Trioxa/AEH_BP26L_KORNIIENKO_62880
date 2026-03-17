package pl.pp;

import java.util.Scanner;

public class mySecondApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- TASK 1: Welcome message ---
        System.out.println("Please enter your name:");
        String forename = scanner.nextLine();

        System.out.println("Please enter your surname:");
        String surname = scanner.nextLine();

        System.out.println("Welcome " + forename + " " + surname);
        System.out.println("-----------------------------------");


        // --- TASK 2.1: Operations with x ---
        int x = 10;
        int doubleX = x * 2;
        int xSquared = x * x;

        System.out.println("x = " + x);
        System.out.println("Double x = " + doubleX);
        System.out.println("x squared = " + xSquared);
        System.out.println("-----------------------------------");


        // --- TASK 2.2: Age in seconds ---
        System.out.println("Please enter your age in years:");
        int age = scanner.nextInt();

        // Calculating seconds (years * 31,536,000)
        long ageInSeconds = (long) age * 31536000;

        System.out.println("My age in seconds is: " + ageInSeconds);

        scanner.close();
    }
}