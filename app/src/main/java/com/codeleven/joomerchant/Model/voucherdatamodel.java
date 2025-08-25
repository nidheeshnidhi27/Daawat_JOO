package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class voucherdatamodel implements Serializable {

    @SerializedName("booking_id")
    @Expose
    private String bookingId;
    @SerializedName("date_created")
    @Expose
    private String dateCreated;
    @SerializedName("booking_name")
    @Expose
    private String bookingName;

    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("purchasecode")
    @Expose
    private String purchasecode;

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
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

    public String getPurchasecode() {
        return purchasecode;
    }

    public void setPurchasecode(String purchasecode) {
        this.purchasecode = purchasecode;
    }
}
