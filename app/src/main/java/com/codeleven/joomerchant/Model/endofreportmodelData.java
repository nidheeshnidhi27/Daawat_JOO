package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class endofreportmodelData {

    @SerializedName("totalcashorders")
    @Expose
    private String totalcashorders;
    @SerializedName("totalcardorders")
    @Expose
    private String totalcardorders;
    @SerializedName("totalorders")
    @Expose
    private String totalorders;
    @SerializedName("totalcash")
    @Expose
    private String totalcash;
    @SerializedName("totalcard")
    @Expose
    private String totalcard;
    @SerializedName("totalamount")
    @Expose
    private String totalamount;

    public String getTotalcashorders() {
        return totalcashorders;
    }

    public void setTotalcashorders(String totalcashorders) {
        this.totalcashorders = totalcashorders;
    }

    public String getTotalcardorders() {
        return totalcardorders;
    }

    public void setTotalcardorders(String totalcardorders) {
        this.totalcardorders = totalcardorders;
    }

    public String getTotalorders() {
        return totalorders;
    }

    public void setTotalorders(String totalorders) {
        this.totalorders = totalorders;
    }

    public String getTotalcash() {
        return totalcash;
    }

    public void setTotalcash(String totalcash) {
        this.totalcash = totalcash;
    }

    public String getTotalcard() {
        return totalcard;
    }

    public void setTotalcard(String totalcard) {
        this.totalcard = totalcard;
    }

    public String getTotalamount() {
        return totalamount;
    }

    public void setTotalamount(String totalamount) {
        this.totalamount = totalamount;
    }
}
