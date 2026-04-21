package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

public class NormalProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if (isAvailable(product)) {
            productService.updateStock(product);
        } else {
            int leadTime = product.getLeadTime();
            if (leadTime > 0) {
                productService.notifyDelay(leadTime, product);
            }
        }
    }

    @Override
    protected boolean isAvailable(Product product) {
        return product.hasStock();
    }
}
