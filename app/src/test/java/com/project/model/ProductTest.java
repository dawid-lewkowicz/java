package com.project.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ProductTest {

    @Test
    void negativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Product("ERR-01", "Błąd", -10.0));
    }

    @Test
    void nameOrCodeIsNull() {
        assertThrows(NullPointerException.class, () -> new Product(null, "Nazwa", 10.0));
        assertThrows(NullPointerException.class, () -> new Product("CODE", null, 10.0));
    }

    @Test
    void discountTest() {
        Product original = new Product("P-01", "Kawa", 50.0);
        Product discounted = original.withDiscountPrice(40.0);

        assertEquals(50.0, original.getDiscountPrice(), 0.001, "Oryginalny obiekt nie powinien zostać zmutowany");
        assertEquals(40.0, discounted.getDiscountPrice(), 0.001, "Nowy obiekt powinien mieć zaktualizowaną cenę");
    }
}