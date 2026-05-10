package com.project.cart;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.project.model.Product;

class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    void shouldHandleEmptyCartSafely() {
        assertTrue(cart.getCheapest().isEmpty(), "Pusty koszyk powinien zwracać pusty Optional");
        assertEquals(0.0, cart.getTotalPrice(), 0.001);
        assertDoesNotThrow(() -> cart.sort(), "Sortowanie pustego koszyka nie powinno zwracać błędu");
    }

    @Test
    void shouldIgnoreNullProducts() {
        cart.addProduct(null);
        assertTrue(cart.getItems().isEmpty(), "Koszyk nie może przyjmować null");
    }

    @Test
    void sortTest() {
        cart.addProduct(new Product("A1", "Chomik", 100.0));
        cart.addProduct(new Product("A2", "Pies", 100.0));
        cart.addProduct(new Product("A3", "Lew", 200.0));

        cart.sort();

        assertEquals("Lew", cart.getItems().get(0).getName());
        assertEquals("Pies", cart.getItems().get(1).getName());
        assertEquals("Chomik", cart.getItems().get(2).getName());
    }

    @Test
    void getNCheapest() {
        cart.addProduct(new Product("1", "P1", 100.0));
        cart.addProduct(new Product("2", "P2", 20.0));
        cart.addProduct(new Product("3", "P3", 50.0));

        List<Product> twoCheapest = cart.getNCheapest(2);
        assertEquals(2, twoCheapest.size());
        assertEquals("P2", twoCheapest.get(0).getName());
        assertEquals("P3", twoCheapest.get(1).getName());

        assertTrue(cart.getNCheapest(-1).isEmpty(), "Dla n ujemnego powinna wrócić pusta lista");
        assertEquals(3, cart.getNCheapest(100).size(), "Gdy n jest większe od koszyka, powinnien wrócić cały koszyk");
    }
}