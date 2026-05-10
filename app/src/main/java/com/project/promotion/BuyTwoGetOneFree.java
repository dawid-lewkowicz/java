package com.project.promotion;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.project.model.Product;

public class BuyTwoGetOneFree implements PromotionStrategy {
    @Override
    public List<Product> apply(List<Product> products) {
        if (products.size() < 3) return products;

        List<Product> result = new ArrayList<>(products);
        Product cheapest = result.stream()
                .min(Comparator.comparingDouble(Product::getDiscountPrice))
                .orElseThrow();
        
        int index = result.indexOf(cheapest);
        result.set(index, cheapest.withDiscountPrice(0.0));
        return result;
    }
}