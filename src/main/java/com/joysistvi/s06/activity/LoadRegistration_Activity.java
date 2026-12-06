package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistration_Activity {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            String promoName = "";
            String promoDetails = "";

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.println("            WELCOME TO TNT");
            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            System.out.print("Enter *123#: ");
            String code = sc.nextLine();

            if (code.equals("*123#")) {

                System.out.println("\n[1] SAYA ALL");
                System.out.println("[2] SURFSAYA");
                System.out.println("[3] ARAW-ARAW DATA");
                System.out.println("[4] MAGIC DATA");
                System.out.println("[5] ALLNET");
                System.out.println("[6] UNLI 5G");
                System.out.print("Choose promo: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        promoName = "SAYA ALL 50";
                        promoDetails = "3 Days - 9GB total data + Unli Allnet Calls and Texts";
                        break;
                    case 2:
                        promoName = "SURFSAYA 30";
                        promoDetails = "3 Days - 1.2GB data + Unli Calls and Texts";
                        break;
                    case 3:
                        promoName = "ARAW-ARAW DATA";
                        promoDetails = "Daily data promo. Choose a package based on availability.";
                        break;
                    case 4:
                        promoName = "MAGIC DATA";
                        promoDetails = "No-expiry data promo. Choose a package based on availability.";
                        break;
                    case 5:
                        promoName = "ALLNET";
                        promoDetails = "All-network calls and texts promo.";
                        break;
                    case 6:
                        promoName = "UNLI 5G 299";
                        promoDetails = "7 Days - Unlimited 5G + 3GB data for non-5G areas";
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

                if (!promoName.equals("")) {
                    System.out.println("\n✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
                    System.out.println(promoName);
                    System.out.println(promoDetails);
                    System.out.println("[1] Subscribe");
                    System.out.println("[2] Exit");
                    System.out.print("Choose: ");
                    int action = sc.nextInt();

                    if (action == 1) {
                        System.out.println("Successfully subscribed!");
                    } else {
                        System.out.println("Thank you for using TNT!");
                    }
                }

            } else {
                System.out.println("Invalid USSD code!");
            }

            System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
            sc.close();
        }
    }


