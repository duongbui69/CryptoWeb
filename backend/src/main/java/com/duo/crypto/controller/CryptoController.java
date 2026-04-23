package com.duo.crypto.controller;

import com.duo.crypto.dto.CryptoRequest;
import com.duo.crypto.dto.CryptoResponse;
import com.duo.crypto.service.CryptoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CryptoController {

    private final CryptoService cryptoService;

    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    @GetMapping("/encrypt-test")
    public String encryptTest() {
        return cryptoService.decrypt(
                new CryptoRequest("caesar", "khoor", "3", ""));
    }

    @PostMapping("/encrypt")
    public ResponseEntity<CryptoResponse> encrypt(@RequestBody CryptoRequest request) {
        try {
            String result = cryptoService.encrypt(request);
            return ResponseEntity.ok(new CryptoResponse(result, "Encrypt success"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new CryptoResponse("", "Error: " + e.getMessage()));
        }
    }

    @PostMapping("/decrypt")
    public ResponseEntity<CryptoResponse> decrypt(@RequestBody CryptoRequest request) {
        try {
            String result = cryptoService.decrypt(request);
            return ResponseEntity.ok(new CryptoResponse(result, "Decrypt success"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new CryptoResponse("", "Error: " + e.getMessage()));
        }
    }
}