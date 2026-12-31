package com.bookingtable.api.model.floorplan;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.util.UUID;

/**
 * A named indoor or outdoor part of a restaurant that groups tables on the floor plan.
 */
@Entity
@Table(name = "dining_areas")
public class DiningArea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;
    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    private Instant updatedAt;
    @Generated
    @Column(updatable = false)
    private UUID uuid;
    private long restaurantId;
    private String name;
    @Column(name = "is_outdoor")
    private boolean outdoor;
    private int sortOrder;

    protected DiningArea() {
    }

    public DiningArea(long id,
                      Instant createdAt,
                      Instant updatedAt,
                      UUID uuid,
                      long restaurantId,
                      String name,
                      boolean outdoor,
                      int sortOrder) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.uuid = uuid;
        this.restaurantId = restaurantId;
        this.name = name;
        this.outdoor = outdoor;
        this.sortOrder = sortOrder;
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

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isOutdoor() {
        return outdoor;
    }

    public void setOutdoor(boolean outdoor) {
        this.outdoor = outdoor;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }
}
