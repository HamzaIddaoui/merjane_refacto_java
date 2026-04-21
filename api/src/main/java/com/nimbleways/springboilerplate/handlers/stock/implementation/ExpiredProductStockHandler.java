package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

import java.time.LocalDate;

public class ExpiredProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if (isAvailable(product)) {
            productService.updateStock(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }

    @Override
    protected boolean isAvailable(Product product) {
        return product.hasStock() && product.isNotExpired();
    }
}
