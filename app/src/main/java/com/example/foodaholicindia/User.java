package com.example.foodaholicindia;

public class User {
     String name,date,Image,quantity;

    public User(String name, String date, String image, String quantity) {
        this.name = name;
        this.date = date;
        Image = image;
        this.quantity = quantity;
    }

    public User() {
    }

    public  String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
}
