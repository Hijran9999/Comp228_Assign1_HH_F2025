package com.hh.week1.assign1.Driver;

import java.util.Scanner;

import com.hh.week1.assign1.CADtoUSDConverter;
import com.hh.week1.assign1.GradeCalculation;
import com.hh.week1.assign1.LitresToGallons;
import com.hh.week1.assign1.MilesToKms;

public class DriverMain {

    public static void main(String[] args) {
        GradeCalculation gc = new GradeCalculation();
        MilesToKms mk = new MilesToKms();
        LitresToGallons lg = new LitresToGallons();
        CADtoUSDConverter cad = new CADtoUSDConverter();

        try (Scanner sc = new Scanner(System.in)) {
            boolean keepRunning = true;
            while (keepRunning) {
                printMenu();
                String line = sc.nextLine().trim();
                int choice = -1;
                try {
                    choice = Integer.parseInt(line);
                } catch (Exception e) {
                    System.out.println("Enter a valid menu number.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.println("== Grade Calculation ==");
                        gc.GradeCalc(sc);
                        break;
                    case 2:
                        System.out.println("== Miles -> Kilometers ==");
                        mk.convert(sc);
                        break;
                    case 3:
                        System.out.println("== Liters -> Gallons ==");
                        lg.convert(sc);
                        break;
                    case 4:
                        System.out.println("== CAD -> USD Converter ==");
                        cad.convert(sc);
                        break;
                    case 5:
                        System.out.println("Exiting. Goodbye!");
                        keepRunning = false;
                        break;
                    default:
                        System.out.println("Invalid option. Choose 1-5.");
                }
                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println("===== Assignment1 Menu =====");
        System.out.println("1. Calculate grades for courses (task a)");
        System.out.println("2. Convert miles to kilometers (task b)");
        System.out.println("3. Convert liters to gallons (task c)");
        System.out.println("4. Convert CAD to USD (task d)");
        System.out.println("5. Exit");
        System.out.print("Choose an option (1-5): ");
    }
}
