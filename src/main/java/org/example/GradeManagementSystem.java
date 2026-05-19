package org.example;

import java.util.Scanner;

public class GradeManagementSystem {

    static final int MAX_STUDENTS = 100;
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentIDs = new int[MAX_STUDENTS];
    static double[][] studentGrades = new double[MAX_STUDENTS][5];
    static int[] gradeCounts = new int[MAX_STUDENTS];
    static int studentCount = 0;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n=====================================");
            System.out.println(" STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("=====================================");
            System.out.println("1. Add a new student");
            System.out.println("2. Add grades for a student");
            System.out.println("3. Display all students");
            System.out.println("4. Display class statistics");
            System.out.println("5. Search for a student");
            System.out.println("6. Exit");
            System.out.println("7. [BONUS] Remove a student"); // Bonus 2
            System.out.println("=====================================");
            System.out.print("Enter your choice (1-7): ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: addGrades(); break;
                case 3: displayAllStudents(); break;
                case 4: displayClassStatistics(); break;
                case 5: searchStudent(); break;
                case 6: System.out.println("Exiting the system. Goodbye!"); break;
                case 7: removeStudent(); break; // Bonus 2
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        scanner.close();
    }

    public static void addStudent() {
        if (studentCount < MAX_STUDENTS) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            studentNames[studentCount] = name;
            studentIDs[studentCount] = 1001 + studentCount;
            gradeCounts[studentCount] = 0;

            System.out.println("Added successfully! " + name + " (ID: " + studentIDs[studentCount] + ")");
            studentCount++;
        } else {
            System.out.println("System is full!");
        }
    }

    public static void addGrades() {
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }

        // Show students list
        for (int i = 0; i < studentCount; i++) {
            System.out.println(i + ". " + studentNames[i] + " (ID: " + studentIDs[i] + ")");
        }

        System.out.print("Select student index: ");
        int index = scanner.nextInt();

        if (index < 0 || index >= studentCount) {
            System.out.println("Invalid index.");
            return;
        }
        if (gradeCounts[index] >= 5) {
            System.out.println("Maximum grades (5) already entered.");
            return;
        }

        System.out.print("How many grades to add? ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            if (gradeCounts[index] < 5) {
                System.out.print("Enter grade: ");
                double grade = scanner.nextDouble();
                studentGrades[index][gradeCounts[index]] = grade;
                gradeCounts[index]++;
            }
        }
        System.out.println("Grades added successfully!");
    }

    public static void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students to display.");
            return;
        }
        for (int i = 0; i < studentCount; i++) {
            printSingleStudent(i);
        }
    }

    public static double calculateAverage(int index) {
        if (gradeCounts[index] == 0) return 0.0;

        double sum = 0;
        for (int i = 0; i < gradeCounts[index]; i++) {
            sum += studentGrades[index][i];
        }
        return sum / gradeCounts[index];
    }

    // BONUS 4: Letter Grade Assignment
    public static String getLetterGrade(double average) {
        if (average == 0.0) return "N/A";
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }

    public static void displayClassStatistics() {
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }

        double totalSum = 0;
        int gradedStudents = 0;
        double highest = -1, lowest = 101;
        String highName = "", lowName = "";
        int a = 0, b = 0, c = 0, d = 0, f = 0;

        for (int i = 0; i < studentCount; i++) {
            if (gradeCounts[i] > 0) {
                gradedStudents++;
                double avg = calculateAverage(i);
                totalSum += avg;

                if (avg > highest) { highest = avg; highName = studentNames[i]; }
                if (avg < lowest) { lowest = avg; lowName = studentNames[i]; }

                String letter = getLetterGrade(avg);
                if (letter.equals("A")) a++;
                else if (letter.equals("B")) b++;
                else if (letter.equals("C")) c++;
                else if (letter.equals("D")) d++;
                else if (letter.equals("F")) f++;
            }
        }

        System.out.println("\n--- Class Statistics ---");
        System.out.println("Total Students: " + studentCount);
        if (gradedStudents > 0) {
            System.out.println("Class Average: " + (totalSum / gradedStudents));
            System.out.println("Highest Average: " + highest + " (" + highName + ")");
            System.out.println("Lowest Average: " + lowest + " (" + lowName + ")");
            System.out.println("Grade Distribution: A:" + a + " B:" + b + " C:" + c + " D:" + d + " F:" + f);
        }
    }

    public static void searchStudent() {
        System.out.print("Search by (1) Name or (2) ID: ");
        int type = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        if (type == 1) {
            System.out.print("Enter name: ");
            String searchName = scanner.nextLine().toLowerCase();
            for (int i = 0; i < studentCount; i++) {
                if (studentNames[i].toLowerCase().contains(searchName)) {
                    printSingleStudent(i);
                    found = true;
                }
            }
        } else if (type == 2) {
            System.out.print("Enter ID: ");
            int searchId = scanner.nextInt();
            for (int i = 0; i < studentCount; i++) {
                if (studentIDs[i] == searchId) {
                    printSingleStudent(i);
                    found = true;
                }
            }
        }

        if (!found) System.out.println("No matching student found.");
    }

    // BONUS 2: Remove a Student
    public static void removeStudent() {
        if (studentCount == 0) {
            System.out.println("No students to remove.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.println(i + ". " + studentNames[i]);
        }

        System.out.print("Enter index to remove: ");
        int index = scanner.nextInt();

        if (index >= 0 && index < studentCount) {
            // Shift elements left to fill the gap
            for (int i = index; i < studentCount - 1; i++) {
                studentNames[i] = studentNames[i + 1];
                studentIDs[i] = studentIDs[i + 1];
                studentGrades[i] = studentGrades[i + 1];
                gradeCounts[i] = gradeCounts[i + 1];
            }
            studentCount--; // Reduce total count
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // Helper method to keep display clean
    private static void printSingleStudent(int index) {
        System.out.print("ID: " + studentIDs[index] + " | Name: " + studentNames[index] + " | Grades: ");
        for (int j = 0; j < gradeCounts[index]; j++) {
            System.out.print(studentGrades[index][j] + " ");
        }
        double avg = calculateAverage(index);
        System.out.println("\nAverage: " + avg + " (" + getLetterGrade(avg) + ")\n");
    }
}