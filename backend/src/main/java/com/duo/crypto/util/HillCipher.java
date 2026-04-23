package com.duo.crypto.util;

public class HillCipher {

    public static String encrypt(String text, String key) {
        int[][] matrix = parse2x2Key(key);
        String clean = text.toUpperCase().replaceAll("[^A-Z]", "");

        if (clean.length() % 2 != 0) {
            clean += "X";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < clean.length(); i += 2) {
            int x1 = clean.charAt(i) - 'A';
            int x2 = clean.charAt(i + 1) - 'A';

            int y1 = (matrix[0][0] * x1 + matrix[0][1] * x2) % 26;
            int y2 = (matrix[1][0] * x1 + matrix[1][1] * x2) % 26;

            sb.append((char) ('A' + y1));
            sb.append((char) ('A' + y2));
        }

        return sb.toString();
    }

    public static String decrypt(String text, String key) {
        int[][] matrix = parse2x2Key(key);

        int det = (matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]) % 26;
        if (det < 0) det += 26;

        int detInv = modInverse(det, 26);

        int[][] inv = new int[2][2];
        inv[0][0] = (matrix[1][1] * detInv) % 26;
        inv[0][1] = ((-matrix[0][1] + 26) * detInv) % 26;
        inv[1][0] = ((-matrix[1][0] + 26) * detInv) % 26;
        inv[1][1] = (matrix[0][0] * detInv) % 26;

        String clean = text.toUpperCase().replaceAll("[^A-Z]", "");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < clean.length(); i += 2) {
            int x1 = clean.charAt(i) - 'A';
            int x2 = clean.charAt(i + 1) - 'A';

            int y1 = (inv[0][0] * x1 + inv[0][1] * x2) % 26;
            int y2 = (inv[1][0] * x1 + inv[1][1] * x2) % 26;

            sb.append((char) ('A' + y1));
            sb.append((char) ('A' + y2));
        }

        return sb.toString();
    }

    private static int[][] parse2x2Key(String key) {
        String[] parts = key.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Hill key format must be: a,b,c,d");
        }

        int[][] m = {
                {Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim())},
                {Integer.parseInt(parts[2].trim()), Integer.parseInt(parts[3].trim())}
        };

        int det = (m[0][0] * m[1][1] - m[0][1] * m[1][0]) % 26;
        if (det < 0) det += 26;

        if (gcd(det, 26) != 1) {
            throw new IllegalArgumentException("Hill key matrix is not invertible modulo 26");
        }

        return m;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    private static int modInverse(int a, int m) {
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) return x;
        }
        throw new IllegalArgumentException("No modular inverse");
    }
}