package com.bookingtable.api.model.restaurant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;

import java.time.Instant;
import java.util.UUID;

/**
 * A period in which a restaurant takes no bookings, such as a holiday.
 */
@Entity
@Table(name = "closures")
public class Closure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;
    @Generated
    @Column(updatable = false)
    private UUID uuid;
    private long restaurantId;
    private Instant startsAt;
    private Instant endsAt;
    private String reason;
    private long createdByUserId;

    protected Closure() {
    }

    public Closure(long id,
                   Instant createdAt,
                   UUID uuid,
                   long restaurantId,
                   Instant startsAt,
                   Instant endsAt,
                   String reason,
                   long createdByUserId) {
        this.id = id;
        this.createdAt = createdAt;
        this.uuid = uuid;
        this.restaurantId = restaurantId;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.reason = reason;
        this.createdByUserId = createdByUserId;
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

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Instant getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(Instant startsAt) {
        this.startsAt = startsAt;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(Instant endsAt) {
        this.endsAt = endsAt;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public long getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(long createdByUserId) {
        this.createdByUserId = createdByUserId;
    }
}
