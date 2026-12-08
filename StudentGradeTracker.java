
import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double calculateAverage() {
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return (double) sum / marks.length;
    }

    int getHighestMarks() {
        int highest = marks[0];

        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    int getLowestMarks() {
        int lowest = marks[0];

        for (int mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    String getGrade() {
        double avg = calculateAverage();

        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    String getStatus() {
        for (int mark : marks) {
            if (mark < 33) {
                return "Fail";
            }
        }
        return "Pass";
    }

    void displayDetails() {
        System.out.println("\nStudent Name: " + name);
        System.out.print("Marks: ");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println("\nAverage: " + calculateAverage());
        System.out.println("Highest Marks: " + getHighestMarks());
        System.out.println("Lowest Marks: " + getLowestMarks());
        System.out.println("Grade: " + getGrade());
        System.out.println("Status: " + getStatus());
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Total Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    int[] marks = new int[3];

                    for (int i = 0; i < 3; i++) {
                        while (true) {
                            System.out.print("Enter marks for Subject "
                                    + (i + 1) + ": ");

                            int mark = sc.nextInt();

                            if (mark >= 0 && mark <= 100) {
                                marks[i] = mark;
                                break;
                            } else {
                                System.out.println(
                                    "Invalid marks! Enter between 0 and 100.");
                            }
                        }
                    }

                    sc.nextLine();

                    students.add(new Student(name, marks));

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            s.displayDetails();
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to search: ");
                    String searchName = sc.nextLine();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(searchName)) {
                            s.displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Total Students: " + students.size());
                    break;

                case 5:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
