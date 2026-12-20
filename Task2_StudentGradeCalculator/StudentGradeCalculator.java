package Student;

import java.util.Scanner;

public class StudentGradeCalculator {

    // Reads a whole number between min and max; keeps asking until valid
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    static String calculateGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else if (average >= 40) return "E";
        else return "F (Fail)";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        int subjects = readInt(sc, "Enter number of subjects: ", 1, 20);

        int total = 0;
        for (int i = 1; i <= subjects; i++) {
            int marks = readInt(sc, "Enter marks for subject " + i + " (out of 100): ", 0, 100);
            total += marks;
        }

        double average = (double) total / subjects;
        String grade = calculateGrade(average);

        System.out.println("\n--------------- RESULT ---------------");
        System.out.println("Total Marks        : " + total + " / " + (subjects * 100));
        System.out.printf("Average Percentage : %.2f%%%n", average);
        System.out.println("Grade              : " + grade);
        System.out.println("--------------------------------------");
        sc.close();
    }
}
