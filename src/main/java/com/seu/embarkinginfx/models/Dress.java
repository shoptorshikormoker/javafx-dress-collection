package com.seu.embarkinginfx.models;

import javafx.scene.control.TableColumn;

import javax.swing.text.TableView;
import java.time.LocalDate;

public class Dress {

    private String name;
    private String type;
    private String size;
    private String color;
    private double price;
    private String details;
    private LocalDate purchaseDate;
    private int quantity;
    private String discountCode;
    private String gender;
    private boolean facebookBoost;
    private String imagePath;

    public Dress(String name, String type, String size, String color,
                 double price, String details, LocalDate purchaseDate,
                 int quantity, String discountCode, String gender,
                 boolean facebookBoost, String imagePath) {

        this.name = name;
        this.type = type;
        this.size = size;
        this.color = color;
        this.price = price;
        this.details = details;
        this.purchaseDate = purchaseDate;
        this.quantity = quantity;
        this.discountCode = discountCode;
        this.gender = gender;
        this.facebookBoost = facebookBoost;
        this.imagePath = imagePath;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public void setDiscountCode(String discountCode) {
        this.discountCode = discountCode;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public boolean isFacebookBoost() {
        return facebookBoost;
    }

    public void setFacebookBoost(boolean facebookBoost) {
        this.facebookBoost = facebookBoost;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getLine() {
        return name + "," + type + "," + size + ","  + color + "," + price + "," + details + "," + purchaseDate + "," +
                quantity + "," + discountCode + "," + gender + "," + facebookBoost + "," + imagePath;
    }


}
