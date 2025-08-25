package com.codeleven.joomerchant.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class paynowdetailmodel {
    @SerializedName("orderid")
    @Expose
    private String orderid;
    @SerializedName("ordertime")
    @Expose
    private String ordertime;
    @SerializedName("transtype")
    @Expose
    private String transtype;
    @SerializedName("payment_type")
    @Expose
    private String paymentType;
    @SerializedName("memberid")
    @Expose
    private String memberid;
    @SerializedName("firstname")
    @Expose
    private String firstname;
    @SerializedName("total")
    @Expose
    private String total;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("instruction")
    @Expose
    private Object instruction;
    @SerializedName("tableno")
    @Expose
    private String tableno;
    @SerializedName("drinksamount")
    @Expose
    private String drinksamount;
    @SerializedName("foodamount")
    @Expose
    private String foodamount;
    @SerializedName("drinkstotal")
    @Expose
    private String drinkstotal;
    @SerializedName("foodtotal")
    @Expose
    private String foodtotal;
    @SerializedName("discount")
    @Expose
    private String discount;

    public String getDrinksdiscount() {
        return drinksdiscount;
    }

    public void setDrinksdiscount(String drinksdiscount) {
        this.drinksdiscount = drinksdiscount;
    }

    public String getFooddiscount() {
        return fooddiscount;
    }

    public void setFooddiscount(String fooddiscount) {
        this.fooddiscount = fooddiscount;
    }

    @SerializedName("drinksdiscount")
    @Expose
    private String drinksdiscount;

    @SerializedName("fooddiscount")
    @Expose
    private String fooddiscount;


    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getOrdertime() {
        return ordertime;
    }

    public void setOrdertime(String ordertime) {
        this.ordertime = ordertime;
    }

    public String getTranstype() {
        return transtype;
    }

    public void setTranstype(String transtype) {
        this.transtype = transtype;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getMemberid() {
        return memberid;
    }

    public void setMemberid(String memberid) {
        this.memberid = memberid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Object getInstruction() {
        return instruction;
    }

    public void setInstruction(Object instruction) {
        this.instruction = instruction;
    }

    public String getTableno() {
        return tableno;
    }

    public void setTableno(String tableno) {
        this.tableno = tableno;
    }

    public String getDrinksamount() {
        return drinksamount;
    }

    public void setDrinksamount(String drinksamount) {
        this.drinksamount = drinksamount;
    }

    public String getFoodamount() {
        return foodamount;
    }

    public void setFoodamount(String foodamount) {
        this.foodamount = foodamount;
    }

    public String getDrinkstotal() {
        return drinkstotal;
    }

    public void setDrinkstotal(String drinkstotal) {
        this.drinkstotal = drinkstotal;
    }

    public String getFoodtotal() {
        return foodtotal;
    }

    public void setFoodtotal(String foodtotal) {
        this.foodtotal = foodtotal;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

}
