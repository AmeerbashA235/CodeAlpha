// public class pramid{
//     public static void main(String[] args) {
//         int rows=6;
//         for(int i=1; i<=rows; i++){
//             for(int j=1; j<=rows-i; j++){
//                 System.out.print(" ");
//         }
//             for(int j=1; j<=(2*i); j++){
//                System.out.print("*");
//             }
//             System.out.println();
//         }   
//     }
// }
public class pramid{
    public static void main(String[] args) {
         char ch='A';
        for(int i=1; i<=4; i++){
            
            for(int j=1; j<=4-i; j++){
                System.out.print(" ");
        }
            for(int j=1; j<=i; j++){
               System.out.print(" "+ch);
                
            }
            System.out.println();
             ch++;
        }   
    }   
}
