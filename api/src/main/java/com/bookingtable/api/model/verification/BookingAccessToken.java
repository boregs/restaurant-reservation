package com.bookingtable.api.model.verification;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;

import java.time.Instant;

/**
 * The hashed token behind the management link that lets a customer manage a booking without logging in.
 */
@Entity
@Table(name = "booking_access_tokens")
public class BookingAccessToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;
    private long bookingId;
    private byte[] tokenHash;
    private Instant expiresAt;
    private Instant revokedAt;

    protected BookingAccessToken() {
    }

    public BookingAccessToken(long id,
                              Instant createdAt,
                              long bookingId,
                              byte[] tokenHash,
                              Instant expiresAt,
                              Instant revokedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.bookingId = bookingId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.revokedAt = revokedAt;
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

    public long getBookingId() {
        return bookingId;
    }

    public void setBookingId(long bookingId) {
        this.bookingId = bookingId;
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

    public Instant getRevokedAt() {
        return revokedAt;
    }

    public void setRevokedAt(Instant revokedAt) {
        this.revokedAt = revokedAt;
    }
}
