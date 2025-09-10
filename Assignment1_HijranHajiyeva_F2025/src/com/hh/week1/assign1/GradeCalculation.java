//package com.va.week1.assign1;
//
//import java.util.Scanner;
//
//public class GradeCalculation {
//
//	public void GradeCalc() {
//		
//	/*
//	 * Logic for grade calculation...	
//	 */
//		
//		int marks[] = new int[6];
//		int i;
//		float total = 0, avg;
//
//		try (Scanner scanner = new Scanner(System.in)) {
//			for (i = 0; i < 6; i++) {
//
//				System.out.print("Enter Marks of Subject" + (i + 1) + ":");
//				marks[i] = scanner.nextInt();
//				total = total + marks[i];
//			}
//			scanner.close();
//		}
//
//		// Calculating average here
//		avg = total / 6;
//		
//		/*
//		 * modify this as per your outline... 
//		 */
//
//		System.out.print("The student Grade is: ");
//		if (avg >= 90) {
//			System.out.print("A");
//		} else if (avg >= 80 && avg < 90) {
//			System.out.print("B");
//		}
//		//..  complete this... as outline ... specification.. 
//
//		else if (avg >= 40 && avg < 60) {
//			System.out.print("C");
//		}
//
//		else {
//			System.out.print("D");
//		}
//
//
//		
//	}
//	
//}

package com.hh.week1.assign1;

import java.util.Scanner;

public class GradeCalculation {

    public void GradeCalc(Scanner sc) {
        System.out.print("Enter number of courses: ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
            if (n <= 0) {
                System.out.println("Number of courses must be > 0.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid number.");
            return;
        }

        double[] scores = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Enter numeric score for course %d (0-100): ", i + 1);
            try {
                scores[i] = Double.parseDouble(sc.nextLine().trim());
                if (scores[i] < 0 || scores[i] > 100) {
                    System.out.println("Score must be between 0 and 100. Try again.");
                    i--;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                i--;
            }
        }

        System.out.println("\n--- Course Grades ---");
        for (int i = 0; i < n; i++) {
            String letter = numericToLetter(scores[i]);
            System.out.printf("Course %d: %.2f -> %s%n", i + 1, scores[i], letter);
        }

        double avg = calculateAverage(scores);
        System.out.printf("Average: %.2f -> %s%n", avg, numericToLetter(avg));
    }

    public String numericToLetter(double score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    public double calculateAverage(double[] arr) {
        double sum = 0;
        for (double v : arr) sum += v;
        return arr.length == 0 ? 0.0 : sum / arr.length;
    }
}

