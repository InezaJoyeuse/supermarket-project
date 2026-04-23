package com.supermarket.model;

class Order {
    private String orderId;
    private Product product;
    private int quantity;
    private double totalPrice;

    public Order(String id, Product product, int qty) {
        this.orderId = id;
        this.product = product;
        this.quantity = qty;
        calculateTotal();
    }

    public void calculateTotal() {
        totalPrice = product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", product=" + product +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                '}';
    }
}