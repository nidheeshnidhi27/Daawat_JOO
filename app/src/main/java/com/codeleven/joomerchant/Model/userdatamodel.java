package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class userdatamodel implements Serializable {

    @SerializedName("merchant_id")
    @Expose
    private String merchantId;
    @SerializedName("username")
    @Expose
    private String username;
    @SerializedName("restaurant_name")
    @Expose
    private String restaurantName;
    @SerializedName("restaurant_phone")
    @Expose
    private String restaurantPhone;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("b_permission")
    @Expose
    private String b_permission;
    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getRestaurantPhone() {
        return restaurantPhone;
    }

    public void setRestaurantPhone(String restaurantPhone) {
        this.restaurantPhone = restaurantPhone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getB_permission() {
        return b_permission;
    }

    public void setB_permission(String b_permission) {
        this.b_permission = b_permission;
    }
}