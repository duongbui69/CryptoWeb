package com.duo.crypto.util;

import java.util.LinkedHashSet;
import java.util.Set;

public class PlayfairCipher {

    public static String encrypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return process(text, key, false);
    }

    private static String process(String text, String key, boolean encrypt) {
        char[][] matrix = generateMatrix(key);
        String prepared = prepareText(text);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < prepared.length(); i += 2) {
            char a = prepared.charAt(i);
            char b = prepared.charAt(i + 1);

            int[] p1 = find(matrix, a);
            int[] p2 = find(matrix, b);

            if (p1[0] == p2[0]) {
                int shift = encrypt ? 1 : 4;
                result.append(matrix[p1[0]][(p1[1] + shift) % 5]);
                result.append(matrix[p2[0]][(p2[1] + shift) % 5]);
            } else if (p1[1] == p2[1]) {
                int shift = encrypt ? 1 : 4;
                result.append(matrix[(p1[0] + shift) % 5][p1[1]]);
                result.append(matrix[(p2[0] + shift) % 5][p2[1]]);
            } else {
                result.append(matrix[p1[0]][p2[1]]);
                result.append(matrix[p2[0]][p1[1]]);
            }
        }

        return result.toString();
    }

    private static char[][] generateMatrix(String key) {
        String cleaned = key.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I');

        Set<Character> set = new LinkedHashSet<>();
        for (char c : cleaned.toCharArray()) {
            set.add(c);
        }

        for (char c = 'A'; c <= 'Z'; c++) {
            if (c != 'J') {
                set.add(c);
            }
        }

        char[][] matrix = new char[5][5];
        int i = 0;
        for (char c : set) {
            matrix[i / 5][i % 5] = c;
            i++;
        }

        return matrix;
    }

    private static String prepareText(String text) {
        String t = text.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I');
        StringBuilder sb = new StringBuilder();

        int i = 0;
        while (i < t.length()) {
            char a = t.charAt(i);
            char b = (i + 1 < t.length()) ? t.charAt(i + 1) : 'X';

            sb.append(a);

            if (a == b) {
                sb.append('X');
                i++;
            } else {
                sb.append(b);
                i += 2;
            }
        }

        if (sb.length() % 2 != 0) {
            sb.append('X');
        }

        return sb.toString();
    }

    private static int[] find(char[][] matrix, char c) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrix[i][j] == c) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalArgumentException("Character not found: " + c);
    }
}