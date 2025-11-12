import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        String text="i am working too hard to get the job";

        //genearte key

        KeyGenerator keyGenerator =KeyGenerator.getInstance("AES");
        keyGenerator.init(192);

        SecretKey secretKey=keyGenerator.generateKey();


        // genearate random iv

        byte[] iv=new byte[16];

        IvParameterSpec ivParameterSpec=new IvParameterSpec(iv);

        // encrypt
        Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE,secretKey,ivParameterSpec);
        byte[] encrypt= cipher.doFinal(text.getBytes());
        // decrypt
        cipher.init(Cipher.DECRYPT_MODE,secretKey,ivParameterSpec);
        byte[] decrypted=cipher.doFinal(encrypt);
        System.out.println(text);
        System.out.println(new String(decrypted));


    }

}