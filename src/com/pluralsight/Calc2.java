package com.pluralsight;

import com.sun.tools.javac.Main;

import java.awt.*;
import java.util.Scanner;
import java.util.SortedMap;

public class Calc2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter deposit amount");
        double Principal = scanner.nextDouble();

        System.out.print("Enter annual interest rate");
        double Rate = scanner.nextDouble() / 100;

        System.out.print("Enter number of years: ");
        int t = scanner.nextInt();

        if (Principal <= 0 || Rate <= 0 || t <= 0) {
            System.out.println("Invalid input. All Values must be greater than 0. ");
        } else {

            double FV = Principal * Math.pow(1 + (Rate /365), (365 * t));
            double totalInterest = FV - Principal;

            System.out.printf("Future Value: $%.2f%n", FV);
            System.out.printf("Interest Earned: $%.2f%n", totalInterest);
        }
        scanner.close();
    }

    }

