package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Paynowmodel {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("data")
    @Expose
    private paynowdetailmodel data;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public paynowdetailmodel getData() {
        return data;
    }

    public void setData(paynowdetailmodel data) {
        this.data = data;
    }

}
