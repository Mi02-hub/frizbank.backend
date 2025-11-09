package com.friz.bank.dtos;

public class EnrollRequest {

	private Long userId;
	private String embeddingBase64;
	private float[] embeddingArray;
	private String modelVersion;
	private String deviceId;
	private Double quality;

	public EnrollRequest() {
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

	public String getModelVersion() {
		return modelVersion;
	}

	public void setModelVersion(String modelVersion) {
		this.modelVersion = modelVersion;
	}

	public String getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	public Double getQuality() {
		return quality;
	}

	public void setQuality(Double quality) {
		this.quality = quality;
	}
}
