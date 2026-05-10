package com.project.promotion;

import java.util.List;

import com.project.model.Product;

public class CouponDiscountPromotion implements PromotionStrategy {
    private final String targetProductCode;
    private boolean isUsed = false;

    public CouponDiscountPromotion(String targetProductCode) {
        this.targetProductCode = targetProductCode;
    }

    @Override
    public List<Product> apply(List<Product> products) {
        if (isUsed || products == null || products.isEmpty()) {
            return products;
        }

        boolean applied = false;
        java.util.List<Product> result = new java.util.ArrayList<>(products);

        for (int i = 0; i < result.size(); i++) {
            Product p = result.get(i);
            if (!applied && p.getCode().equals(targetProductCode)) {
                result.set(i, p.withDiscountPrice(p.getDiscountPrice() * 0.70));
                applied = true;
                this.isUsed = true; 
            }
        }
        return result;
    }
}