package com.example.icar.models.code;

import java.time.LocalDateTime;

public class Code {

    private int id;
    private int userId;
    private String code;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private Boolean used;

    // Default constructor
    public Code() {
    }

    // Constructor without ID (for creating new entries)
    public Code(int userId, String code, LocalDateTime expiresAt, Boolean used) {
        this.userId = userId;
        this.code = code;
        this.expiresAt = expiresAt;
        this.used = used;
    }

    // Full constructor
    public Code(int id, int userId, String code, LocalDateTime createdAt, LocalDateTime expiresAt, Boolean used) {
        this.id = id;
        this.userId = userId;
        this.code = code;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.used = used;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Boolean getUsed() {
        return used;
    }

    public void setUsed(Boolean used) {
        this.used = used;
    }

    @Override
    public String toString() {
        return "VerificationCode{" +
                "id=" + id +
                ", userId=" + userId +
                ", code='" + code + '\'' +
                ", createdAt=" + createdAt +
                ", expiresAt=" + expiresAt +
                ", used=" + used +
                '}';
    }
}