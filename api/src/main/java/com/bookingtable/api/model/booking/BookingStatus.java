package com.bookingtable.api.model.booking;

public enum BookingStatus {
    PENDING_VERIFICATION,
    BOOKED,
    CONFIRMED,
    COMPLETED,
    NO_SHOW,
    CANCELLED_BY_CUSTOMER,
    CANCELLED_BY_RESTAURANT,
    AUTO_CANCELLED
}
