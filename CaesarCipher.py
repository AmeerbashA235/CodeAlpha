import java.util.Scanner;

public class CaesarCipher {

    static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                ch = (char) ('A' + (ch - 'A' + shift) % 26);
            } 
            else if (Character.isLowerCase(ch)) {
                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            }

            result.append(ch);
        }

        return result.toString();
    }

    static String decrypt(String text, int shift) {
        return encrypt(text, 26 - shift);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter shift: ");
        int shift = sc.nextInt();

        String encrypted = encrypt(text, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        sc.close();
    }
}