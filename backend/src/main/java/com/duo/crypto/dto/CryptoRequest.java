package com.duo.crypto.dto;

public class CryptoRequest {
    private String algorithm;
    private String text;
    private String key;
    private String key2;

    public CryptoRequest() {
    }

    public CryptoRequest(String algorithm, String text, String key, String key2) {
        this.algorithm = algorithm;
        this.text = text;
        this.key = key;
        this.key2 = key2;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getKey2() {
        return key2;
    }

    public void setKey2(String key2) {
        this.key2 = key2;
    }
}