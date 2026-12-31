package com.bookingtable.api.model.booking;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * A table occupied by a booking and the period it is blocked. The database uses it to prevent double booking.
 */
@Entity
@Table(name = "booking_tables")
@IdClass(BookingTable.Key.class)
public class BookingTable {
    @Id
    private long bookingId;
    @Id
    private long tableId;
    private long restaurantId;
    // PostgreSQL tstzrange literal; period and blocksTable are filled by database triggers
    @Column(insertable = false, updatable = false, columnDefinition = "tstzrange")
    private String period;
    @Column(insertable = false, updatable = false)
    private boolean blocksTable;

    public record Key(long bookingId, long tableId) implements Serializable {
    }

    protected BookingTable() {
    }

    public BookingTable(long bookingId,
                        long tableId,
                        long restaurantId,
                        String period,
                        boolean blocksTable) {
        this.bookingId = bookingId;
        this.tableId = tableId;
        this.restaurantId = restaurantId;
        this.period = period;
        this.blocksTable = blocksTable;
    }

    public long getBookingId() {
        return bookingId;
    }

    public void setBookingId(long bookingId) {
        this.bookingId = bookingId;
    }

    public long getTableId() {
        return tableId;
    }

    public void setTableId(long tableId) {
        this.tableId = tableId;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public boolean isBlocksTable() {
        return blocksTable;
    }

    public void setBlocksTable(boolean blocksTable) {
        this.blocksTable = blocksTable;
    }
}
