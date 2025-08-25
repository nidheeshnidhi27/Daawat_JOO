package com.codeleven.joomerchant.Model;

public class popaddaon {
    public popaddaon() {

    }

    public String getAddoname() {
        return addoname;
    }

    public void setAddoname(String addoname) {
        this.addoname = addoname;
    }

    public String getAddonprice() {
        return addonprice;
    }

    public void setAddonprice(String addonprice) {
        this.addonprice = addonprice;
    }

    public String getAddonqty() {
        return addonqty;
    }

    public void setAddonqty(String addonqty) {
        this.addonqty = addonqty;
    }
    public popaddaon( String addoname, String addonprice, String addonqty) {
        this.addoname = addoname;
        this.addonprice = addonprice;
        this.addonqty = addonqty;

    }


    String addoname;
    String addonprice;
    String addonqty;
}
