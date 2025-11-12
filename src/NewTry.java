import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.nio.file.Files;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

class Student implements Serializable {

    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

public class NewTry {

    public static void main(String[] args) throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, InvalidKeyException, IllegalBlockSizeException,
            BadPaddingException, IOException, ClassNotFoundException {

        //text

//        String text="wdfghjfahfhoawehonfjkafhwaelnfh fasdkjbfawjl nwajlrshfoanskdjl";
        Student student=new Student(1,"K.Yadeedya");
        //key generation
        KeyGenerator keyGenerator=KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        SecretKey secretKey=keyGenerator.generateKey();
        //generate random iv
        byte[] iv=new byte[16];
        SecureRandom secureRandom=new SecureRandom();
        secureRandom.nextBytes(iv);
        IvParameterSpec ivParameterSpec=new IvParameterSpec(iv);

        byte[] bytes= NewTry.serialize(student);

        //encrypt
        Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE,secretKey,ivParameterSpec);
        byte[] encrypted=cipher.doFinal(bytes);

        //decrypt
        cipher.init(Cipher.DECRYPT_MODE,secretKey,ivParameterSpec);
        byte[] decrypted=cipher.doFinal(encrypted);

        Student student1= (Student) NewTry.deserialize(decrypted);
        System.out.println(student.toString());
        System.out.println(student1.toString());
        System.out.println(Base64.getEncoder().encodeToString(encrypted));
//        System.out.println(Arrays.toString(encrypted));
        System.out.println(secretKey.toString());
    }

    public static byte[] serialize(Object o) throws IOException {
        ByteArrayOutputStream bos=new ByteArrayOutputStream();
        ObjectOutputStream ous=new ObjectOutputStream(bos);
        ous.writeObject(o);
        ous.flush();
        return bos.toByteArray();
    }
    public static Object deserialize(byte[] arr) throws IOException, ClassNotFoundException {
        ByteArrayInputStream bis=new ByteArrayInputStream(arr);
        ObjectInputStream ois=new ObjectInputStream(bis);

        return ois.readObject() ;
    }


}
