package com.project.promotion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.project.model.Product;

class PromotionTest {
    private static final double DELTA = 0.001;

    @Test
    void buyTwoGetOneFree_ShouldMakeCheapestProductFree() {
        PromotionStrategy strategy = new BuyTwoGetOneFree();
        List<Product> products = Arrays.asList(
            new Product("1", "Drogi", 100.0),
            new Product("2", "Tani", 20.0),
            new Product("3", "Sredni", 50.0)
        );

        List<Product> result = strategy.apply(products);

        assertEquals(100.0, result.get(0).getDiscountPrice(), DELTA);
        assertEquals(0.0, result.get(1).getDiscountPrice(), DELTA, "Najtańszy produkt nie został wyzerowany");
        assertEquals(50.0, result.get(2).getDiscountPrice(), DELTA);
    }

    @Test
    void buyTwoGetOneFree_ShouldDoNothingIfLessThanThreeItems() {
        PromotionStrategy strategy = new BuyTwoGetOneFree();
        List<Product> products = Arrays.asList(new Product("1", "Produkt", 100.0));
        List<Product> result = strategy.apply(products);
        assertEquals(100.0, result.get(0).getDiscountPrice(), DELTA);
    }

    @Test
    void totalValueDiscount_ShouldApplyDiscountIfTotalOver300() {
        PromotionStrategy strategy = new TotalValueDiscount();
        List<Product> products = Arrays.asList(
            new Product("1", "P1", 200.0),
            new Product("2", "P2", 150.0)
        );

        List<Product> result = strategy.apply(products);
        double totalDiscounted = result.stream().mapToDouble(Product::getDiscountPrice).sum();
        assertEquals(332.5, totalDiscounted, DELTA);
    }

    @Test
    void freeMugPromotion_ShouldAddMugIfTotalOver200() {
        PromotionStrategy strategy = new FreeMugPromotion();
        List<Product> products = Arrays.asList(new Product("1", "P1", 250.0));
        
        List<Product> result = strategy.apply(products);
        
        assertEquals(2, result.size(), "Powinien zostać dodany darmowy kubek");
        assertTrue(result.stream().anyMatch(p -> p.getName().equals("Firmowy Kubek") && p.getDiscountPrice() == 0.0));
    }

    @Test
    void optimizer_ShouldChooseBestPromotionOrder() {
        // Scenariusz: Koszyk wart 310 PLN.
        // Kolejność A (Najpierw 2+1, potem 5%):
        // 1. 2+1 zeruje produkt za 20 PLN. Koszyk spada do 290 PLN.
        // 2. 5% NIE ZADZIAŁA, bo 290 PLN < 300 PLN. Ostateczna kwota = 290 PLN.
        //
        // Kolejność B (Najpierw 5%, potem 2+1):
        // 1. 5% od 310 PLN wchodzi (bo > 300). Koszyk spada do 294.50 PLN. Ceny produktów to 190, 85.5, 19.
        // 2. 2+1 wchodzi i zeruje najtańszy (19 PLN). Koszyk spada do 275.5 PLN.
        // 
        // Optymalizator MUSI wybrać wariant B (275.5 < 290).

        List<Product> products = Arrays.asList(
            new Product("1", "P1", 200.0),
            new Product("2", "P2", 90.0),
            new Product("3", "P3", 20.0)
        );

        PromotionStrategy p1 = new BuyTwoGetOneFree();
        PromotionStrategy p2 = new TotalValueDiscount();

        List<Product> optimized = PromotionOptimizer.applyBestOrder(products, p1, p2);
        double total = optimized.stream().mapToDouble(Product::getDiscountPrice).sum();

        assertEquals(275.5, total, DELTA, "Optymalizator wybrał gorszą ścieżkę");
    }
    
    @Test
    void couponDiscount_ShouldApplyThirtyPercentDiscountToTargetProductOnlyOnce() {
        PromotionStrategy strategy = new CouponDiscountPromotion("P-02");
        List<Product> products = Arrays.asList(
            new Product("P-01", "Klawiatura", 200.0),
            new Product("P-02", "Myszka", 100.0),
            new Product("P-03", "Podkładka", 50.0)
        );

        List<Product> firstPass = strategy.apply(products);

        assertEquals(200.0, firstPass.get(0).getDiscountPrice(), DELTA, "Kupon zmienił cenę niewłaściwego produktu!");
        assertEquals(70.0, firstPass.get(1).getDiscountPrice(), DELTA, "Kupon nie obniżył ceny o 30%!");
        assertEquals(50.0, firstPass.get(2).getDiscountPrice(), DELTA);

        List<Product> secondPass = strategy.apply(firstPass);

        assertEquals(70.0, secondPass.get(1).getDiscountPrice(), DELTA, "Krytyczny błąd! Kupon jednorazowy zadziałał drugi raz!");
    }
}