package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {
        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
        System.out.println("       JAVA MATH METHODS ACTIVITY");
        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");

        // 1. Math.min() - Lowest Product Price
        // Finds the cheaper price between two products.
        double price1 = 150;
        double price2 = 120;

        System.out.println("\n1. LOWEST PRODUCT PRICE");
        System.out.println("Product 1: ₱" + price1);
        System.out.println("Product 2: ₱" + price2);
        System.out.println("Lowest Price: ₱" + Math.min(price1, price2));


        // 2. Math.max() - Storage
        // Gets the higher storage
        int phoneA = 64;
        int phoneB = 128;

        System.out.println("\n2. HIGHEST STORAGE");
        System.out.println(Math.max(phoneA, phoneB));


        // 3. Math.round() - Student Grade
        // Rounds the decimal grade to the nearest whole number.
        double grade = 89.6;

        System.out.println("\n3. STUDENT FINAL GRADE");
        System.out.println("Original Grade: " + grade);
        System.out.println("Rounded Grade: " + Math.round(grade));

        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
        System.out.println("         END OF MATH METHODS");
        System.out.println("✦✦✦✦✦✦✦------------------------✦✦✦✦✦✦");
    }
}