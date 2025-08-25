package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class ordermodel  implements Serializable {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("data")
    @Expose
    private orderdatamodel data;
    @SerializedName("details")
    @Expose
    private List<orderdetailmodel> details = null;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public orderdatamodel getData() {
        return data;
    }

    public void setData(orderdatamodel data) {
        this.data = data;
    }

    public List<orderdetailmodel> getDetails() {
        return details;
    }

    public void setDetails(List<orderdetailmodel> details) {
        this.details = details;
    }

}