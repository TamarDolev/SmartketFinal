package com.example.smartketfinal.data;

import com.example.smartketfinal.model.CartItem;
import com.example.smartketfinal.model.ProductComparison;

import java.util.ArrayList;

public class FakeDataSource {

    public static ArrayList<CartItem> getCartItems() {
        ArrayList<CartItem> cartItems = new ArrayList<>();

        cartItems.add(new CartItem(1, "Milk", "Tnuva", 6.90, 2));
        cartItems.add(new CartItem(2, "Bread", "Angel", 8.50, 1));
        cartItems.add(new CartItem(3, "Eggs", "Lavan", 12.00, 1));
        cartItems.add(new CartItem(4, "Cottage Cheese", "Tara", 7.40, 3));
        cartItems.add(new CartItem(5, "Rice", "Sugat", 9.90, 1));

        return cartItems;
    }

    public static ArrayList<ProductComparison> getProductComparisonsForCart(ArrayList<CartItem> cartItems) {
        ArrayList<ProductComparison> comparisons = new ArrayList<>();

        for (CartItem cartItem : cartItems) {
            String productName = cartItem.getName();
            String brand = cartItem.getBrand();
            double price = cartItem.getUnitPrice();

            switch (productName.toLowerCase()) {
                case "milk":
                    comparisons.add(new ProductComparison(
                            "Milk",
                            brand,
                            price,
                            "Tara",
                            5.40,
                            "Rami Levy",
                            price > 5.40
                    ));
                    break;

                case "bread":
                    comparisons.add(new ProductComparison(
                            "Bread",
                            brand,
                            price,
                            "Berman",
                            7.20,
                            "Shufersal",
                            price > 7.20
                    ));
                    break;

                case "eggs":
                    comparisons.add(new ProductComparison(
                            "Eggs",
                            brand,
                            price,
                            "Yard Eggs",
                            11.50,
                            "Victory",
                            price > 11.50
                    ));
                    break;

                case "cottage cheese":
                    comparisons.add(new ProductComparison(
                            "Cottage Cheese",
                            brand,
                            price,
                            "Tnuva",
                            6.80,
                            "Rami Levy",
                            price > 6.80
                    ));
                    break;

                case "rice":
                    comparisons.add(new ProductComparison(
                            "Rice",
                            brand,
                            price,
                            "Private Label",
                            8.30,
                            "Carrefour",
                            price > 8.30
                    ));
                    break;

                default:
                    double alternativePrice = Math.max(1.0, price - 1.50);

                    comparisons.add(new ProductComparison(
                            productName,
                            brand,
                            price,
                            "Budget Alternative",
                            alternativePrice,
                            "Local Market",
                            price > alternativePrice
                    ));
                    break;
            }
        }

        return comparisons;
    }
}