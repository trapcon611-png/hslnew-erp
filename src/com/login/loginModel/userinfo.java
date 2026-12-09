/*
 * Decompiled with CFR 0.152.
 */
package com.login.loginModel;

public class userinfo {
    private int id;
    private String username;
    private String password;
    private String status;
    private String yearlogin;
    private String invaliduser;
    private String type;
    private int uid;

    public int getUid() {
        return this.uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getInvaliduser() {
        return this.invaliduser;
    }

    public void setInvaliduser(String invaliduser) {
        this.invaliduser = invaliduser;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getYearlogin() {
        return this.yearlogin;
    }

    public void setYearlogin(String yearlogin) {
        this.yearlogin = yearlogin;
    }
}

