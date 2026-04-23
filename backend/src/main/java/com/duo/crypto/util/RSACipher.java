package com.duo.crypto.util;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

public class RSACipher {

    public static String encrypt(String text, String ignored1, String ignored2) {
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            KeyPair pair = generator.generateKeyPair();

            PublicKey publicKey = pair.getPublic();
            PrivateKey privateKey = pair.getPrivate();

            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);

            byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));

            return "ENCRYPTED=" + Base64.getEncoder().encodeToString(encrypted)
                    + "\nPUBLIC=" + Base64.getEncoder().encodeToString(publicKey.getEncoded())
                    + "\nPRIVATE=" + Base64.getEncoder().encodeToString(privateKey.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException("RSA encrypt error: " + e.getMessage());
        }
    }

    public static String decrypt(String text, String privateKeyBase64, String ignored2) {
        try {
            byte[] privateBytes = Base64.getDecoder().decode(privateKeyBase64);

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(privateBytes));

            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, privateKey);

            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(text));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("RSA decrypt error: " + e.getMessage());
        }
    }
}   