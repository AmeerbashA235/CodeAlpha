
    import java.util.Scanner;

public class leapyear {

    public static void printLeapYear(int year) {
        boolean is_leap_year = false;

        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    is_leap_year = true;
                }
            } else {
                is_leap_year = true;
            }
        }

        if (is_leap_year) {
            System.out.println("Given year is a leap year");
        } else {
            System.out.println("Given year is not a leap year");
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a year: ");
            int year = sc.nextInt();
            
            printLeapYear(year);
        }
    }
}