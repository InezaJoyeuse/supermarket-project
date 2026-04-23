package com.supermarket.model;

public class Customer {
    private String customerId;
    private String name;
    private String phone;

    public Customer() {}

    public Customer(String id, String name, String phone) {
        this.customerId = id;
        this.name = name;
        this.phone = phone;
    }

    // getters/setters

    @Override
    public String toString() {
        return "Customer: " + name + " (" + phone + ")";
    }
}
