import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class TripleDES {

    public static void main(String[] args) throws Exception {

        // Plaintext
        String plaintext = "HELLO WORLD";

        // 24-byte key for Triple DES
        String keyString = "123456789012345678901234";

        // Convert key into bytes
        byte[] keyBytes = keyString.getBytes();

        // Create Triple DES key
        SecretKey key = new SecretKeySpec(keyBytes, "DESede");

        // Create Cipher object
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");

        // Encryption
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encryptedText = cipher.doFinal(plaintext.getBytes());

        // Convert encrypted data to Base64
        String ciphertext =
                Base64.getEncoder().encodeToString(encryptedText);

        // Display encrypted text
        System.out.println("Plaintext  : " + plaintext);
        System.out.println("Ciphertext : " + ciphertext);

        // Decryption
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decryptedText = cipher.doFinal(
                Base64.getDecoder().decode(ciphertext)
        );

        // Display decrypted text
        System.out.println("Decrypted  : " +
                new String(decryptedText));
    }
}