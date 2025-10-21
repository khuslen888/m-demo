package com.example.demo.utils;

import javax.crypto.Cipher;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSAUtil {

    private static final String ALGORITHM = "RSA/ECB/PKCS1Padding";

    // Encrypt with RSA public key and salt
    public static String encrypt(String plainText, String base64PublicKey, String salt) throws Exception {
        PublicKey publicKey = getPublicKey(base64PublicKey);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);

        String textWithSalt = plainText + salt;
        byte[] encryptedBytes = cipher.doFinal(textWithSalt.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // Decrypt with RSA private key and salt
    public static String decrypt(String cipherText, String base64PrivateKey, String salt) throws Exception {
        PrivateKey privateKey = getPrivateKey(base64PrivateKey);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, privateKey);

        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(cipherText));
        String decrypted = new String(decryptedBytes);

        return decrypted.substring(0, decrypted.length() - salt.length());
    }

    private static PublicKey getPublicKey(String base64PublicKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(base64PublicKey);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
        return KeyFactory.getInstance("RSA").generatePublic(spec);
    }

    private static PrivateKey getPrivateKey(String base64PrivateKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(base64PrivateKey);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }
}
