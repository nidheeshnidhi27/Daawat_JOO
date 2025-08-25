package com.codeleven.joomerchant.Model;

import java.io.Serializable;

/**
 * Created by Codeleven on 8/2/2016.
 */
public class Order implements Serializable {

    private String restid;
    private String ordertype;
    private String ordernum;
    private String total;
    private String custname;
    private String custaddress;
    private String paymentstat;
    private String customerphnum;
    private String customercomments;
    private String custaddresss;
    private String postcode;
    private String city;
    private String ordertime;
    private String ordermerchtime;

    public Order() {

    }

    public String getrestid() {
        return restid;
    }

    public void setrestid(String restid) {
        this.restid = restid;
    }

    public String getordertype() {
        return ordertype;
    }

    public void setordertype(String ordertype) {
        this.ordertype = ordertype;
    }

    public String getordernum() {
        return ordernum;
    }

    public void setordernum(String ordernum) {
        this.ordernum = ordernum;
    }

    public String gettotal() {
        return total;
    }

    public void settotal(String total) {
        this.total = total;
    }

    public String getcustname() {
        return custname;
    }

    public void setcustname(String custname) {
        this.custname = custname;
    }

    public String getcustaddress() {
        return custaddress;
    }

    public void setcustaddress(String custaddress) {
        this.custaddress = custaddress;
    }

    public String getcustaddresss()
    {
        return custaddresss;
    }

    public void setcustaddresss(String custaddresss) {
        this.custaddresss = custaddresss;
    }

    public String getpostcode()
    {
        return postcode;
    }

    public void setpostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getcity()
    {
        return city;
    }

    public void setcity(String city) {
        this.city = city;
    }

    public String getordertime()
    {
        return ordertime;
    }

    public void setordertime(String ordertime) {
        this.ordertime = ordertime;
    }

    public String getpaymentstat() {
        return paymentstat;
    }

    public void setpaymentstat(String paymentstat) {
        this.paymentstat = paymentstat;
    }

    public String getcustomerphnum() {
        return customerphnum;
    }

    public void setcustomerphnum(String customerphnum) {
        this.customerphnum = customerphnum;
    }

    public String getcustomercomments() {
        return customercomments;
    }

    public void setcustomercomments(String customercomments) {
        this.customercomments = customercomments;
    }

    public String getordermerchtime() {
        return ordermerchtime;
    }

    public void setordermerchtime(String ordermerchtime) {
        this.ordermerchtime = ordermerchtime;
    }
}
