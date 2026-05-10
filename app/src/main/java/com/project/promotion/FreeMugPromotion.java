package com.project.promotion;

import java.util.List;

import com.project.model.Product;

public class FreeMugPromotion implements PromotionStrategy {
    @Override
    public List<Product> apply(List<Product> products) {
        double total = products.stream().mapToDouble(Product::getDiscountPrice).sum();
        
        boolean hasMug = products.stream().anyMatch(p -> p.getCode().equals("MUG-01"));

        if (total > 200 && !hasMug) {
            List<Product> result = new java.util.ArrayList<>(products);
            result.add(new Product("MUG-01", "Firmowy Kubek", 0.01).withDiscountPrice(0.0));
            return result;
        }
        return products;
    }
}