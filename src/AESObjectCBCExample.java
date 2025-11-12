import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.SecureRandom;
import java.util.Base64;

// 1️⃣ Example object class
class User implements Serializable {
    private String username;
    private String email;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', email='" + email + "'}";
    }
}

public class AESObjectCBCExample {

    // Serialize object to byte array
    public static byte[] serialize(Object obj) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream out = new ObjectOutputStream(bos);
        out.writeObject(obj);
        out.flush();
        return bos.toByteArray();
    }

    // Deserialize byte array back to object
    public static Object deserialize(byte[] bytes) throws IOException, ClassNotFoundException {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectInputStream in = new ObjectInputStream(bis);
        return in.readObject();
    }

    public static void main(String[] args) throws Exception {

        // 2️⃣ Generate AES key (128-bit)
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey secretKey = keyGen.generateKey();

        // 3️⃣ Create a random IV (16 bytes)
        byte[] iv = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        // 4️⃣ Create object to encrypt
        User user = new User("yadeedya", "yadeedya990880@gmail.com");
        System.out.println("Original Object: " + user);

        // 5️⃣ Serialize object
        byte[] serializedData = serialize(user);

        // 6️⃣ Encrypt serialized bytes
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);
        byte[] encrypted = cipher.doFinal(serializedData);

        String encryptedText = Base64.getEncoder().encodeToString(encrypted);
        String ivText = Base64.getEncoder().encodeToString(iv);

        System.out.println("\nEncrypted Object Data: " + encryptedText);
        System.out.println("IV (Base64): " + ivText);

        // 7️⃣ Decrypt using same key + IV
        Cipher decryptCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        decryptCipher.init(Cipher.DECRYPT_MODE, secretKey, new IvParameterSpec(Base64.getDecoder().decode(ivText)));

        byte[] decrypted = decryptCipher.doFinal(Base64.getDecoder().decode(encryptedText));

        // 8️⃣ Deserialize decrypted bytes
        User decryptedUser = (User) deserialize(decrypted);
        System.out.println("\nDecrypted Object: " + decryptedUser);
    }
}
