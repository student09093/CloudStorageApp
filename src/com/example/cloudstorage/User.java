package com.example.cloudstorage;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;  // Добавлено
    
    private int id;
    private String username;
    private String email;
    private String token;
    
    public User() {}
    
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}