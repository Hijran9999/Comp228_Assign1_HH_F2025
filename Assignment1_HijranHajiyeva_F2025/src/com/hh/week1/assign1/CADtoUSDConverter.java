package com.hh.week1.assign1;

import java.util.Scanner;
import java.text.DecimalFormat;

public class CADtoUSDConverter {
    public static final double EXCHANGE_RATE = 0.72239; // 1 CAD = 0.72239 USD (as of Sep 10, 2025)

    public void convert(Scanner sc) {
        System.out.printf("Using exchange rate: 1 CAD = %.5f USD%n", EXCHANGE_RATE);
        System.out.print("Enter amount in CAD: ");
        try {
            double cad = Double.parseDouble(sc.nextLine().trim());
            double usd = convertAmount(cad);
            DecimalFormat df = new DecimalFormat("#,##0.00");
            System.out.printf("%s CAD = %s USD%n", df.format(cad), df.format(usd));
        } catch (Exception e) {
            System.out.println("Invalid CAD amount.");
        }
    }

    public double convertAmount(double cad) {
        return cad * EXCHANGE_RATE;
    }
}
