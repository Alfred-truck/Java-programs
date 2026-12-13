package com.example;

import java.util.Random;
import java.util.Scanner;

public class DailyQuoteGenerator {
    private static final String[] QUOTES = {
        "Small steps every day lead to big results.",
        "Learning never exhausts the mind.",
        "Great things are done by a series of small things brought together.",
        "Stay curious, keep building, and never stop improving.",
        "Your future is created by what you do today."
    };

    public static void main(String[] args) {
        Random random = new Random();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("       DAILY QUOTE GENERATOR");
            System.out.println("================================");

            boolean running = true;

            while (running) {
                System.out.println("\n1. Show a random quote");
                System.out.println("2. Show another quote");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                    case "2":
                        int index = random.nextInt(QUOTES.length);
                        System.out.println("\nYour quote:");
                        System.out.println("\"" + QUOTES[index] + "\"");
                        break;
                    case "3":
                        running = false;
                        System.out.println("Thanks for using the Quote Generator!");
                        break;
                    default:
                        System.out.println("Invalid option. Please enter 1, 2, or 3.");
                }
            }
        }
    }
}
