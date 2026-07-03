package com.example.foodaholicindia;

public class User3 {
    String name,email,password;

    public User3(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public User3() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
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
