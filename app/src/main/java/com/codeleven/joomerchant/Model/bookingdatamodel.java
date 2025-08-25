package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class bookingdatamodel implements Serializable {

    @SerializedName("booking_id")
    @Expose
    private String bookingId;
    @SerializedName("number_guest")
    @Expose
    private String numberGuest;
    @SerializedName("date_booking")
    @Expose
    private String dateBooking;
    @SerializedName("booking_time")
    @Expose
    private String bookingTime;
    @SerializedName("booking_name")
    @Expose
    private String bookingName;
    @SerializedName("status")
    @Expose
    private String status;

    public int getExpired() {
        return expired;
    }

    public void setExpired(int expired) {
        this.expired = expired;
    }

    @SerializedName("expired")
    @Expose
    private int expired;

    public String getBook_type() {
        return book_type;
    }

    public void setBook_type(String book_type) {
        this.book_type = book_type;
    }

    @SerializedName("book_type")
    @Expose
    private String book_type;

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getNumberGuest() {
        return numberGuest;
    }

    public void setNumberGuest(String numberGuest) {
        this.numberGuest = numberGuest;
    }

    public String getDateBooking() {
        return dateBooking;
    }

    public void setDateBooking(String dateBooking) {
        this.dateBooking = dateBooking;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }

    public String getBookingName() {
        return bookingName;
    }

    public void setBookingName(String bookingName) {
        this.bookingName = bookingName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}