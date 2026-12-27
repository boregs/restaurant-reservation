package com.bookingtable.api.model.floorplan;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.util.Date;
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
    private Date createdAt;
    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    private Date updatedAt;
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
                      Date createdAt,
                      Date updatedAt,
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

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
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
