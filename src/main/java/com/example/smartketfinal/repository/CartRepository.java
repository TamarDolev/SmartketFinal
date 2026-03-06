package com.example.smartketfinal.repository;

import com.example.smartketfinal.data.FakeDataSource;
import com.example.smartketfinal.model.CartItem;

import java.util.ArrayList;

public class CartRepository {

    private static CartRepository instance;
    private ArrayList<CartItem> cartItems;

    private CartRepository() {
        cartItems = FakeDataSource.getCartItems();
    }

    public static CartRepository getInstance() {
        if (instance == null) {
            instance = new CartRepository();
        }
        return instance;
    }

    public ArrayList<CartItem> getCartItems() {
        return cartItems;
    }

    public void addItem(CartItem item) {
        cartItems.add(item);
    }

    public void increaseQuantity(int position) {
        CartItem item = cartItems.get(position);
        item.setQuantity(item.getQuantity() + 1);
    }

    public void decreaseQuantity(int position) {
        CartItem item = cartItems.get(position);
        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
        }
    }

    public void removeItem(int position) {
        cartItems.remove(position);
    }

    public double getCartTotal() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getUnitPrice() * item.getQuantity();
        }
        return total;
    }
}