package com.bookingtable.api.model.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;

import java.time.Instant;

/**
 * A hashed, single-use token for a staff invitation or password reset.
 */
@Entity
@Table(name = "user_action_tokens")
public class UserActionToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;
    private long userId;
    @Enumerated(EnumType.STRING)
    private UserActionTokenPurpose purpose;
    private byte[] tokenHash;
    private Instant expiresAt;
    private Instant consumedAt;

    protected UserActionToken() {
    }

    public UserActionToken(long id,
                           Instant createdAt,
                           long userId,
                           UserActionTokenPurpose purpose,
                           byte[] tokenHash,
                           Instant expiresAt,
                           Instant consumedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.userId = userId;
        this.purpose = purpose;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.consumedAt = consumedAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public UserActionTokenPurpose getPurpose() {
        return purpose;
    }

    public void setPurpose(UserActionTokenPurpose purpose) {
        this.purpose = purpose;
    }

    public byte[] getTokenHash() {
        return tokenHash;
    }

    public void setTokenHash(byte[] tokenHash) {
        this.tokenHash = tokenHash;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Instant getConsumedAt() {
        return consumedAt;
    }

    public void setConsumedAt(Instant consumedAt) {
        this.consumedAt = consumedAt;
    }
}
