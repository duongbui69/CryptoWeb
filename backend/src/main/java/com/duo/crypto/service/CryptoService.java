package com.duo.crypto.service;

import com.duo.crypto.dto.CryptoRequest;
import com.duo.crypto.util.*;
import org.springframework.stereotype.Service;

@Service
public class CryptoService {

    public String encrypt(CryptoRequest request) {
        String algorithm = normalize(request.getAlgorithm());
        String text = value(request.getText());
        String key = value(request.getKey());
        String key2 = value(request.getKey2());

        switch (algorithm) {
            case "caesar":
                return CaesarCipher.encrypt(text, Integer.parseInt(key));
            case "vigenere":
                return VigenereCipher.encrypt(text, key);
            case "affine":
                return AffineCipher.encrypt(text, Integer.parseInt(key), Integer.parseInt(key2));
            case "monoalphabetic":
                return MonoalphabeticCipher.encrypt(text, key);
            case "rowtransposition":
                return RowTranspositionCipher.encrypt(text, key);
            case "playfair":
                return PlayfairCipher.encrypt(text, key);
            case "hill":
                return HillCipher.encrypt(text, key);
            case "des":
                return DESCipher.encrypt(text, key);
            case "aes":
                return AESCipher.encrypt(text, key);
            case "rsa":
                return RSACipher.encrypt(text, key, key2);
            default:
                throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
        }
    }

    public String decrypt(CryptoRequest request) {
        String algorithm = normalize(request.getAlgorithm());
        String text = value(request.getText());
        String key = value(request.getKey());
        String key2 = value(request.getKey2());

        switch (algorithm) {
            case "caesar":
                return CaesarCipher.decrypt(text, Integer.parseInt(key));
            case "vigenere":
                return VigenereCipher.decrypt(text, key);
            case "affine":
                return AffineCipher.decrypt(text, Integer.parseInt(key), Integer.parseInt(key2));
            case "monoalphabetic":
                return MonoalphabeticCipher.decrypt(text, key);
            case "rowtransposition":
                return RowTranspositionCipher.decrypt(text, key);
            case "playfair":
                return PlayfairCipher.decrypt(text, key);
            case "hill":
                return HillCipher.decrypt(text, key);
            case "des":
                return DESCipher.decrypt(text, key);
            case "aes":
                return AESCipher.decrypt(text, key);
            case "rsa":
                return RSACipher.decrypt(text, key, key2);
            default:
                throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
        }
    }

    private String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase().replace(" ", "");
    }

    private String value(String s) {
        return s == null ? "" : s;
    }
}