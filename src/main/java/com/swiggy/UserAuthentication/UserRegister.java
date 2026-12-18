package com.swiggy.UserAuthentication;

import com.fasterxml.jackson.annotation.JsonAlias;

public class UserRegister {

    private String email;
    @JsonAlias("username")
    private String userName;
    private String password;
    private String contactNumber;

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}
