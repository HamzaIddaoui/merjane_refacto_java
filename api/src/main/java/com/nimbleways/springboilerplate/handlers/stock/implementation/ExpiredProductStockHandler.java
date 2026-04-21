package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

import java.time.LocalDate;

public class ExpiredProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if (product.isAvailable() && product.getExpiryDate().isAfter(LocalDate.now())) {
            productService.updateStock(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }
}
