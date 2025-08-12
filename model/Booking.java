package model;

import java.time.LocalDateTime;

public class Booking {
    private int id;
    private int passengerId;
    private int flightId;
    private LocalDateTime bookingDate;
    private String bookingClass;

    public Booking() {}

    public Booking(int id, int passengerId, int flightId, LocalDateTime bookingDate, String bookingClass) {
        this.id = id;
        this.passengerId = passengerId;
        this.flightId = flightId;
        this.bookingDate = bookingDate;
        this.bookingClass = bookingClass;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getBookingClass() {
        return bookingClass;
    }

    public void setBookingClass(String bookingClass) {
        this.bookingClass = bookingClass;
    }
} 