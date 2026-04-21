package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

public class NormalProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if (product.isAvailable()) {
            productService.updateStock(product);
        } else {
            int leadTime = product.getLeadTime();
            if (leadTime > 0) {
                productService.notifyDelay(leadTime, product);
            }
        }
    }
}
