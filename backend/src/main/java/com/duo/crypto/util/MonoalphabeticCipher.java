package com.duo.crypto.util;

public class MonoalphabeticCipher {

    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encrypt(String text, String key) {
        String map = normalizeKey(key);
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                boolean upper = Character.isUpperCase(c);
                int idx = Character.toUpperCase(c) - 'A';
                char mapped = map.charAt(idx);
                sb.append(upper ? mapped : Character.toLowerCase(mapped));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    public static String decrypt(String text, String key) {
        String map = normalizeKey(key);
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                boolean upper = Character.isUpperCase(c);
                int idx = map.indexOf(Character.toUpperCase(c));
                if (idx == -1) throw new IllegalArgumentException("Invalid cipher text for this key");
                char mapped = ALPHABET.charAt(idx);
                sb.append(upper ? mapped : Character.toLowerCase(mapped));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    private static String normalizeKey(String key) {
        String k = key.toUpperCase().replaceAll("[^A-Z]", "");
        if (k.length() != 26) {
            throw new IllegalArgumentException("Monoalphabetic key must have exactly 26 letters");
        }

        for (char c : ALPHABET.toCharArray()) {
            if (k.indexOf(c) < 0) {
                throw new IllegalArgumentException("Key must contain all letters A-Z without missing letters");
            }
        }

        return k;
    }
}