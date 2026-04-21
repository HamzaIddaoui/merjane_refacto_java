package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;

public class SeasonalProductStockHandler extends StockHandler {
    @Override
    protected void handleProduct(Product product) {
        if (isAvailable(product)) {
            productService.updateStock(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }

    @Override
    protected boolean isAvailable(Product product) {
        return product.inCurrentSeason() && product.hasStock();
    }
}
