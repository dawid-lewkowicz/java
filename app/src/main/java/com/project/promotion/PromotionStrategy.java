package com.project.promotion;

import java.util.List;

import com.project.model.Product;

public interface PromotionStrategy {
    List<Product> apply(List<Product> products);
}