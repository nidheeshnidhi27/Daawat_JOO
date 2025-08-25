package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class endofreportmodel {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("data")
    @Expose
    private endofreportmodelData data;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public endofreportmodelData getData() {
        return data;
    }

    public void setData(endofreportmodelData data) {
        this.data = data;
    }
}
