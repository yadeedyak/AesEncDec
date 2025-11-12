import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class AesEx1 {

    public static void main(String[] args) throws Exception {

        String text="";

        //generate aes key
        KeyGenerator keyGenerator=KeyGenerator.getInstance("AES");
        keyGenerator.init(128);

        SecretKey secretKey=keyGenerator.generateKey();

        //generate random IV
        byte[] iv=new byte[16];
        IvParameterSpec ivParameterSpec=new IvParameterSpec(iv);

        //encrypt
        Cipher cipher= Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE,secretKey,ivParameterSpec);
        byte[] encrypted=cipher.doFinal(text.getBytes());

        cipher.init(Cipher.DECRYPT_MODE,secretKey,ivParameterSpec);
        byte[] decrypted=cipher.doFinal(encrypted);

        System.out.println("text "+text);
        System.out.println("encrypted "+ Base64.getEncoder().encodeToString(encrypted));
        System.out.println("decrypted "+new String(decrypted));






    }
}
