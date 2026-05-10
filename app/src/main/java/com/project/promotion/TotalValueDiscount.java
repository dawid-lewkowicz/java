package com.project.promotion;

import java.util.List;
import java.util.stream.Collectors;

import com.project.model.Product;

public class TotalValueDiscount implements PromotionStrategy {
    @Override
    public List<Product> apply(List<Product> products) {
        double total = products.stream().mapToDouble(Product::getDiscountPrice).sum();
        if (total > 300) {
            return products.stream()
                .map(p -> p.withDiscountPrice(p.getDiscountPrice() * 0.95))
                .collect(Collectors.toList());
        }
        return products;
    }
}