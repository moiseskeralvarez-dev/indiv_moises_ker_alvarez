package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        String[] cars = {"Sedan", "SUV", "EV", "Pickup", "Van"};

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        // Ask the user to enter five numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Display all entered numbers
        System.out.print("\nNumbers entered: ");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        // Calculate sum
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Find highest and lowest numbers
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int number : numbers) {

            if (number > highest) {
                highest = number;
            }

            if (number < lowest) {
                lowest = number;
            }
        }

        // Display results
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        scanner.close();
    }
}