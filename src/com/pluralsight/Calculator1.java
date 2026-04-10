package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter principal ($): ");
        double Principal = scanner.nextDouble();

        System.out.print("Enter the annual interest rate: ");
        double rate = scanner.nextDouble() / 100 / 12;

        System.out.print("Enter loan term (years: ");
        int number = scanner.nextInt() * 12;


        if (Principal <= 0 || rate <= 0 || number <= 0) {
            System.out.println("Invalid Input. All values must be greater than 0.");
        } else {
           double monthlyPayment = Principal * (rate * Math.pow(1 + rate, number)) / (Math.pow(1 + rate, number) - 1);
           double totalInterest = (monthlyPayment * number) - Principal;

            System.out.printf("Monthly Payment: $%.2f%n", monthlyPayment);
            System.out.printf("Total Interest: $%.2f%n", totalInterest);

        }

        scanner.close();
    }

}
