package com.duo.crypto.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class DESCipher {

    public static String encrypt(String text, String key) {
        try {
            byte[] keyBytes = fixLength(key, 8).getBytes(StandardCharsets.UTF_8);
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "DES");

            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);

            byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("DES encrypt error: " + e.getMessage());
        }
    }

    public static String decrypt(String text, String key) {
        try {
            byte[] keyBytes = fixLength(key, 8).getBytes(StandardCharsets.UTF_8);
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "DES");

            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);

            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(text));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("DES decrypt error: " + e.getMessage());
        }
    }

    private static String fixLength(String key, int length) {
        if (key.length() >= length) {
            return key.substring(0, length);
        }
        return String.format("%-" + length + "s", key).replace(' ', '0');
    }
}