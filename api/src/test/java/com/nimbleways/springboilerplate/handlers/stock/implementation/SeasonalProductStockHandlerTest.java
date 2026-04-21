package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class SeasonalProductStockHandlerTest {
    private SeasonalProductStockHandler seasonalProductStockHandler;
    @BeforeEach
    void setup(){
        seasonalProductStockHandler = new SeasonalProductStockHandler(null,null,null);
    }
    @Test
    void shouldReturnTrueWhenProductIsWithinSeasonAndHasStock() {
        // GIVEN
        Product product = createSeasonalProduct("Seasonal Product", 5, 10,
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(30));

        // WHEN
        boolean result = seasonalProductStockHandler.isAvailable(product);

        // THEN
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenProductIsWithinSeasonButHasNoStock() {
        // GIVEN
        Product product = createSeasonalProduct("Seasonal Product", 0, 10,
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(30));

        // WHEN
        boolean result = seasonalProductStockHandler.isAvailable(product);

        // THEN
        assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenProductHasStockButNotWithinSeason() {
        // GIVEN
        Product product = createSeasonalProduct("Seasonal Product", 5, 10,
                LocalDate.now().plusDays(1), LocalDate.now().plusDays(30));

        // WHEN
        boolean result = seasonalProductStockHandler.isAvailable(product);

        // THEN
        assertFalse(result);
    }

    private Product createSeasonalProduct(String name, int available, int leadTime,
                                          LocalDate seasonStart, LocalDate seasonEnd) {
        Product product = new Product();
        product.setName(name);
        product.setAvailable(available);
        product.setLeadTime(leadTime);
        product.setType("SEASONAL");
        product.setSeasonStartDate(seasonStart);
        product.setSeasonEndDate(seasonEnd);
        product.setExpiryDate(LocalDate.now().plusDays(60));
        return product;
    }
}