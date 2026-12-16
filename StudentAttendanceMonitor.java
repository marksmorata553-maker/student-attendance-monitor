import java.util.ArrayList;
import java.util.Scanner;

public class StudentAttendanceMonitor {

    static class Student {
        String id;
        String name;
        boolean present;

        Student(String id, String name) {
            this.id = id;
            this.name = name;
            this.present = false;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This cannot be blank.");
        }
    }

    static int readCount(String prompt) {
        while (true) {
            try {
                int n = Integer.parseInt(readText(prompt));
                if (n > 0) return n;
                System.out.println("Enter a whole number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number greater than 0.");
            }
        }
    }

    static String readChoice(String prompt, String a, String b) {
        while (true) {
            String value = readText(prompt).toUpperCase();
            if (value.equals(a) || value.equals(b)) return value;
            System.out.println("Please enter " + a + " or " + b + ".");
        }
    }

    static Student findStudent(String id) {
        for (Student s : students) {
            if (s.id.equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public static void main(String[] args) {

        System.out.println("   STUDENT ATTENDANCE MONITOR");

        String date = readText("Enter session date: ");
        int n = readCount("Enter number of students: ");

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            String id = readText("Enter Student ID: ");
            while (findStudent(id) != null) {
                System.out.println("That ID already exists.");
                id = readText("Enter Student ID: ");
            }

            String name = readText("Enter Student Name: ");

            students.add(new Student(id, name));
        }

        System.out.println("\n--- MARK ATTENDANCE ---");

        for (Student s : students) {
            System.out.println("\n" + s.name);
            s.present = readChoice("Present or Absent (P/A): ", "P", "A").equals("P");
        }

        String choice = readChoice("\nDo you want to correct attendance? (Y/N): ", "Y", "N");

        while (choice.equals("Y")) {
            Student s = findStudent(readText("Enter Student ID to correct: "));

            if (s == null) {
                System.out.println("Student ID not found!");
            } else {
                s.present = readChoice("Enter new status (P/A): ", "P", "A").equals("P");
                System.out.println("Attendance updated!");
            }

            choice = readChoice("\nCorrect another? (Y/N): ", "Y", "N");
        }

        System.out.println("       ATTENDANCE SHEET");
        System.out.println("Session Date: " + date);

        int present = 0;
        int absent = 0;

        for (Student s : students) {
            String status = s.present ? "Present" : "Absent";

            System.out.println(s.id + " | " + s.name + " | " + status);

            if (s.present) {
                present++;
            } else {
                absent++;
            }
        }

        double percentage = students.size() > 0
            ? (present * 100.0) / students.size()
            : 0;

        System.out.println("       SESSION SUMMARY");
        System.out.println("Total Students: " + students.size());
        System.out.println("Present: " + present);
        System.out.println("Absent: " + absent);
        System.out.printf("Attendance Percentage: %.2f%%\n", percentage);
        System.out.println("       END OF PROGRAM");
    }
}
