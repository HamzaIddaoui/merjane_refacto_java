package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ExpiredProductStockHandlerTest {

    private ExpiredProductStockHandler expiredProductStockHandler;

    @BeforeEach
    void setup(){
        expiredProductStockHandler = new ExpiredProductStockHandler(null, null, null);
    }

    @Test
    void shouldReturnTrueWhenProductHasStockAndNotExpired() {
        // GIVEN
        Product product = createProduct("Test Product", 5, LocalDate.now().plusDays(1));

        // WHEN
        boolean result = expiredProductStockHandler.isAvailable(product);

        // THEN
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenProductHasNoStockAndExpired() {
        // GIVEN
        Product product = createProduct("Test Product", 0, LocalDate.now().minusDays(1));

        // WHEN
        boolean result = expiredProductStockHandler.isAvailable(product);

        // THEN
        assertFalse(result);
    }

    private Product createProduct(String name, int available, LocalDate expiryDate) {
        Product product = new Product();
        product.setName(name);
        product.setAvailable(available);
        product.setExpiryDate(expiryDate);
        product.setType("EXPIRABLE");
        return product;
    }
}