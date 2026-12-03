import java.util.Scanner;

public class reilalcipher {
    public static String encrypt(String text, int key) {
        if (key <= 1 || key >= text.length()) {
            return text;
        }

        char[] encrypted = new char[text.length()];
        int[] railIndex = new int[text.length()];
        int rail = 0;
        int direction = 1;

        for (int i = 0; i < text.length(); i++) {
            railIndex[i] = rail;
            if (rail == 0) {
                direction = 1;
            } else if (rail == key - 1) {
                direction = -1;
            }
            rail += direction;
        }

        int[] railCounts = new int[key];
        for (int i = 0; i < railIndex.length; i++) {
            railCounts[railIndex[i]]++;
        }

        int[] positions = new int[key];
        for (int i = 1; i < key; i++) {
            positions[i] = positions[i - 1] + railCounts[i - 1];
        }

        char[] result = new char[text.length()];
        for (int i = 0; i < railIndex.length; i++) {
            int currentRail = railIndex[i];
            result[positions[currentRail]++] = text.charAt(i);
        }

        for (int i = 0; i < key; i++) {
            int start = positions[i] - railCounts[i];
            for (int j = 0; j < railCounts[i]; j++) {
                encrypted[start + j] = text.charAt(start + j);
            }
        }

        return new String(result);
    }

    public static String decrypt(String cipherText, int key) {
        if (key <= 1 || key >= cipherText.length()) {
            return cipherText;
        }

        int[] pattern = new int[cipherText.length()];
        int rail = 0;
        int direction = 1;

        for (int i = 0; i < cipherText.length(); i++) {
            pattern[i] = rail;
            if (rail == 0) {
                direction = 1;
            } else if (rail == key - 1) {
                direction = -1;
            }
            rail += direction;
        }

        int[] railCounts = new int[key];
        for (int i = 0; i < pattern.length; i++) {
            railCounts[pattern[i]]++;
        }

        int[] positions = new int[key];
        for (int i = 1; i < key; i++) {
            positions[i] = positions[i - 1] + railCounts[i - 1];
        }

        char[] decrypted = new char[cipherText.length()];
        for (int i = 0; i < pattern.length; i++) {
            int currentRail = pattern[i];
            decrypted[positions[currentRail]++] = cipherText.charAt(i);
        }

        return new String(decrypted);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String plaintext = scanner.nextLine();
        System.out.print("Enter key: ");
        int key = scanner.nextInt()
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

        // Calculate total, average, highest and lowest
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

        // Display summary
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total Students : " + students.size());
        System.out.println("Total Marks    : " + total);
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest);
        System.out.println("Lowest Marks   : " + lowest);

        sc.close();
    }
}
;

        String encrypted = encrypt(plaintext, key);
        System.out.println("Encrypted: " + encrypted);
        String decrypted = decrypt(encrypted, key);
        System.out.println("Decrypted: " + decrypted);
        scanner.close();
    }
}
