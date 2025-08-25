package com.codeleven.joomerchant.Model;

public class url_model {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public url_model(int id, String baseurl, String username, String password) {
        this.id = id;
        this.baseurl = baseurl;
        this.username = username;
        this.password = password;
    }

    int id;

    String baseurl;
    String username;
    String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }



    public url_model() {

    }




    public String getBaseurl() {
        return baseurl;
    }

    public void setBaseurl(String baseurl) {
        this.baseurl = baseurl;
    }




}
