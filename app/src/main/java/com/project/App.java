package com.project;

import com.project.cart.ShoppingCart;
import com.project.model.Product;
import com.project.promotion.BuyTwoGetOneFree;
import com.project.promotion.TotalValueDiscount;

public class App {
    public static void main(String[] args) {
        System.out.println("--- SYMULACJA KOSZYKA JAVAMARKT ---");

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(new Product("P-01", "Klawiatura", 250.0));
        cart.addProduct(new Product("P-02", "Myszka", 120.0));
        cart.addProduct(new Product("P-03", "Podkładka", 50.0));
        cart.addProduct(new Product("P-04", "Monitor", 600.0));

        System.out.println("Wartość koszyka przed promocjami: " + cart.getTotalPrice() + " PLN");

        System.out.println("\nNajtańszy produkt: " + cart.getCheapest().orElse(null));
        System.out.println("Najdroższy produkt: " + cart.getMostExpensive().orElse(null));

        System.out.println("\nUruchamianie optymalizatora promocji");
        cart.applyOptimizedPromotions(new BuyTwoGetOneFree(), new TotalValueDiscount());

        System.out.println("\nSortowanie koszyka");
        cart.sort();

        System.out.println("\nKOŃCOWY STAN KOSZYKA");
        for (Product product : cart.getItems()) {
            System.out.println(product);
        }

        System.out.println("\nOSTATECZNA WARTOŚĆ KOSZYKA: " + cart.getTotalPrice() + " PLN");
    }
}