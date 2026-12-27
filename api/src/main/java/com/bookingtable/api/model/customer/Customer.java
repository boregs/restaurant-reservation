package com.bookingtable.api.model.customer;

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
 * A person who books, identified by email and shared by all restaurants. Has no password.
 */
@Entity
@Table(name = "customers")
public class Customer {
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
    @Column(columnDefinition = "citext")
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private Date emailVerifiedAt;
    private Date lastBookingAt;
    private Date anonymizedAt;

    protected Customer() {
    }

    public Customer(long id,
                    Date createdAt,
                    Date updatedAt,
                    UUID uuid,
                    String email,
                    String firstName,
                    String lastName,
                    String phone,
                    Date emailVerifiedAt,
                    Date lastBookingAt,
                    Date anonymizedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.uuid = uuid;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.emailVerifiedAt = emailVerifiedAt;
        this.lastBookingAt = lastBookingAt;
        this.anonymizedAt = anonymizedAt;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Date getEmailVerifiedAt() {
        return emailVerifiedAt;
    }

    public void setEmailVerifiedAt(Date emailVerifiedAt) {
        this.emailVerifiedAt = emailVerifiedAt;
    }

    public Date getLastBookingAt() {
        return lastBookingAt;
    }

    public void setLastBookingAt(Date lastBookingAt) {
        this.lastBookingAt = lastBookingAt;
    }

    public Date getAnonymizedAt() {
        return anonymizedAt;
    }

    public void setAnonymizedAt(Date anonymizedAt) {
        this.anonymizedAt = anonymizedAt;
    }
}
