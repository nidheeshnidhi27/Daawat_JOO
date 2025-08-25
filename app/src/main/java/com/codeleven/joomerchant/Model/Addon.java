package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Addon implements Serializable {

    @SerializedName("ad_name")
    @Expose
    private String adName;
    @SerializedName("ad_qty")
    @Expose
    private String adQty;
    @SerializedName("ad_price")
    @Expose
    private String adPrice;

    public String getAdName() {
        return adName;
    }

    public void setAdName(String adName) {
        this.adName = adName;
    }

    public String getAdQty() {
        return adQty;
    }

    public void setAdQty(String adQty) {
        this.adQty = adQty;
    }

    public String getAdPrice() {
        return adPrice;
    }

    public void setAdPrice(String adPrice) {
        this.adPrice = adPrice;
    }
}
