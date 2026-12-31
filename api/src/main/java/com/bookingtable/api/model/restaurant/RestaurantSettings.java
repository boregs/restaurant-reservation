package com.bookingtable.api.model.restaurant;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;

/**
 * Booking rules the Owner can adjust, such as duration, slot interval and lead time. One per restaurant.
 */
@Entity
@Table(name = "restaurant_settings")
public class RestaurantSettings {
    @Id
    private long restaurantId;
    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    private Instant updatedAt;
    private int bookingDurationMinutes;
    private int slotIntervalMinutes;
    private int turnoverBufferMinutes;
    private int minLeadTimeMinutes;
    private int maxAdvanceDays;
    private int maxPartySize;
    private int maxActiveBookingsPerCustomer;
    private int holdMinutes;
    private int reminderLeadMinutes;
    private int confirmationDeadlineMinutes;
    private int noShowGraceMinutes;
    private int checkInEarlyMinutes;
    @Version
    private int version;

    protected RestaurantSettings() {
    }

    public RestaurantSettings(long restaurantId,
                              Instant updatedAt,
                              int bookingDurationMinutes,
                              int slotIntervalMinutes,
                              int turnoverBufferMinutes,
                              int minLeadTimeMinutes,
                              int maxAdvanceDays,
                              int maxPartySize,
                              int maxActiveBookingsPerCustomer,
                              int holdMinutes,
                              int reminderLeadMinutes,
                              int confirmationDeadlineMinutes,
                              int noShowGraceMinutes,
                              int checkInEarlyMinutes,
                              int version) {
        this.restaurantId = restaurantId;
        this.updatedAt = updatedAt;
        this.bookingDurationMinutes = bookingDurationMinutes;
        this.slotIntervalMinutes = slotIntervalMinutes;
        this.turnoverBufferMinutes = turnoverBufferMinutes;
        this.minLeadTimeMinutes = minLeadTimeMinutes;
        this.maxAdvanceDays = maxAdvanceDays;
        this.maxPartySize = maxPartySize;
        this.maxActiveBookingsPerCustomer = maxActiveBookingsPerCustomer;
        this.holdMinutes = holdMinutes;
        this.reminderLeadMinutes = reminderLeadMinutes;
        this.confirmationDeadlineMinutes = confirmationDeadlineMinutes;
        this.noShowGraceMinutes = noShowGraceMinutes;
        this.checkInEarlyMinutes = checkInEarlyMinutes;
        this.version = version;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDurationMinutes() {
        return bookingDurationMinutes;
    }

    public void setBookingDurationMinutes(int bookingDurationMinutes) {
        this.bookingDurationMinutes = bookingDurationMinutes;
    }

    public int getSlotIntervalMinutes() {
        return slotIntervalMinutes;
    }

    public void setSlotIntervalMinutes(int slotIntervalMinutes) {
        this.slotIntervalMinutes = slotIntervalMinutes;
    }

    public int getTurnoverBufferMinutes() {
        return turnoverBufferMinutes;
    }

    public void setTurnoverBufferMinutes(int turnoverBufferMinutes) {
        this.turnoverBufferMinutes = turnoverBufferMinutes;
    }

    public int getMinLeadTimeMinutes() {
        return minLeadTimeMinutes;
    }

    public void setMinLeadTimeMinutes(int minLeadTimeMinutes) {
        this.minLeadTimeMinutes = minLeadTimeMinutes;
    }

    public int getMaxAdvanceDays() {
        return maxAdvanceDays;
    }

    public void setMaxAdvanceDays(int maxAdvanceDays) {
        this.maxAdvanceDays = maxAdvanceDays;
    }

    public int getMaxPartySize() {
        return maxPartySize;
    }

    public void setMaxPartySize(int maxPartySize) {
        this.maxPartySize = maxPartySize;
    }

    public int getMaxActiveBookingsPerCustomer() {
        return maxActiveBookingsPerCustomer;
    }

    public void setMaxActiveBookingsPerCustomer(int maxActiveBookingsPerCustomer) {
        this.maxActiveBookingsPerCustomer = maxActiveBookingsPerCustomer;
    }

    public int getHoldMinutes() {
        return holdMinutes;
    }

    public void setHoldMinutes(int holdMinutes) {
        this.holdMinutes = holdMinutes;
    }

    public int getReminderLeadMinutes() {
        return reminderLeadMinutes;
    }

    public void setReminderLeadMinutes(int reminderLeadMinutes) {
        this.reminderLeadMinutes = reminderLeadMinutes;
    }

    public int getConfirmationDeadlineMinutes() {
        return confirmationDeadlineMinutes;
    }

    public void setConfirmationDeadlineMinutes(int confirmationDeadlineMinutes) {
        this.confirmationDeadlineMinutes = confirmationDeadlineMinutes;
    }

    public int getNoShowGraceMinutes() {
        return noShowGraceMinutes;
    }

    public void setNoShowGraceMinutes(int noShowGraceMinutes) {
        this.noShowGraceMinutes = noShowGraceMinutes;
    }

    public int getCheckInEarlyMinutes() {
        return checkInEarlyMinutes;
    }

    public void setCheckInEarlyMinutes(int checkInEarlyMinutes) {
        this.checkInEarlyMinutes = checkInEarlyMinutes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }
}
