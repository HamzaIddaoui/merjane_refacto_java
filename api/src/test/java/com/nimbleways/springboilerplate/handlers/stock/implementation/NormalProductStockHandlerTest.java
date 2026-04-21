package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class NormalProductStockHandlerTest {

    private NormalProductStockHandler normalProductStockHandler;

    @BeforeEach
    void setup(){
        normalProductStockHandler = new NormalProductStockHandler(null, null, null);
    }

    @Test
    void shouldReturnTrueWhenProductHasStock() {
        // GIVEN
        Product product = createProduct("Test Product", 5, 0);

        // WHEN
        boolean result = normalProductStockHandler.isAvailable(product);

        // THEN
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenProductHasNoStock() {
        // GIVEN
        Product product = createProduct("Test Product", 0, 0);

        // WHEN
        boolean result = normalProductStockHandler.isAvailable(product);

        // THEN
        assertFalse(result);
    }

    @Test
    void shouldReturnTrueWhenProductHasStockWithPositiveLeadTime() {
        // GIVEN
        Product product = createProduct("Test Product", 10, 15);

        // WHEN
        boolean result = normalProductStockHandler.isAvailable(product);

        // THEN
        assertTrue(result);
    }


    private Product createProduct(String name, int available, int leadTime) {
        Product product = new Product();
        product.setName(name);
        product.setAvailable(available);
        product.setLeadTime(leadTime);
        product.setType("NORMAL");
        product.setExpiryDate(LocalDate.now().plusDays(30));
        return product;
    }
}