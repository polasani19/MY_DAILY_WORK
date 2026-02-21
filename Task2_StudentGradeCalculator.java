import java.util.Scanner;

public class Task2_StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to the Student Grade Calculator!");
        System.out.print("Enter the number of subjects: ");
        int numSubjects = 0;
        
        // Input validation for number of subjects
        while (!scanner.hasNextInt() || (numSubjects = scanner.nextInt()) <= 0) {
            System.out.print("Invalid input. Please enter a valid positive number of subjects: ");
            if(!scanner.hasNextInt()) scanner.next(); // Consume invalid non-integer input
        }

        int[] marks = new int[numSubjects];
        int totalMarks = 0;

        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks obtained in Subject " + (i + 1) + " (out of 100): ");
            int mark = -1;
            
            // Input validation for marks
            while (true) {
                if (scanner.hasNextInt()) {
                    mark = scanner.nextInt();
                    if (mark >= 0 && mark <= 100) {
                        break;
                    }
                } else {
                    scanner.next(); // Consume invalid non-integer input
                }
                System.out.print("Invalid marks. Please enter a value between 0 and 100 for Subject " + (i + 1) + ": ");
            }
            
            marks[i] = mark;
            totalMarks += mark;
        }

        // Calculate average percentage
        double averagePercentage = (double) totalMarks / numSubjects;

        // Determine grade
        String grade;
        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display results
        System.out.println("\n--- Result ---");
        System.out.println("Total Marks obtained: " + totalMarks + " out of " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
