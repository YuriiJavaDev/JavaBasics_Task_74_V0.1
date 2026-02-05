package com.yurii.pavlenko;

import java.text.DecimalFormat;

/**
 * FinancialReport: Prepares revenue data for investor presentations.
 * Demonstrates the use of DecimalFormat to ensure all monetary values
 * are displayed with exactly two decimal places, regardless of their precision.
 */
public class FinancialReport {
    public static void main(String[] args) {
        // Defining quarterly revenue in millions
        double quarterlyRevenue = 3.1;

        // Creating a pattern for professional currency display
        // "0.00" ensures exactly two decimal places are always shown
        DecimalFormat df = new DecimalFormat("0.00");

        // Formatting the revenue into a professional string
        String formattedRevenue = df.format(quarterlyRevenue);

        // Displaying the result for the report
        System.out.println("Quarterly Revenue: " + formattedRevenue + "M");
    }
}