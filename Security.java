import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;


public class HardcodedCryptoKeyExample {
    public static void main(String[] args) throws Exception {
        // ❌ Hardcoded cryptographic key (BAD PRACTICE)
        String hardcodedKey = "1234567890123456"; // 16-byte AES key
        SecretKeySpec secretKey = new SecretKeySpec(hardcodedKey.getBytes(), "AES");

        // Encrypt data
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        String plaintext = "Sensitive Data";
        byte[] encrypted = cipher.doFinal(plaintext.getBytes());

        System.out.println("Encrypted Data: " + Base64.getEncoder().encodeToString(encrypted));
    }
}

public class InsecureCryptoExample {

    public static void main(String[] args) throws Exception {
        // Generate a secret key for AES encryption
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128); // 128-bit AES key
        SecretKey secretKey = keyGen.generateKey();

        // **Insecure IV** (hardcoded or predictable IV)
        byte[] iv = new byte[16];  // All zeros (not secure)
        Arrays.fill(iv, (byte) 0); // Filling with zeros
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        // Initialize Cipher
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

        System.out.println("Encryption initialized with an insecure IV.");
    }
}
public class Foo {
    void good() {
        SecureRandom random = new SecureRandom();
        byte iv[] = new byte[16];
        random.nextBytes(bytes);
    }

    void bad() {
        byte[] iv = new byte[] { 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, 00, };
    }

    void alsoBad() {
        byte[] iv = "secret iv in here".getBytes();
    }
}