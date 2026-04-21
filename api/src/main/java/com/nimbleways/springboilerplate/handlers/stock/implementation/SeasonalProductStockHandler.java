package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.stereotype.Component;

public class SeasonalProductStockHandler extends StockHandler {
    protected SeasonalProductStockHandler(ProductService productService, ProductRepository productRepository, OrderRepository orderRepository) {
        super(productService, productRepository, orderRepository);
    }

    @Override
    public void handleProduct(Product product) {
        if (isAvailable(product)) {
            productService.updateStock(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }

    @Override
    public boolean isAvailable(Product product) {
        return product.inCurrentSeason() && product.hasStock();
    }
}
