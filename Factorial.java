import java.util.Scanner;

public class Factorial {

    // Recursive
    static long recursive(int n) {
        if (n == 0 || n == 1)
            return 1;

        return n * recursive(n - 1);
    }

    // Iterative
    static long iterative(int n) {
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        // Recursive execution time
        long start1 = System.nanoTime();

        long result1 = recursive(n);

        long end1 = System.nanoTime();

        // Iterative execution time
        long start2 = System.nanoTime();

        long result2 = iterative(n);

        long end2 = System.nanoTime();

        System.out.println("\nRecursive Factorial = " + result1);
        System.out.println("Recursive Time = " + (end1 - start1) + " nanoseconds");

        System.out.println("\nIterative Factorial = " + result2);
        System.out.println("Iterative Time = " + (end2 - start2) + " nanoseconds");
    }
}