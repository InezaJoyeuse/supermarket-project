package com.supermarket.service;

import java.util.ArrayList;
import java.util.List;
import com.supermarket.model.Product;

public class InventoryManager {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showAllProducts() {
        for (Product p : products) {
            System.out.println(p);
        }
    }
}