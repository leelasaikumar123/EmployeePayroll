package com.bridgelabzs;

public abstract class User {
    protected String username;
    protected String passwordHASH;
    protected String role;
    public User(String username, String passwordHASH, String role) {
        this.username = username;
        this.passwordHASH = passwordHASH;
        this.role = role;
    }
    public abstract boolean authenticate(String username,String password);

    public String getRole() {
        return role;
    }
    
}
