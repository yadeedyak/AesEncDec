import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.*;
import java.util.Base64;

public class AesObjectExample {

    public static void main(String[] args) throws Exception {

        // Sample object to encrypt
        Employee emp = new Employee("Yadeedya", "Backend Developer", 50000);

        // Generate AES key
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(192);
        SecretKey secretKey = keyGenerator.generateKey();

        // Generate random IV
        byte[] iv = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);

        // Encrypt the object
        byte[] encryptedObject = encryptObject(emp, secretKey, ivParameterSpec);
        System.out.println("Encrypted (Base64): " + Base64.getEncoder().encodeToString(encryptedObject));

        // Decrypt the object
        Employee decryptedEmp = (Employee) decryptObject(encryptedObject, secretKey, ivParameterSpec);

        // Print results
        System.out.println("Original Object: " + emp);
        System.out.println("Decrypted Object: " + decryptedEmp);
    }

    // Encrypt any serializable object
    public static byte[] encryptObject(Serializable object, SecretKey key, IvParameterSpec iv)
            throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);

        // Serialize object
        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        ObjectOutputStream objectOut = new ObjectOutputStream(byteOut);
        objectOut.writeObject(object);
        objectOut.close();
        byte[] serializedData = byteOut.toByteArray();

        return cipher.doFinal(serializedData);
    }

    // Decrypt and deserialize object
    public static Object decryptObject(byte[] encryptedData, SecretKey key, IvParameterSpec iv)
            throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, key, iv);
        byte[] decryptedBytes = cipher.doFinal(encryptedData);

        // Deserialize object
        ByteArrayInputStream byteIn = new ByteArrayInputStream(decryptedBytes);
        ObjectInputStream objectIn = new ObjectInputStream(byteIn);
        Object obj = objectIn.readObject();
        objectIn.close();
        return obj;
    }

    // Simple class for testing
    static class Employee implements Serializable {
        private String name;
        private String role;
        private double salary;

        public Employee(String name, String role, double salary) {
            this.name = name;
            this.role = role;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Employee{name='" + name + "', role='" + role + "', salary=" + salary + "}";
        }
    }
}
