package com.hh.week1.assign1;

import java.util.Scanner;

public class MilesToKms {
    private static final double MILES_TO_KM = 1.60934;

    public void convert(Scanner sc) {
        System.out.print("Enter miles: ");
        try {
            double miles = Double.parseDouble(sc.nextLine().trim());
            double kms = miles * MILES_TO_KM;
            System.out.printf("%.4f miles = %.4f kilometers%n", miles, kms);
        } catch (Exception e) {
            System.out.println("Invalid miles value.");
        }
    }

    public double convert(double miles) {
        return miles * MILES_TO_KM;
    }
}
