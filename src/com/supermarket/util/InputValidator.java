package com.supermarket.util;

class InputValidator {

    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static boolean isPositiveNumber(double num) {
        return num > 0;
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
}
