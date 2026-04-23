package com.duo.crypto.util;

public class AffineCipher {

    public static String encrypt(String text, int a, int b) {
        validateA(a);
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                int x = c - 'A';
                sb.append((char) ('A' + (a * x + b) % 26));
            } else if (Character.isLowerCase(c)) {
                int x = c - 'a';
                sb.append((char) ('a' + (a * x + b) % 26));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    public static String decrypt(String text, int a, int b) {
        validateA(a);
        int aInv = modInverse(a, 26);
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                int y = c - 'A';
                sb.append((char) ('A' + (aInv * (y - b + 26)) % 26));
            } else if (Character.isLowerCase(c)) {
                int y = c - 'a';
                sb.append((char) ('a' + (aInv * (y - b + 26)) % 26));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    private static void validateA(int a) {
        if (gcd(a, 26) != 1) {
            throw new IllegalArgumentException("a must be coprime with 26");
        }
    }

    private static int gcd(int x, int y) {
        while (y != 0) {
            int t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private static int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) return x;
        }
        throw new IllegalArgumentException("No modular inverse");
    }
}