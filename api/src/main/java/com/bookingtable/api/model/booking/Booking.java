package com.bookingtable.api.model.booking;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.util.UUID;

/**
 * A customer's claim on a table or table combination for a party size and period, with its lifecycle status.
 */
@Entity
@Table(name = "bookings")
public class Booking {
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
    private long customerId;
    private Long combinationId;
    @Enumerated(EnumType.STRING)
    private BookingSource source;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private int partySize;
    private Instant startsAt;
    private Instant endsAt;
    private Instant blockedUntil;
    private String guestFirstName;
    private String guestLastName;
    @Column(columnDefinition = "citext")
    private String guestEmail;
    private String guestPhone;
    private String notes;
    private int rescheduleCount;
    private Instant holdExpiresAt;
    private Instant verifiedAt;
    private Instant reminderSentAt;
    private Instant confirmedAt;
    private Instant checkedInAt;
    private Instant cancelledAt;
    private String cancelReasonCode;
    private String cancelReasonText;
    private Long createdByUserId;
    @Version
    private int version;

    protected Booking() {
    }

    public Booking(long id,
                   Instant createdAt,
                   Instant updatedAt,
                   UUID uuid,
                   long restaurantId,
                   long customerId,
                   Long combinationId,
                   BookingSource source,
                   BookingStatus status,
                   int partySize,
                   Instant startsAt,
                   Instant endsAt,
                   Instant blockedUntil,
                   String guestFirstName,
                   String guestLastName,
                   String guestEmail,
                   String guestPhone,
                   String notes,
                   int rescheduleCount,
                   Instant holdExpiresAt,
                   Instant verifiedAt,
                   Instant reminderSentAt,
                   Instant confirmedAt,
                   Instant checkedInAt,
                   Instant cancelledAt,
                   String cancelReasonCode,
                   String cancelReasonText,
                   Long createdByUserId,
                   int version) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.uuid = uuid;
        this.restaurantId = restaurantId;
        this.customerId = customerId;
        this.combinationId = combinationId;
        this.source = source;
        this.status = status;
        this.partySize = partySize;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.blockedUntil = blockedUntil;
        this.guestFirstName = guestFirstName;
        this.guestLastName = guestLastName;
        this.guestEmail = guestEmail;
        this.guestPhone = guestPhone;
        this.notes = notes;
        this.rescheduleCount = rescheduleCount;
        this.holdExpiresAt = holdExpiresAt;
        this.verifiedAt = verifiedAt;
        this.reminderSentAt = reminderSentAt;
        this.confirmedAt = confirmedAt;
        this.checkedInAt = checkedInAt;
        this.cancelledAt = cancelledAt;
        this.cancelReasonCode = cancelReasonCode;
        this.cancelReasonText = cancelReasonText;
        this.createdByUserId = createdByUserId;
        this.version = version;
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

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public Long getCombinationId() {
        return combinationId;
    }

    public void setCombinationId(Long combinationId) {
        this.combinationId = combinationId;
    }

    public BookingSource getSource() {
        return source;
    }

    public void setSource(BookingSource source) {
        this.source = source;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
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

    public Instant getBlockedUntil() {
        return blockedUntil;
    }

    public void setBlockedUntil(Instant blockedUntil) {
        this.blockedUntil = blockedUntil;
    }

    public String getGuestFirstName() {
        return guestFirstName;
    }

    public void setGuestFirstName(String guestFirstName) {
        this.guestFirstName = guestFirstName;
    }

    public String getGuestLastName() {
        return guestLastName;
    }

    public void setGuestLastName(String guestLastName) {
        this.guestLastName = guestLastName;
    }

    public String getGuestEmail() {
        return guestEmail;
    }

    public void setGuestEmail(String guestEmail) {
        this.guestEmail = guestEmail;
    }

    public String getGuestPhone() {
        return guestPhone;
    }

    public void setGuestPhone(String guestPhone) {
        this.guestPhone = guestPhone;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getRescheduleCount() {
        return rescheduleCount;
    }

    public void setRescheduleCount(int rescheduleCount) {
        this.rescheduleCount = rescheduleCount;
    }

    public Instant getHoldExpiresAt() {
        return holdExpiresAt;
    }

    public void setHoldExpiresAt(Instant holdExpiresAt) {
        this.holdExpiresAt = holdExpiresAt;
    }

    public Instant getVerifiedAt() {
        return verifiedAt;
    }

    public void setVerifiedAt(Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
    }

    public Instant getReminderSentAt() {
        return reminderSentAt;
    }

    public void setReminderSentAt(Instant reminderSentAt) {
        this.reminderSentAt = reminderSentAt;
    }

    public Instant getConfirmedAt() {
        return confirmedAt;
    }

    public void setConfirmedAt(Instant confirmedAt) {
        this.confirmedAt = confirmedAt;
    }

    public Instant getCheckedInAt() {
        return checkedInAt;
    }

    public void setCheckedInAt(Instant checkedInAt) {
        this.checkedInAt = checkedInAt;
    }

    public Instant getCancelledAt() {
        return cancelledAt;
    }

    public void setCancelledAt(Instant cancelledAt) {
        this.cancelledAt = cancelledAt;
    }

    public String getCancelReasonCode() {
        return cancelReasonCode;
    }

    public void setCancelReasonCode(String cancelReasonCode) {
        this.cancelReasonCode = cancelReasonCode;
    }

    public String getCancelReasonText() {
        return cancelReasonText;
    }

    public void setCancelReasonText(String cancelReasonText) {
        this.cancelReasonText = cancelReasonText;
    }

    public Long getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(Long createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }
}
