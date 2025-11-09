package com.friz.bank.controllers;

import java.util.Base64;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.friz.bank.dtos.EnrollRequest;
import com.friz.bank.dtos.VerifyRequest;
import com.friz.bank.services.BiometricService;
import com.friz.bank.utils.CryptoUtils;

@RestController
@RequestMapping("/api/biometrics")
public class BiometricController {

    @Autowired
    private BiometricService biometricService;

    @PostMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestBody EnrollRequest req) throws Exception {
        float[] embedding = parseEmbedding(req.getEmbeddingBase64(), req.getEmbeddingArray());

        biometricService.enroll(
                req.getUserId(),
                embedding,
                req.getModelVersion(),
                req.getDeviceId(),
                req.getQuality()
        );

        return ResponseEntity.ok(Map.of("status", "enrolled"));
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody VerifyRequest req) throws Exception {
        float[] embedding = parseEmbedding(req.getEmbeddingBase64(), req.getEmbeddingArray());

        boolean ok = biometricService.verify(
                req.getUserId(),
                embedding,
                req.getThreshold()
        );

        return ResponseEntity.ok(Map.of("verified", ok));
    }

    private float[] parseEmbedding(String base64, float[] arr) {
        if (arr != null) {
            return arr;
        }
        if (base64 != null && !base64.isBlank()) {
            byte[] bytes = Base64.getDecoder().decode(base64);
            return CryptoUtils.bytesToFloats(bytes);
        }
        throw new IllegalArgumentException("Embedding não fornecido");
    }
}
