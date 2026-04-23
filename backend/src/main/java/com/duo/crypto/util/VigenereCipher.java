package com.duo.crypto.util;

public class VigenereCipher {

    public static String encrypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return process(text, key, false);
    }

    private static String process(String text, String key, boolean encrypt) {
        String cleanKey = key.toUpperCase().replaceAll("[^A-Z]", "");
        if (cleanKey.isEmpty()) return text;

        StringBuilder result = new StringBuilder();
        int j = 0;

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                boolean upper = Character.isUpperCase(c);
                int base = upper ? 'A' : 'a';
                int shift = cleanKey.charAt(j % cleanKey.length()) - 'A';
                int offset = c - base;
                int value = encrypt ? (offset + shift) % 26 : (offset - shift + 26) % 26;
                result.append((char) (base + value));
                j++;
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}