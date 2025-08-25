package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class bookingdetaildatamodel implements Serializable {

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
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("mobile")
    @Expose
    private String mobile;
    @SerializedName("booking_notes")
    @Expose
    private String bookingNotes;
    @SerializedName("date_created")
    @Expose
    private String dateCreated;
    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("coupon_status")
    @Expose
    private String couponstatus;

    @SerializedName("coupon_count")
    @Expose
    private String couponcount;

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


    public String getCouponstatus() {
        return couponstatus;
    }

    public void setCouponstatus(String couponstatus) {
        this.couponstatus = couponstatus;
    }

    public String getCouponcount() {
        return couponcount;
    }

    public void setCouponcount(String couponcount) {
        this.couponcount = couponcount;
    }

    public String getCouponname() {
        return couponname;
    }

    public void setCouponname(String couponname) {
        this.couponname = couponname;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    @SerializedName("coupon_name")
    @Expose
    private String couponname;

    @SerializedName("total")
    @Expose
    private String total;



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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getBookingNotes() {
        return bookingNotes;
    }

    public void setBookingNotes(String bookingNotes) {
        this.bookingNotes = bookingNotes;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}