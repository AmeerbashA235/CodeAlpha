import java.util.Scanner;

public class Core {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a Name : ");
            int age = sc.nextInt();
            System.out.println("Age :" + age);
        }

    }
}