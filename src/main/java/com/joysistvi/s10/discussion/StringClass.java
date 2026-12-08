package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class StringClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String access;
        while (true) {
            System.out.print("Enter role (ADMIN/TRAINER/TRAINEE): ");
            String role = scanner.nextLine().trim();

            // toUpperCase() converts the input to ALL CAPS first

            if (role.equalsIgnoreCase("ADMIN")) {
                access = "Full access: manage users and activity";
                break;
            } else if (role.equalsIgnoreCase("TRAINER")) {
                access = "Can record activities";
                break;
            } else if (role.equalsIgnoreCase("TRAINEE")) {
                access = "Can view own submitted activity and check result";
                break;
            } else {
                System.out.println("Invalid Input. Please enter a valid role\n");
            }
        }

        System.out.println(access);
    }
}
