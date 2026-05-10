package com.project.promotion;

import java.util.List;

import com.project.model.Product;

public class PromotionOptimizer {
    public static List<Product> applyBestOrder(List<Product> items, PromotionStrategy strat1, PromotionStrategy strat2) {
        if (items == null || items.isEmpty()) return items;

        List<Product> variantA = strat2.apply(strat1.apply(items));
        double totalA = variantA.stream().mapToDouble(Product::getDiscountPrice).sum();

        List<Product> variantB = strat1.apply(strat2.apply(items));
        double totalB = variantB.stream().mapToDouble(Product::getDiscountPrice).sum();

        if (totalA <= totalB) {
            System.out.println("    Optymalizator wybrał ścieżkę A (Suma: " + totalA + " PLN)");
            return variantA;
        } else {
            System.out.println("    Optymalizator wybrał ścieżkę B (Suma: " + totalB + " PLN)");
            return variantB;
        }
    }
}