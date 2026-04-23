package com.supermarket;

import com.supermarket.model.FoodProduct;
import com.supermarket.model.Product;
import com.supermarket.service.InventoryManager;

public class Main {
    static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        Product apple = new FoodProduct("P001", "Apple", 2.5, 10, "Fruit");

        manager.addProduct(apple);

        manager.showAllProducts();
    }
}