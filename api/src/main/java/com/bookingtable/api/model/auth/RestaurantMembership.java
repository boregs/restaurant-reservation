package com.bookingtable.api.model.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;

import java.io.Serializable;
import java.time.Instant;

/**
 * A staff user's role in a restaurant. A user may belong to several restaurants.
 */
@Entity
@Table(name = "restaurant_memberships")
@IdClass(RestaurantMembership.Key.class)
public class RestaurantMembership {
    @Id
    private long userId;
    @Id
    private long restaurantId;
    @Enumerated(EnumType.STRING)
    private MembershipRole role;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;

    public record Key(long userId, long restaurantId) implements Serializable {
    }

    protected RestaurantMembership() {
    }

    public RestaurantMembership(long userId,
                                long restaurantId,
                                MembershipRole role,
                                Instant createdAt) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.role = role;
        this.createdAt = createdAt;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public MembershipRole getRole() {
        return role;
    }

    public void setRole(MembershipRole role) {
        this.role = role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
