package com.project.cart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.project.model.Product;
import com.project.promotion.PromotionStrategy;
import com.project.util.ProductSorter;

public class ShoppingCart {
    private List<Product> items = new ArrayList<>();

    public void addProduct(Product p) {
        if (p != null) items.add(p);
    }

    public void applyPromotion(PromotionStrategy strategy) {
        if (strategy != null && !items.isEmpty()) {
            this.items = strategy.apply(this.items);
        }
    }

    public void sort() {
        items.sort(ProductSorter.defaultSort());
    }

    public Optional<Product> getCheapest() {
        return items.stream().min(Comparator.comparingDouble(Product::getDiscountPrice));
    }

    public List<Product> getNCheapest(int n) {
        if (n <= 0) return Collections.emptyList();
        return items.stream()
                .sorted(Comparator.comparingDouble(Product::getDiscountPrice))
                .limit(n)
                .collect(Collectors.toList());
    }

    public Optional<Product> getMostExpensive() {
        return items.stream().max(Comparator.comparingDouble(Product::getDiscountPrice));
    }

    public List<Product> getNMostExpensive(int n) {
        return items.stream()
                .sorted(Comparator.comparingDouble(Product::getDiscountPrice).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public double getTotalPrice() {
        return items.stream().mapToDouble(Product::getDiscountPrice).sum();
    }

    public List<Product> getItems() {
        return Collections.unmodifiableList(items);
    }
    // Dodaj to wewnątrz ShoppingCart.java
    public void applyOptimizedPromotions(PromotionStrategy s1, PromotionStrategy s2) {
        this.items = com.project.promotion.PromotionOptimizer.applyBestOrder(this.items, s1, s2);
    }
}