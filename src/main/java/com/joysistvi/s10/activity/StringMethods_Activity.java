package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String message = "Welcome to Computer Science";

        System.out.println("Original String: " + message);

        boolean hasComputer = message.contains("Computer");
        System.out.println("contains(): " + hasComputer);

        boolean hasEnding = message.endsWith("Science");
        System.out.println("endsWith(): " + hasEnding);

        boolean hasBeginning = message.startsWith("Welcome");
        System.out.println("startsWith(): " + hasBeginning);

        int position = message.indexOf("Science");
        System.out.println("indexOf(): " + position);

        String spacedText = "   Hello, Students!   ";
        String cleanedText = spacedText.trim();
        System.out.println("trim(): " + cleanedText);

        String updatedMessage = message.replace("Computer", "Information");
        System.out.println("replace(): " + updatedMessage);

        char[] letters = "CODING".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        int score = 95;
        String convertedScore = String.valueOf(score);
        System.out.println("valueOf(): " + convertedScore);

    }
}
