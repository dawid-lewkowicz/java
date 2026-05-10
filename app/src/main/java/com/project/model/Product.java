package com.project.model;

import java.util.Objects;

public class Product {
    private final String code;
    private final String name;
    private final double price;
    private final double discountPrice;

    public Product(String code, String name, double price) {
        this(code, name, price, price);
    }

    private Product(String code, String name, double price, double discountPrice) {
        if (price < 0) throw new IllegalArgumentException("Cena nie może być ujemna");
        this.code = Objects.requireNonNull(code);
        this.name = Objects.requireNonNull(name);
        this.price = price;
        this.discountPrice = Math.max(0, discountPrice);
    }

    // Metoda typu "Wither" - tworzy kopię z nową ceną promocyjną
    public Product withDiscountPrice(double newDiscountPrice) {
        return new Product(this.code, this.name, this.price, newDiscountPrice);
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getDiscountPrice() { return discountPrice; }

    @Override
    public String toString() {
        return String.format("%s (%s): %.2f PLN (Cena po rabacie: %.2f PLN)", name, code, price, discountPrice);
    }
}