import java.util.Arrays;
import java.util.Scanner;

public class StudentAttendanceMonitor {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        String[] studentID = new String[100];
        String[] studentName = new String[100];
        boolean[] attendance = new boolean[100];

        int totalStudents = 0;
        int choice;

        String sessionDate;

        System.out.println("STUDENT ATTENDANCE MONITOR");


        System.out.print("Enter Session Date (MM/DD/YYYY):  ");
        sessionDate = input.nextLine();

        System.out.print("Enter Number of Students:  ");
        totalStudents = input.nextInt();
        input.nextLine();

        for (int i = 0; i < totalStudents; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Student ID:  ");
            studentID[i] = input.nextLine();

            System.out.print("Enter Student Name:  ");
            studentName[i] = input.nextLine();
        }

        System.out.println("MARK ATTENDANCE ");

        for (int i = 0; i < totalStudents; i++) {

            System.out.println("\nStudent ID:  " + studentID[i]);
            System.out.println("Student Name:  " + studentName[i]);

            String status;

            do {
                System.out.print("Present or Absent (P/A):  ");
                status = input.nextLine();

                if (!status.equalsIgnoreCase("P") &&
                    !status.equalsIgnoreCase("A")) {
                    System.out.println("Invalid input! Try again.");
                }

            } while (!status.equalsIgnoreCase("P") &&
                     !status.equalsIgnoreCase("A"));

            attendance[i] = status.equalsIgnoreCase("P");
        }


        do {
            System.out.println("MAIN MENU");
            System.out.println("1. View Attendance");
            System.out.println("2. Correct Attendance");
            System.out.println("3. Session Summary");
            System.out.println("4. Exit");
            System.out.print("Enter Choice:  ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Session Date:  " + sessionDate);

                    System.out.printf("%-15s %-20s %-10s%n",
                            "Student ID",  "Name",  "Status");

                    for (int i = 0; i < totalStudents; i++) {

                        String status = attendance[i]
                                ? "Present" :  "Absent";

                        System.out.printf("%-15s %-20s %-10s%n",
                                studentID[i],
                                studentName[i],
                                status);
                    }

                    break;

                case 2:

                    System.out.print("\nEnter Student ID to Correct:  ");
                    String searchID = input.nextLine();

                    boolean found = false;

                    for (int i = 0; i < totalStudents; i++) {

                        if (studentID[i].equals(searchID)) {

                            System.out.println("Student:  " +
                                    studentName[i]);

                            System.out.print(
                                    "Enter New Status (P/A):  ");

                            String newStatus = input.nextLine();

                            if (newStatus.equalsIgnoreCase("P")) {
                                attendance[i] = true;
                                System.out.println(
                                        "Status changed to Present.");
                            } else if (newStatus.equalsIgnoreCase("A")) {
                                attendance[i] = false;
                                System.out.println(
                                        "Status changed to Absent.");
                            } else {
                                System.out.println("Invalid Status!");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student ID Not Found!");
                    }

                    break;

                case 3:

                    int present = 0;
                    int absent = 0;

                    for (int i = 0; i < totalStudents; i++) {

                        if (attendance[i]) {
                            present++;
                        } else {
                            absent++;
                        }
                    }

                    double percentage = 0;

                    if (totalStudents > 0) {
                        percentage =
                                (present * 100.0) / totalStudents;
                    }

                    System.out.println("           SESSION SUMMARY");

                    System.out.println("Session Date:  " + sessionDate);
                    System.out.println("Total Students:  " + totalStudents);
                    System.out.println("Present:  " + present);
                    System.out.println("Absent:  " + absent);

                    System.out.printf(
                            "Attendance Percentage:  %.2f%%%n",
                            percentage);

                    System.out.println("======================================");

                    break;

                case 4:

                    System.out.println(" END OF PROGRAM");
                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 4);

        input.close();
    }
}
