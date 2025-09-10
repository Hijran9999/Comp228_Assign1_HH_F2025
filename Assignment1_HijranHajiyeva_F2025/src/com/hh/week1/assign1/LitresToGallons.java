package com.hh.week1.assign1;

import java.util.Scanner;

public class LitresToGallons {
    private static final double LITERS_TO_GALLONS = 0.264172;

    public void convert(Scanner sc) {
        System.out.print("Enter liters: ");
        try {
            double liters = Double.parseDouble(sc.nextLine().trim());
            double gallons = liters * LITERS_TO_GALLONS;
            System.out.printf("%.4f liters = %.4f US gallons%n", liters, gallons);
        } catch (Exception e) {
            System.out.println("Invalid liters value.");
        }
    }

    public double convert(double liters) {
        return liters * LITERS_TO_GALLONS;
    }
}
