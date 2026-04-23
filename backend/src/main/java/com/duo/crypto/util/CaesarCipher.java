package com.duo.crypto.util;    

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        return shiftText(text, shift);
    }

    public static String decrypt(String text, int shift) {
        return shiftText(text, -shift);
    }

    private static String shiftText(String text, int shift) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                int x = c - 'A';
                int y = (x + shift) % 26;
                if (y < 0) y += 26;
                sb.append((char) ('A' + y));
            } else if (Character.isLowerCase(c)) {
                int x = c - 'a';
                int y = (x + shift) % 26;
                if (y < 0) y += 26;
                sb.append((char) ('a' + y));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}