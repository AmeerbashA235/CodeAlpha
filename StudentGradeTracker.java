
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks (0-100): ");
            int marks = sc.nextInt();
            sc.nextLine();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter again.");
                i--;
                continue;
            }

            students.add(new Student(name, marks));
        }

        
        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student s : students) {

            System.out.println("Name: " + s.name +
                               " | Marks: " + s.marks);

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
            }
        }

        double average = (double) total / students.size();

    
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total Students : " + students.size());
        System.out.println("Total Marks    : " + total);
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest);
        System.out.println("Lowest Marks   : " + lowest);

        sc.close();
    }
}
