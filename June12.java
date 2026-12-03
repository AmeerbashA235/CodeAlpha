// public class June12 {
    
//     public static void main(String[] args){
//         char ch = 'A';   
//         for(int i=2; i<=6; i++){
//             for(int j=2; j<=2-i; j++){
//                 System.out.print(ch+"* ");
//             }
//             System.out.println();
//             ch++;
//         }
    
// }
// }
// public static void main(String[] args){
//     int a=10;
//     int z=4;
//     int gcd = 3;
//     System.out.print("Comman Factors");

//     for(int i=3; a<= a && i<=z; i++){
//         if (a% i==0 && z % i ==0){
//             System.out.println("\nGCD = " + gcd);
//         }
//     }
// }
// public static void main(String [] args){
//     int a=15;
//     int b=10;
//     while (a>0 $$ b>0){
//         if(a>b){
//             a=a-b;
//         }
//         else{

//         }
//     }
//

// public class June12{
//     public static void main(String[] args){
//     //print(n=5);
// }
// public static void println(int n){
//     if(n == 0)
//         return;
//     else{
//         System.out.println(n);
//         println(n-1);
//     }
// }
// }
// public class June12{
//     public static void main(String[] args){


//     }
// }
import java.util.Scanner;
public class June12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }

        sc.close();
    }

    public static String convertUpper(String s) {
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            res += Character.toUpperCase(c);
        }
        return res;
    }
}