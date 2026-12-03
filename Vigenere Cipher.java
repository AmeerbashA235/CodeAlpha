import java.util.Scanner; public class Vigenere Cipher {
public static String encrypt(String plaintext, String keyword) { StringBuilder ciphertext = new StringBuilder();
plaintext = plaintext.toUpperCase().replaceAll("[^A-Z]", ""); keyword = keyword.toUpperCase().replaceAll("[^A-Z]", ""); int keywordIndex = 0;
for (char c : plaintext.toCharArray()) { if (Character.isLetter(c)) {
PSVPEC/IT/III/V/22CS593 – CRYPTOGRAPHY AND NETWORK SECURITY
 
char k = keyword.charAt(keywordIndex % keyword.length()); char encryptedChar = (char) ((c + k - 2 * 'A') % 26 + 'A'); ciphertext.append(encryptedChar); keywordIndex++;
} else { ciphertext.append(c);
}
}
return ciphertext.toString();
}
public static String decrypt(String ciphertext, String keyword) { StringBuilder plaintext = new StringBuilder();
ciphertext = ciphertext.toUpperCase().replaceAll("[^A-Z]", ""); keyword = keyword.toUpperCase().replaceAll("[^A-Z]", ""); int keywordIndex = 0;
for (char c : ciphertext.toCharArray()) { if (Character.isLetter(c)) {
char k = keyword.charAt(keywordIndex % keyword.length()); char decryptedChar = (char) ((c - k + 26) % 26 + 'A');
plaintext.append(decryptedChar); keywordIndex++;
} else { plaintext.append(c);
}
}
return plaintext.toString();
}
public static void main(String[] args) { Scanner scanner = new Scanner(System.in); System.out.print("Enter plaintext: "); String plaintext =
 
scanner.nextLine(); System.out.print("Enter keyword: ");
String keyword = scanner.nextLine();
String encrypted = encrypt(plaintext, keyword); System.out.println("Encrypted: " + encrypted); String decrypted = decrypt(encrypted, keyword); System.out.println("Decrypted: " + decrypted); scanner.close();
}
}
