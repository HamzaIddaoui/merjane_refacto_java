package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

import java.time.LocalDate;

public class SeasonalProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if ((LocalDate.now().isAfter(product.getSeasonStartDate()) && LocalDate.now().isBefore(product.getSeasonEndDate())
                && product.isAvailable())) {
            productService.updateStock(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }
}
