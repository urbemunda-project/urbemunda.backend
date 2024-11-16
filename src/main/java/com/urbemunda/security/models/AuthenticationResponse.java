package com.urbemunda.security.models;
import java.io.Serializable;



public class AuthenticationResponse implements Serializable{

    private final String jwt;
    private final Long userId;
    private final Boolean admin;

    //costruttore
    public AuthenticationResponse(String jwt, Long userId, Boolean admin) {
        this.jwt = jwt;
        this.userId=userId;
        this.admin = admin;
    }

    //getter
    public String getJwt() {
        return jwt;
    }
    public Long getUserId() {return userId;}

    public Boolean getAdmin() {
        return admin;
    }
}