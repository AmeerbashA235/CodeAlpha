Vigenere Cipheimport java.util.Scanner; public class RailFenceCipher {
public static String encrypt(String text, int key) { char[] encrypted = new char[text.length()]; int index = 0;
for (int i = 0; i < key;
 
i++) { int j = i;
while (j < text.length()) { encrypted[index++] = text.charAt(j); j += 2 * (key - 1);
if (i != 0 && i != key - 1 && j - 2 * i < text.length()) { encrypted[index++] = text.charAt(j - 2 * i);
}
}
}
return new String(encrypted);
}
public static String decrypt(String cipherText, int key) { char[] decrypted = new char[cipherText.length()]; int index = 0;
for (int i = 0; i < key; i++) { int j = i;
while (j < cipherText.length()) {
decrypted[j] = cipherText.charAt(index++); j += 2 * (key - 1);
if (i != 0 && i != key - 1 && j - 2 * i < cipherText.length())
{ decrypted[j - 2 * i] = cipherText.charAt(index++);
}



}
}
return new String(decrypted);
}
public static void main(String[] args) { Scanner scanner = new Scanner(System.in); System.out.print("Enter plaintext: "); String plaintext = scanner.nextLine(); System.out.print("Enter key: ");
int key = scanner.nextInt();
 
String encrypted = encrypt(plaintext, key); System.out.println("Encrypted: " + encrypted); String decrypted = decrypt(encrypted, key); System.out.println("Decrypted: " + decrypted); scanner.close();
}
}
