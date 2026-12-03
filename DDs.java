import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class DDs {

    public static void main(String[] args) throws Exception {

        String text = "HELLO";

        String key1 = "12345678";
        String key2 = "ABCDEFGH";

        SecretKey k1 = new SecretKeySpec(key1.getBytes(), "DES");
        SecretKey k2 = new SecretKeySpec(key2.getBytes(), "DES");

        // First DES encryption
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, k1);
        byte[] step1 = cipher.doFinal(text.getBytes());

        System.out.println("After DES-1: " +
                Base64.getEncoder().encodeToString(step1));

        // Second DES encryption
        cipher.init(Cipher.ENCRYPT_MODE, k2);
        byte[] encrypted = cipher.doFinal(step1);

        System.out.println("After DES-2: " +
                Base64.getEncoder().encodeToString(encrypted));

        // Decryption - reverse order
        cipher.init(Cipher.DECRYPT_MODE, k2);
        byte[] step2 = cipher.doFinal(encrypted);

        cipher.init(Cipher.DECRYPT_MODE, k1);
        byte[] decrypted = cipher.doFinal(step2);

        System.out.println("Original  : " + text);
        System.out.println("Decrypted : " + new String(decrypted));
    }
}