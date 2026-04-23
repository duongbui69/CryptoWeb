package com.duo.crypto.dto;

public class CryptoResponse {
    private String result;
    private String message;

    public CryptoResponse() {
    }

    public CryptoResponse(String result, String message) {
        this.result = result;
        this.message = message;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}