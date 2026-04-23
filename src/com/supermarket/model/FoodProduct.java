package com.supermarket.model;

    public class FoodProduct extends Product {

        public FoodProduct(String Id, String Name, double price, int quantity, String category) {
            super(Id, Name, price, quantity, category);
        }



        @Override
        public String getProductId() {
            return super.getProductId();
        }

        @Override
        public void setProductId(String productId) {
            super.setProductId(productId);
        }

        @Override
        public String getProductName() {
            return super.getProductName();
        }

        @Override
        public void setProductName(String productName) {
            super.setProductName(productName);
        }

        @Override
        public double getPrice() {
            return super.getPrice();
        }

        @Override
        public void setPrice(double price) {
            super.setPrice(price);
        }

        @Override
        public int getQuantity() {
            return super.getQuantity();
        }

        @Override
        public void setQuantity(int quantity) {
            super.setQuantity(quantity);
        }

        @Override
        public String getCategory() {
            return super.getCategory();
        }

        @Override
        public void setCategory(String category) {
            super.setCategory(category);
        }

        @Override
        public double calculateDiscount() {
            return getPrice() * 0.10;
        }

        @Override
        public double applyTax() {
            return getPrice() * 0.10;
        }

        @Override
        public boolean checkAvailability() {
            return getQuantity() > 0;
        }

        @Override
        public double calculateTotalValue() {
            return getPrice() * getQuantity();
        }

        @Override
        public void updateStock(int amount) {
        setQuantity(getQuantity() + amount);
        }

        @Override
        public boolean validateProduct() {
            return getPrice() > 0 && getProductName() !=null;
        }

        @Override
        public void generateReport() {
       System.out.println("Food Product Report:");
        }

        @Override
        public String getCategoryDescription() {
            return "Food item";
        }

        @Override
        public String toString() {
            return super.toString();
        }
    }




