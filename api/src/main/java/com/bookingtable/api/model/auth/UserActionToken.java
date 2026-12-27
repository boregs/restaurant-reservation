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

import java.util.Date;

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
    private Date createdAt;
    private long userId;
    @Enumerated(EnumType.STRING)
    private UserActionTokenPurpose purpose;
    private byte[] tokenHash;
    private Date expiresAt;
    private Date consumedAt;

    protected UserActionToken() {
    }

    public UserActionToken(long id,
                           Date createdAt,
                           long userId,
                           UserActionTokenPurpose purpose,
                           byte[] tokenHash,
                           Date expiresAt,
                           Date consumedAt) {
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

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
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

    public Date getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Date expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Date getConsumedAt() {
        return consumedAt;
    }

    public void setConsumedAt(Date consumedAt) {
        this.consumedAt = consumedAt;
    }
}
