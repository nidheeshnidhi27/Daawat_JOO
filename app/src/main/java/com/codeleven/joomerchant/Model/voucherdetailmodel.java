package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class voucherdetailmodel implements Serializable {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("data")
    @Expose
    private List<voucherdetaildatamodel> data = null;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<voucherdetaildatamodel> getData() {
        return data;
    }

    public void setData(List<voucherdetaildatamodel> data) {
        this.data = data;
    }
}
