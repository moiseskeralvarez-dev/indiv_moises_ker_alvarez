
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
    }

    // USSD CODE
    public static void dialUssdCode() {

        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
        System.out.println("            WELCOME TO TNT");
        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

        System.out.println("Dial *123# to access TNT Services");
        System.out.print("Enter *123#: ");

        String code = scanner.nextLine();

        if (code.equals("*123#")) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD code!");
        }
    }

    // MAIN MENU
    public static void promptMainMenu() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("            WELCOME TO TNT");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("\n[1] SAYA ALL");
            System.out.println("[2] SURFSAYA");
            System.out.println("[3] ARAW-ARAW DATA");
            System.out.println("[4] MAGIC DATA");
            System.out.println("[5] ALLNET");
            System.out.println("[6] UNLI 5G");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    sayaAllPromo();
                    break;

                case 2:
                    surfSayaPromo();
                    break;

                case 3:
                    arawArawDataPromo();
                    break;

                case 4:
                    magicDataPromo();
                    break;

                case 5:
                    allNetPromo();
                    break;

                case 6:
                    unli5GPromo();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

        System.out.println("Thank you for using TNT!");
    }

    // SAYA ALL
    public static void sayaAllPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("           SAYA ALL PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] SAYA ALL 50");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("SAYA ALL 50",
                            "3 Days - 9GB total data + Unli Allnet Calls and Texts");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // SURFSAYA
    public static void surfSayaPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("           SURFSAYA PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] SURFSAYA 30");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("SURFSAYA 30",
                            "3 Days - 1.2GB data + Unli Calls and Texts");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // ARAW-ARAW DATA
    public static void arawArawDataPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("        ARAW-ARAW DATA PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] ARAW-ARAW DATA");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("ARAW-ARAW DATA",
                            "Daily data promo. Choose a package based on availability.");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // MAGIC DATA
    public static void magicDataPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("           MAGIC DATA PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] MAGIC DATA");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("MAGIC DATA",
                            "No-expiry data promo. Choose a package based on availability.");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // ALLNET
    public static void allNetPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("             ALLNET PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] ALLNET");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("ALLNET",
                            "All-network calls and texts promo.");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // UNLI 5G
    public static void unli5GPromo() {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("             UNLI 5G PROMOS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("[1] UNLI 5G 299");
            System.out.println("[2] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Choose promo: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("UNLI 5G 299",
                            "7 Days - Unlimited 5G + 3GB data for non-5G areas");
                    return;

                case 2:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // PROMO DETAILS MENU
    public static void promoDetailsMenu(String promoName,
                                        String promoDetails) {

        while (running) {

            clearScreen();

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("           PROMO DETAILS");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

            System.out.println("\n*** " + promoName + " ***");
            System.out.println(promoDetails);

            System.out.println("[1] Subscribe");
            System.out.println("[2] Exit");

            int action = getInput("Choose: ");

            switch (action) {

                case 1:
                    System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
                    System.out.println("    SUBSCRIPTION SUCCESSFUL!");
                    System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

                    System.out.println("You are now subscribed to " + promoName);

                    running = false;
                    return;

                case 2:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // INTEGER INPUT VALIDATION
    public static int getInput(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // CLEAR TERMINAL
    public static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
