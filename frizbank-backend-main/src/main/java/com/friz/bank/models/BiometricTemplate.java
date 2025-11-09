package com.friz.bank.models;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "biometric_templates")
public class BiometricTemplate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "model_version")
	private String modelVersion;

	@Column(name = "device_id")
	private String deviceId;

	@Lob
	@Column(name = "template_enc", columnDefinition = "LONGBLOB")
	private byte[] templateEnc;

	@Column(name = "quality_score")
	private Double qualityScore;

	@Column(name = "enrolled_at")
	private Instant enrolledAt = Instant.now();

	private Boolean revoked = false;

	public BiometricTemplate() {

	}

	public BiometricTemplate(Long id, Long userId, String modelVersion, String deviceId, byte[] templateEnc,
			Double qualityScore, Instant enrolledAt, Boolean revoked) {

		this.id = id;
		this.userId = userId;
		this.modelVersion = modelVersion;
		this.deviceId = deviceId;
		this.templateEnc = templateEnc;
		this.qualityScore = qualityScore;
		this.enrolledAt = enrolledAt;
		this.revoked = revoked;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public byte[] getTemplateEnc() {
		return templateEnc;
	}

	public void setTemplateEnc(byte[] templateEnc) {
		this.templateEnc = templateEnc;
	}

	public Double getQualityScore() {
		return qualityScore;
	}

	public void setQualityScore(Double qualityScore) {
		this.qualityScore = qualityScore;
	}

	public Instant getEnrolledAt() {
		return enrolledAt;
	}

	public void setEnrolledAt(Instant enrolledAt) {
		this.enrolledAt = enrolledAt;
	}

	public Boolean getRevoked() {
		return revoked;
	}

	public void setRevoked(Boolean revoked) {
		this.revoked = revoked;
	}

}
