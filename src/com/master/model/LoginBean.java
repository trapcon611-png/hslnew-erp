/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class LoginBean {
    private String username;
    private String date_time;
    private String password;
    private String invaliduser;
    private int uid;
    private String query;
    private String dealercode;
    private String lastlogin;

    public String getQuery() {
        return this.query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public int getUid() {
        return this.uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getInvaliduser() {
        return this.invaliduser;
    }

    public void setInvaliduser(String invaliduser) {
        this.invaliduser = invaliduser;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setDealercode(String dealercode) {
        this.dealercode = dealercode;
    }

    public String getDealercode() {
        return this.dealercode;
    }

    public void setLastlogin(String lastlogin) {
        this.lastlogin = lastlogin;
    }

    public String getLastlogin() {
        return this.lastlogin;
    }

    public String getDate_time() {
        return this.date_time;
    }

    public void setDate_time(String date_time) {
        this.date_time = date_time;
    }
}

