package com.duo.crypto.util;

import java.util.Arrays;
import java.util.Comparator;

public class RowTranspositionCipher {

    public static String encrypt(String text, String key) {
        int[] order = getOrder(key);
        int cols = key.length();
        int rows = (int) Math.ceil((double) text.length() / cols);
        char[][] grid = new char[rows][cols];

        int idx = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = idx < text.length() ? text.charAt(idx++) : 'X';
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < cols; k++) {
            int col = order[k];
            for (int i = 0; i < rows; i++) {
                sb.append(grid[i][col]);
            }
        }

        return sb.toString();
    }

    public static String decrypt(String cipher, String key) {
        int[] order = getOrder(key);
        int cols = key.length();
        int rows = cipher.length() / cols;
        char[][] grid = new char[rows][cols];

        int idx = 0;
        for (int k = 0; k < cols; k++) {
            int col = order[k];
            for (int i = 0; i < rows; i++) {
                grid[i][col] = cipher.charAt(idx++);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(grid[i][j]);
            }
        }

        return sb.toString().replaceAll("X+$", "");
    }

    private static int[] getOrder(String key) {
        Character[] chars = new Character[key.length()];
        for (int i = 0; i < key.length(); i++) {
            chars[i] = key.charAt(i);
        }

        Integer[] indexes = new Integer[key.length()];
        for (int i = 0; i < key.length(); i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, Comparator.comparingInt(i -> chars[i]));

        int[] order = new int[key.length()];
        for (int i = 0; i < indexes.length; i++) {
            order[i] = indexes[i];
        }

        return order;
    }
}