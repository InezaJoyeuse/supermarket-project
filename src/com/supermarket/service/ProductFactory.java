package com.supermarket.service;

import com.supermarket.model.FoodProduct;
import com.supermarket.model.Product;

public class ProductFactory {

    public static Product createProduct(String category, String id, String name,
                                        double price, int qty) {

        switch (category.toLowerCase()) {

            case "food":
                return new FoodProduct(id, name, price, qty, category);

            // Add more product types here later
            default:
                throw new IllegalArgumentException("Unknown category: " + category);
        }
    }
}
