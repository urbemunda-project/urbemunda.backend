package com.urbemunda.security.models;
import java.io.Serializable;


public class AuthenticationRequest implements Serializable {

    private String email;
    private String password;

    //need default constructor for JSON Parsing
    public AuthenticationRequest() { }

    public AuthenticationRequest(String email, String password) {
        this.setEmail(email);
        this.setPassword(password);
    }


    //getter and setter
    public String getEmail() {
        return this.email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }


}