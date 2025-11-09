package com.friz.bank.dtos;

public class VerifyRequest {

    private Long userId;
    private String embeddingBase64;
    private float[] embeddingArray;
    private Double threshold = 0.85;

    public VerifyRequest() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmbeddingBase64() {
        return embeddingBase64;
    }

    public void setEmbeddingBase64(String embeddingBase64) {
        this.embeddingBase64 = embeddingBase64;
    }

    public float[] getEmbeddingArray() {
        return embeddingArray;
    }

    public void setEmbeddingArray(float[] embeddingArray) {
        this.embeddingArray = embeddingArray;
    }

    public Double getThreshold() {
        return threshold;
    }

    public void setThreshold(Double threshold) {
        this.threshold = threshold;
    }
}
