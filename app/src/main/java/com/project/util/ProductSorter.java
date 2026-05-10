package com.project.util;

import java.util.Comparator;

import com.project.model.Product;

public class ProductSorter {
    public static Comparator<Product> defaultSort() {
        return Comparator.comparingDouble(Product::getDiscountPrice).reversed()
                .thenComparing(Product::getName);
    }
}