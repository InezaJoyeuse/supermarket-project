package com.supermarket.model;

public interface Sellable {
    void processSale(int quantity);
    double calculateFinalPrice(int quantity);
    void printReceipt();
}

