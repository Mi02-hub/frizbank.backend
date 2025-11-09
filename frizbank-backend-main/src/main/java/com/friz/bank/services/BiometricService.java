package com.friz.bank.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.friz.bank.models.BiometricTemplate;
import com.friz.bank.repository.BiometricTemplateRepository;
import com.friz.bank.utils.CryptoUtils;

@Service
public class BiometricService {

    @Autowired
    private BiometricTemplateRepository repo;

    
    private final byte[] encryptionKey = java.util.Base64.getDecoder()
        .decode("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="); // exemplo (32 bytes base64)

    @Transactional
    public void enroll(Long userId, float[] embedding, String modelVersion, String deviceId, Double quality) throws Exception {
        byte[] plain = CryptoUtils.floatsToBytes(embedding);
        byte[] encrypted = CryptoUtils.encryptAesGcm(encryptionKey, plain);

        BiometricTemplate t = new BiometricTemplate();
        t.setUserId(userId);
        t.setModelVersion(modelVersion);
        t.setDeviceId(deviceId);
        t.setTemplateEnc(encrypted);
        t.setQualityScore(quality);
        repo.save(t);
    }

 
	public boolean verify(Long userId, float[] probeEmbedding, double threshold) throws Exception {
        List<BiometricTemplate> templates = repo.findByUserId(userId);
        if (templates == null || templates.isEmpty()) return false;

        for (BiometricTemplate t : templates) {
            if (Boolean.TRUE.equals(t.getRevoked())) continue;
            byte[] decrypted = CryptoUtils.decryptAesGcm(encryptionKey, t.getTemplateEnc());
            float[] templateVec = CryptoUtils.bytesToFloats(decrypted);

            double score = cosineSimilarity(templateVec, probeEmbedding);
            if (score >= threshold) { // aqui score = cosine similarity (1.0 é idêntico)
                return true;
            }
        }
        return false;
    }

    private double cosineSimilarity(float[] a, float[] b) {
        if (a.length != b.length) throw new IllegalArgumentException("Dimensões diferentes");
        double dot = 0, na = 0, nb = 0;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
            na += a[i] * a[i];
            nb += b[i] * b[i];
        }
        if (na == 0 || nb == 0) return 0;
        return dot / (Math.sqrt(na) * Math.sqrt(nb));
    }
}
