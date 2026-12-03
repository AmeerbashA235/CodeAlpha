import java.util.Scanner; 
public class VernamCipher
{
public static String encryptToHex(String plaintext, String key) { if (plaintext.length() != key.length()) {
throw new IllegalArgumentException("Key length must be equal to plaintext length.");
}
StringBuilder ciphertext = new StringBuilder(); for (int i = 0; i < plaintext.length(); i++) {
char p = plaintext.charAt(i); char k
= key.charAt(i);
int c = p ^ k; // XOR operation ciphertext.append(String.format("%02X", c)); // Convert to hex
}
return ciphertext.toString();
}
public static String decryptFromHex(String hexCiphertext, String key) { if (hexCiphertext.length() / 2 != key.length()) {b
throw new IllegalArgumentException("Key length must be equal to ciphertext length.");
}
StringBuilder plaintext = new StringBuilder(); for (int i = 0; i < key.length(); i++) {
int c = Integer.parseInt(hexCiphertext.substring(2 * i, 2 * i + 2), 16); char k = key.charAt(i);
char p = (char) (c ^ k); plaintext.append(p);
}
return plaintext.toString();
}
public static void main(String[] args) {
 
Scanner scanner = new Scanner(System.in); System.out.print("Enter plaintext: "); String plaintext = scanner.nextLine();
System.out.print("Enter key (must be the same length as plaintext): "); String key = scanner.nextLine();
if (plaintext.length() != key.length()) {
System.out.println("Error: The length of the key must be equal to the length of the plaintext."); scanner.close();
return;
}
String encrypted = encryptToHex(plaintext, key); System.out.println("Encrypted (Hex): " + encrypted); String decrypted = decryptFromHex(encrypted, key); System.out.println("Decrypted: " + decrypted); scanner.close();
}
}
