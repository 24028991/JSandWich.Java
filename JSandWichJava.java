package com.mycompany.jsandwich.java;

import javax.swing.JOptionPane;

public class JSandWichJava {

    public static void main(String[] args) {

        // Sandwich ingredient options
        String[] sandwichChoices = {
            "Turkey - R65.00",
            "Ham - R72.50",
            "Chicken - R80.00"
        };

        // Bread options
        String[] breadChoices = {
            "White Bread",
            "Wheat Bread",
            "Brown Bread"
        };

        // Prices in South African Rands
        double turkeyPrice = 75.00;
        double hamPrice = 62.50;
        double chickenPrice = 90.00;

        double totalPrice = 0.0;

        // User selects sandwich type
        String sandwich = (String) JOptionPane.showInputDialog(
                null,
                "Choose your sandwich ingredient:",
                "Sublime Sandwich Shop",
                JOptionPane.PLAIN_MESSAGE,
                null,
                sandwichChoices,
                sandwichChoices[0]
        );

        // Exit if user presses Cancel
        if (sandwich == null) {
            System.exit(0);
        }

        // User selects bread type
        String bread = (String) JOptionPane.showInputDialog(
                null,
                "Choose your bread type:",
                "Sublime Sandwich Shop",
                JOptionPane.PLAIN_MESSAGE,
                null,
                breadChoices,
                breadChoices[0]
        );

        // Exit if user presses Cancel
        if (bread == null) {
            System.exit(0);
        }

        // Determine sandwich price
        if (sandwich.equals(sandwichChoices[0])) {
            totalPrice = turkeyPrice;
        } else if (sandwich.equals(sandwichChoices[1])) {
            totalPrice = hamPrice;
        } else if (sandwich.equals(sandwichChoices[2])) {
            totalPrice = chickenPrice;
        }

        // Display order summary
        JOptionPane.showMessageDialog(
                null,
                "===== ORDER SUMMARY =====\n"
                + "Sandwich: " + sandwich + "\n"
                + "Bread Type: " + bread + "\n"
                + String.format("Total Price: R%.2f", totalPrice),
                "Customer Receipt",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}