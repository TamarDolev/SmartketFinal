package com.example.smartketfinal.model;

public class CartItem {
    private int id;
    private String name;
    private String brand;
    private double unitPrice;
    private int quantity;

    public CartItem(int id, String name, String brand, double unitPrice, int quantity) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}