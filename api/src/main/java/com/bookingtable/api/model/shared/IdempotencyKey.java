package com.bookingtable.api.model.shared;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * The stored response to a request, returned again when the client retries with the same key.
 */
@Entity
@Table(name = "idempotency_keys")
@IdClass(IdempotencyKey.Key.class)
public class IdempotencyKey {
    @Id
    private UUID key;
    @Id
    private String endpoint;
    private byte[] requestHash;
    @JdbcTypeCode(SqlTypes.SMALLINT)
    private int responseStatus;
    @JdbcTypeCode(SqlTypes.JSON)
    private String responseBody;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;

    public record Key(UUID key, String endpoint) implements Serializable {
    }

    protected IdempotencyKey() {
    }

    public IdempotencyKey(UUID key,
                          String endpoint,
                          byte[] requestHash,
                          int responseStatus,
                          String responseBody,
                          Instant createdAt) {
        this.key = key;
        this.endpoint = endpoint;
        this.requestHash = requestHash;
        this.responseStatus = responseStatus;
        this.responseBody = responseBody;
        this.createdAt = createdAt;
    }

    public UUID getKey() {
        return key;
    }

    public void setKey(UUID key) {
        this.key = key;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public byte[] getRequestHash() {
        return requestHash;
    }

    public void setRequestHash(byte[] requestHash) {
        this.requestHash = requestHash;
    }

    public int getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(int responseStatus) {
        this.responseStatus = responseStatus;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
