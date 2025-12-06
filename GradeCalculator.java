package Task2_StudentGradeCalculator;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Student Grade Calculator ===");
        System.out.print("How many subjects? ");
        int n = Integer.parseInt(sc.nextLine().trim());
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            double mark = -1;
            while (mark < 0 || mark > 100) {
                System.out.print("Enter marks for subject " + i + " (0-100): ");
                try {
                    mark = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter a number.");
                    mark = -1;
                }
            }
            sum += mark;
        }

        double average = sum / n;
        System.out.println("\nTotal Marks = " + sum);
        System.out.printf("Average Percentage = %.2f%%\n", average);
        String grade = calculateGrade(average);
        System.out.println("Grade = " + grade);
        sc.close();
    }

    static String calculateGrade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B+";
        if (avg >= 60) return "B";
        if (avg >= 50) return "C";
        if (avg >= 40) return "D";
        return "F";
    }
}