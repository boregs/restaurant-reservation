package com.bookingtable.api.model.audit;

import com.bookingtable.api.model.booking.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

/**
 * An immutable entry in a booking's history: what changed, who changed it and why.
 */
@Entity
@Table(name = "booking_events")
public class BookingEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Generated
    @Column(updatable = false)
    private Instant createdAt;
    private long bookingId;
    private String eventType;
    @Enumerated(EnumType.STRING)
    private BookingStatus fromStatus;
    @Enumerated(EnumType.STRING)
    private BookingStatus toStatus;
    @JdbcTypeCode(SqlTypes.JSON)
    private String changes;
    @Enumerated(EnumType.STRING)
    private ActorType actorType;
    private Long actorUserId;
    private String reason;

    protected BookingEvent() {
    }

    public BookingEvent(long id,
                        Instant createdAt,
                        long bookingId,
                        String eventType,
                        BookingStatus fromStatus,
                        BookingStatus toStatus,
                        String changes,
                        ActorType actorType,
                        Long actorUserId,
                        String reason) {
        this.id = id;
        this.createdAt = createdAt;
        this.bookingId = bookingId;
        this.eventType = eventType;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.changes = changes;
        this.actorType = actorType;
        this.actorUserId = actorUserId;
        this.reason = reason;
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

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public BookingStatus getFromStatus() {
        return fromStatus;
    }

    public void setFromStatus(BookingStatus fromStatus) {
        this.fromStatus = fromStatus;
    }

    public BookingStatus getToStatus() {
        return toStatus;
    }

    public void setToStatus(BookingStatus toStatus) {
        this.toStatus = toStatus;
    }

    public String getChanges() {
        return changes;
    }

    public void setChanges(String changes) {
        this.changes = changes;
    }

    public ActorType getActorType() {
        return actorType;
    }

    public void setActorType(ActorType actorType) {
        this.actorType = actorType;
    }

    public Long getActorUserId() {
        return actorUserId;
    }

    public void setActorUserId(Long actorUserId) {
        this.actorUserId = actorUserId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
